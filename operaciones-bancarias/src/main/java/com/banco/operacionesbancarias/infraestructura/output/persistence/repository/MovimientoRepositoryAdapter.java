package com.banco.operacionesbancarias.infraestructura.output.persistence.repository;

import com.banco.operacionesbancarias.aplicacion.ports.output.MovimientoRepositoryPort;
import com.banco.operacionesbancarias.dominio.modelo.Cuenta;
import com.banco.operacionesbancarias.dominio.modelo.Movimiento;
import com.banco.operacionesbancarias.infraestructura.output.persistence.mapper.CuentaPersistenceMapper;
import com.banco.operacionesbancarias.infraestructura.output.persistence.mapper.MovimientoPersistenceMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class MovimientoRepositoryAdapter implements MovimientoRepositoryPort {

	private final MovimientoRepositoryJpa movimientoRepositoryJpa;
	private final MovimientoPersistenceMapper movimientoMapper;
	private final CuentaPersistenceMapper cuentaMapper;

	@Override
	@Transactional
	public Movimiento save(Movimiento movimiento) {
		return movimientoMapper.toDomain(movimientoRepositoryJpa.save(movimientoMapper.toEntity(movimiento)));
	}

	@Override
	@Transactional(readOnly = true)
	public Optional<Movimiento> findById(Long id) {
		return movimientoRepositoryJpa.findById(id).map(movimientoMapper::toDomain);
	}

	@Override
	@Transactional(readOnly = true)
	public List<Movimiento> findByCuentaOrderByFechaDesc(Cuenta cuenta) {
		return movimientoRepositoryJpa.findByCuentaOrderByFechaDesc(cuentaMapper.toEntity(cuenta)).stream()
				.map(movimientoMapper::toDomain).collect(Collectors.toList());
	}

	@Override
	@Transactional(readOnly = true)
	public List<Movimiento> findByCuentaIdOrderByFechaDesc(Long cuentaId) {
		return movimientoRepositoryJpa.findByCuentaIdOrderByFechaDesc(cuentaId).stream().map(movimientoMapper::toDomain)
				.collect(Collectors.toList());
	}

	@Override
	@Transactional(readOnly = true)
	public List<Movimiento> findByCuentaAndFechaBetweenOrderByFechaAsc(Cuenta cuenta, LocalDateTime fechaInicio,
			LocalDateTime fechaFin) {
		return movimientoRepositoryJpa
				.findByCuentaAndFechaBetweenOrderByFechaAsc(cuentaMapper.toEntity(cuenta), fechaInicio, fechaFin)
				.stream().map(movimientoMapper::toDomain).collect(Collectors.toList());
	}

	@Override
	@Transactional(readOnly = true)
	public Optional<Movimiento> findTopByCuentaIdOrderByFechaDesc(Long cuentaId) {
		return movimientoRepositoryJpa.findTopByCuentaIdOrderByFechaDesc(cuentaId).map(movimientoMapper::toDomain);
	}

	@Override
	@Transactional(readOnly = true)
	public Optional<Movimiento> findTopByCuentaIdAndIdNotOrderByFechaDesc(Long cuentaId, Long movimientoId) {
		return movimientoRepositoryJpa.findTopByCuentaIdAndIdNotOrderByFechaDesc(cuentaId, movimientoId)
				.map(movimientoMapper::toDomain);
	}

	@Override
	@Transactional(readOnly = true)
	public boolean existsByCuentaId(Long cuentaId) {
		return movimientoRepositoryJpa.existsByCuentaId(cuentaId);
	}

	@Override
	@Transactional
	public void deleteAllByCuentaId(Long cuentaId) {
		movimientoRepositoryJpa.deleteAllByCuentaId(cuentaId);
	}

	@Override
	@Transactional
	public void delete(Movimiento movimiento) {
		movimientoRepositoryJpa.delete(movimientoMapper.toEntity(movimiento));
	}
}