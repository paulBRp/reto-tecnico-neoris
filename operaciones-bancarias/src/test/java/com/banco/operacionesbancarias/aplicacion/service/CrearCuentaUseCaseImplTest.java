package com.banco.operacionesbancarias.aplicacion.service;

import com.banco.operacionesbancarias.dominio.enums.TipoCuentaEnum;
import com.banco.operacionesbancarias.dominio.enums.TipoMovimientoEnum;
import com.banco.operacionesbancarias.dominio.excepciones.SaldoInsuficienteException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

import com.banco.operacionesbancarias.aplicacion.ports.output.ClienteServicePort;
import com.banco.operacionesbancarias.aplicacion.ports.output.CuentaRepositoryPort;
import com.banco.operacionesbancarias.dominio.excepciones.ClienteNoEncontradoException;
import com.banco.operacionesbancarias.dominio.excepciones.CuentaDuplicadaException;
import com.banco.operacionesbancarias.dominio.modelo.Cliente;
import com.banco.operacionesbancarias.dominio.modelo.Cuenta;
import com.banco.operacionesbancarias.dominio.service.CuentaDomainService;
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
@DisplayName("Tests para CrearCuentaUseCase")
class CrearCuentaUseCaseImplTest {

	@Mock
	private CuentaRepositoryPort cuentaRepository;

	@Mock
	private ClienteServicePort clienteService;

	@Mock
	private CuentaDomainService domainService;

	@InjectMocks
	private CrearCuentaUseCaseImpl crearCuentaUseCase;

	private Cuenta cuenta;
	private Cliente cliente;

	@BeforeEach
	void setUp() {
		cuenta = Cuenta.builder().numeroCuenta("123456789").clienteId("CLI-001").tipoCuenta(TipoCuentaEnum.AHORRO)
				.saldoInicial(BigDecimal.valueOf(1000)).estado(true).build();

		cliente = Cliente.builder().clienteId("CLI-001").nombre("Juan Pérez").estado(true).build();
	}

	@Test
	@DisplayName("Debería crear cuenta exitosamente")
	void deberiaCrearCuentaExitosamente() {
		// Given
		when(cuentaRepository.existsByNumeroCuenta("123456789")).thenReturn(false);
		when(clienteService.obtenerClientePorClienteId("CLI-001")).thenReturn(Optional.of(cliente));
		doNothing().when(domainService).inicializarSaldoInicial(any(Cuenta.class));
		when(cuentaRepository.save(any(Cuenta.class))).thenAnswer(i -> {
			Cuenta c = i.getArgument(0);
			c.setId(1L);
			return c;
		});

		// When
		Cuenta resultado = crearCuentaUseCase.crear(cuenta);

		// Then
		assertNotNull(resultado);
		assertEquals("123456789", resultado.getNumeroCuenta());
		assertEquals("Juan Pérez", resultado.getClienteNombre());
		verify(cuentaRepository, times(1)).save(any(Cuenta.class));
		verify(clienteService, times(1)).obtenerClientePorClienteId("CLI-001");
	}

	@Test
	@DisplayName("Debería lanzar excepción cuando cuenta ya existe")
	void deberiaLanzarExcepcionCuandoCuentaYaExiste() {
		// Given
		when(cuentaRepository.existsByNumeroCuenta("123456789")).thenReturn(true);

		// When & Then
		assertThrows(CuentaDuplicadaException.class, () -> {
			crearCuentaUseCase.crear(cuenta);
		});

		verify(cuentaRepository, never()).save(any());
		verify(clienteService, never()).obtenerClientePorClienteId(any());
	}

	@Test
	@DisplayName("Debería lanzar excepción cuando cliente no existe")
	void deberiaLanzarExcepcionCuandoClienteNoExiste() {
		// Given
		when(cuentaRepository.existsByNumeroCuenta("123456789")).thenReturn(false);
		when(clienteService.obtenerClientePorClienteId("CLI-001")).thenReturn(Optional.empty());

		// When & Then
		assertThrows(ClienteNoEncontradoException.class, () -> {
			crearCuentaUseCase.crear(cuenta);
		});

		verify(cuentaRepository, never()).save(any());
	}

	@Test
	@DisplayName("Debería inicializar saldo en cero si es null")
	void deberiaInicializarSaldoEnCeroSiEsNull() {
		// Given
		cuenta.setSaldoInicial(null);
		when(cuentaRepository.existsByNumeroCuenta("123456789")).thenReturn(false);
		when(clienteService.obtenerClientePorClienteId("CLI-001")).thenReturn(Optional.of(cliente));
		doNothing().when(domainService).inicializarSaldoInicial(any(Cuenta.class));
		when(cuentaRepository.save(any(Cuenta.class))).thenAnswer(i -> i.getArgument(0));

		// When
		Cuenta resultado = crearCuentaUseCase.crear(cuenta);

		// Then
		verify(domainService, times(1)).inicializarSaldoInicial(cuenta);
		verify(cuentaRepository, times(1)).save(any(Cuenta.class));
	}
}
