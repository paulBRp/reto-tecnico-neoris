package com.banco.operacionesbancarias.aplicacion.service;

import com.banco.operacionesbancarias.aplicacion.ports.input.ActualizarMovimientoUseCase;
import com.banco.operacionesbancarias.aplicacion.ports.output.MovimientoRepositoryPort;
import com.banco.operacionesbancarias.dominio.excepciones.MovimientoNoEncontradoException;
import com.banco.operacionesbancarias.dominio.modelo.Cuenta;
import com.banco.operacionesbancarias.dominio.modelo.Movimiento;
import com.banco.operacionesbancarias.dominio.service.MovimientoDomainService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ActualizarMovimientoUseCaseImpl implements ActualizarMovimientoUseCase {

	private final MovimientoRepositoryPort movimientoRepository;
	private final MovimientoDomainService domainService;

	public Movimiento actualizar(Long id, Movimiento cambios) {
		// 1. Buscar movimiento
		Movimiento movimientoExistente = movimientoRepository.findById(id)
				.orElseThrow(() -> new MovimientoNoEncontradoException(id));

		Long cuentaId = movimientoExistente.getCuenta().getId();

		// 2. Obtener todos los movimientos para validar
		List<Movimiento> movimientos = movimientoRepository.findByCuentaIdOrderByFechaDesc(cuentaId);

		// 3. Validar que solo se pueda actualizar el último o único movimiento
		domainService.validarModificacionMovimiento(id, movimientos, Movimiento::getId);

		// 4. Obtener saldo base (movimiento anterior o saldo inicial)
		Cuenta cuenta = movimientoExistente.getCuenta();
		BigDecimal saldoBase = movimientoRepository.findTopByCuentaIdAndIdNotOrderByFechaDesc(cuentaId, id)
				.map(Movimiento::getSaldo).orElse(cuenta.getSaldoInicial());

		// 5. Normalizar valor según tipo
		BigDecimal valorNormalizado = domainService.normalizarValorSegunTipo(cambios.getValor(),
				cambios.getTipoMovimiento());

		// 6. Calcular nuevo saldo
		BigDecimal nuevoSaldo = domainService.calcularNuevoSaldo(saldoBase, valorNormalizado);

		// 7. Actualizar campos
		movimientoExistente.setTipoMovimiento(cambios.getTipoMovimiento());
		movimientoExistente.setValor(valorNormalizado);
		movimientoExistente.setFecha(cambios.getFecha() != null ? cambios.getFecha() : LocalDateTime.now());
		movimientoExistente.setSaldo(nuevoSaldo);

		return movimientoRepository.save(movimientoExistente);
	}
}
