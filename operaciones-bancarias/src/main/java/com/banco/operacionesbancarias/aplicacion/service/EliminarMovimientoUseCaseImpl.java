package com.banco.operacionesbancarias.aplicacion.service;

import com.banco.operacionesbancarias.aplicacion.ports.input.EliminarMovimientoUseCase;
import com.banco.operacionesbancarias.aplicacion.ports.output.MovimientoRepositoryPort;
import com.banco.operacionesbancarias.dominio.excepciones.MovimientoNoEncontradoException;
import com.banco.operacionesbancarias.dominio.modelo.Movimiento;
import com.banco.operacionesbancarias.dominio.service.MovimientoDomainService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class EliminarMovimientoUseCaseImpl implements EliminarMovimientoUseCase {

	private final MovimientoRepositoryPort movimientoRepository;
	private final MovimientoDomainService domainService;

	@Override
	public void eliminar(Long id) {
		// 1. Buscar movimiento
		Movimiento movimiento = movimientoRepository.findById(id)
				.orElseThrow(() -> new MovimientoNoEncontradoException(id));

		Long cuentaId = movimiento.getCuenta().getId();

		// 2. Obtener todos los movimientos para validar
		List<Movimiento> movimientos = movimientoRepository.findByCuentaIdOrderByFechaDesc(cuentaId);

		// 3. Validar que solo se pueda eliminar el último o único movimiento
		domainService.validarModificacionMovimiento(id, movimientos, Movimiento::getId);

		// 4. Eliminar movimiento
		movimientoRepository.delete(movimiento);
	}
}
