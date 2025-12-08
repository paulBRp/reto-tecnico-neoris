package com.banco.operacionesbancarias.aplicacion.service;

import com.banco.operacionesbancarias.aplicacion.ports.output.CuentaRepositoryPort;
import com.banco.operacionesbancarias.aplicacion.ports.output.MovimientoRepositoryPort;
import com.banco.operacionesbancarias.dominio.enums.TipoCuentaEnum;
import com.banco.operacionesbancarias.dominio.enums.TipoMovimientoEnum;
import com.banco.operacionesbancarias.dominio.excepciones.CuentaInactivaException;
import com.banco.operacionesbancarias.dominio.excepciones.CuentaNoEncontradaException;
import com.banco.operacionesbancarias.dominio.excepciones.SaldoInsuficienteException;
import com.banco.operacionesbancarias.dominio.modelo.Cuenta;
import com.banco.operacionesbancarias.dominio.modelo.Movimiento;
import com.banco.operacionesbancarias.dominio.service.MovimientoDomainService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Tests para RegistrarMovimientoUseCase")
class RegistrarMovimientoUseCaseImplTest {

	@Mock
	private MovimientoRepositoryPort movimientoRepository;

	@Mock
	private CuentaRepositoryPort cuentaRepository;

	@Mock
	private MovimientoDomainService domainService;

	@InjectMocks
	private RegistrarMovimientoUseCaseImpl registrarMovimientoUseCase;

	private Cuenta cuentaActiva;
	private Movimiento movimientoDeposito;
	private Movimiento movimientoRetiro;

	@BeforeEach
	void setUp() {
		cuentaActiva = Cuenta.builder().id(1L).numeroCuenta("123456789").tipoCuenta(TipoCuentaEnum.AHORRO)
				.saldoInicial(BigDecimal.valueOf(1000)).estado(true).clienteId("CLI-001").build();

		movimientoDeposito = Movimiento.builder().tipoMovimiento(TipoMovimientoEnum.DEPOSITO)
				.valor(BigDecimal.valueOf(500)).build();

		movimientoRetiro = Movimiento.builder().tipoMovimiento(TipoMovimientoEnum.RETIRO).valor(BigDecimal.valueOf(200))
				.build();
	}

	@Test
	@DisplayName("Debería registrar depósito exitosamente")
	void deberiaRegistrarDepositoExitosamente() {
		// Given
		when(cuentaRepository.findByNumeroCuenta("123456789")).thenReturn(Optional.of(cuentaActiva));
		when(movimientoRepository.findTopByCuentaIdOrderByFechaDesc(1L)).thenReturn(Optional.empty());
		when(domainService.normalizarValorSegunTipo(BigDecimal.valueOf(500), TipoMovimientoEnum.DEPOSITO))
				.thenReturn(BigDecimal.valueOf(500));
		when(domainService.calcularNuevoSaldo(BigDecimal.valueOf(1000), BigDecimal.valueOf(500)))
				.thenReturn(BigDecimal.valueOf(1500));
		when(movimientoRepository.save(any(Movimiento.class))).thenAnswer(i -> i.getArgument(0));

		// When
		Movimiento resultado = registrarMovimientoUseCase.registrar(movimientoDeposito, "123456789");

		// Then
		assertNotNull(resultado);
		assertEquals(BigDecimal.valueOf(1500), resultado.getSaldo());
		assertEquals(TipoMovimientoEnum.DEPOSITO, resultado.getTipoMovimiento());
		verify(movimientoRepository, times(1)).save(any(Movimiento.class));
	}

	@Test
	@DisplayName("Debería registrar retiro exitosamente")
	void deberiaRegistrarRetiroExitosamente() {
		// Given
		when(cuentaRepository.findByNumeroCuenta("123456789")).thenReturn(Optional.of(cuentaActiva));
		when(movimientoRepository.findTopByCuentaIdOrderByFechaDesc(1L)).thenReturn(Optional.empty());
		when(domainService.normalizarValorSegunTipo(BigDecimal.valueOf(200), TipoMovimientoEnum.RETIRO))
				.thenReturn(BigDecimal.valueOf(-200));
		when(domainService.calcularNuevoSaldo(BigDecimal.valueOf(1000), BigDecimal.valueOf(-200)))
				.thenReturn(BigDecimal.valueOf(800));
		when(movimientoRepository.save(any(Movimiento.class))).thenAnswer(i -> i.getArgument(0));

		// When
		Movimiento resultado = registrarMovimientoUseCase.registrar(movimientoRetiro, "123456789");

		// Then
		assertNotNull(resultado);
		assertEquals(BigDecimal.valueOf(800), resultado.getSaldo());
		verify(movimientoRepository, times(1)).save(any(Movimiento.class));
	}

	@Test
	@DisplayName("Debería lanzar excepción cuando cuenta no existe")
	void deberiaLanzarExcepcionCuandoCuentaNoExiste() {
		// Given
		when(cuentaRepository.findByNumeroCuenta("999999")).thenReturn(Optional.empty());

		// When & Then
		assertThrows(CuentaNoEncontradaException.class, () -> {
			registrarMovimientoUseCase.registrar(movimientoDeposito, "999999");
		});

		verify(movimientoRepository, never()).save(any());
	}

	@Test
	@DisplayName("Debería lanzar excepción cuando cuenta está inactiva")
	void deberiaLanzarExcepcionCuandoCuentaEstaInactiva() {
		// Given
		cuentaActiva.setEstado(false);
		when(cuentaRepository.findByNumeroCuenta("123456789")).thenReturn(Optional.of(cuentaActiva));

		// When & Then
		assertThrows(CuentaInactivaException.class, () -> {
			registrarMovimientoUseCase.registrar(movimientoDeposito, "123456789");
		});

		verify(movimientoRepository, never()).save(any());
	}

	@Test
	@DisplayName("Debería lanzar excepción cuando saldo es insuficiente")
	void deberiaLanzarExcepcionCuandoSaldoEsInsuficiente() {
		// Given
		Movimiento retiroGrande = Movimiento.builder().tipoMovimiento(TipoMovimientoEnum.RETIRO)
				.valor(BigDecimal.valueOf(2000)).build();

		when(cuentaRepository.findByNumeroCuenta("123456789")).thenReturn(Optional.of(cuentaActiva));
		when(movimientoRepository.findTopByCuentaIdOrderByFechaDesc(1L)).thenReturn(Optional.empty());
		when(domainService.normalizarValorSegunTipo(BigDecimal.valueOf(2000), TipoMovimientoEnum.RETIRO))
				.thenReturn(BigDecimal.valueOf(-2000));
		when(domainService.calcularNuevoSaldo(BigDecimal.valueOf(1000), BigDecimal.valueOf(-2000)))
				.thenThrow(new SaldoInsuficienteException());

		// When & Then
		assertThrows(SaldoInsuficienteException.class, () -> {
			registrarMovimientoUseCase.registrar(retiroGrande, "123456789");
		});

		verify(movimientoRepository, never()).save(any());
	}
}
