package com.banco.operacionesbancarias.aplicacion.service;

import com.banco.operacionesbancarias.aplicacion.ports.input.RegistrarMovimientoUseCase;
import com.banco.operacionesbancarias.aplicacion.ports.output.CuentaRepositoryPort;
import com.banco.operacionesbancarias.aplicacion.ports.output.MovimientoRepositoryPort;
import com.banco.operacionesbancarias.dominio.excepciones.CuentaInactivaException;
import com.banco.operacionesbancarias.dominio.excepciones.CuentaNoEncontradaException;
import com.banco.operacionesbancarias.dominio.modelo.Cuenta;
import com.banco.operacionesbancarias.dominio.modelo.Movimiento;
import com.banco.operacionesbancarias.dominio.service.MovimientoDomainService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Transactional
public class RegistrarMovimientoUseCaseImpl implements RegistrarMovimientoUseCase {

	private final MovimientoRepositoryPort movimientoRepository;
	private final CuentaRepositoryPort cuentaRepository;
	private final MovimientoDomainService domainService;

	@Override
	public Movimiento registrar(Movimiento movimiento, String numeroCuenta) {
		// 1. Buscar cuenta
		Cuenta cuenta = cuentaRepository.findByNumeroCuenta(numeroCuenta)
				.orElseThrow(() -> new CuentaNoEncontradaException(numeroCuenta));

		// 2. Verificar que la cuenta esté activa
		if (Boolean.FALSE.equals(cuenta.getEstado())) {
			throw new CuentaInactivaException(numeroCuenta);
		}

		// 3. Obtener saldo base (último movimiento o saldo inicial)
		BigDecimal saldoBase = movimientoRepository.findTopByCuentaIdOrderByFechaDesc(cuenta.getId())
				.map(Movimiento::getSaldo).orElse(cuenta.getSaldoInicial());

		// 4. Normalizar signo según tipo de movimiento
		BigDecimal valorNormalizado = domainService.normalizarValorSegunTipo(movimiento.getValor(),
				movimiento.getTipoMovimiento());

		// 5. Calcular nuevo saldo
		BigDecimal nuevoSaldo = domainService.calcularNuevoSaldo(saldoBase, valorNormalizado);

		// 6. Crear movimiento con datos completos
		Movimiento movimientoCompleto = Movimiento.builder().fecha(LocalDateTime.now())
				.tipoMovimiento(movimiento.getTipoMovimiento()).valor(valorNormalizado).saldo(nuevoSaldo).cuenta(cuenta)
				.build();

		return movimientoRepository.save(movimientoCompleto);
	}
}
