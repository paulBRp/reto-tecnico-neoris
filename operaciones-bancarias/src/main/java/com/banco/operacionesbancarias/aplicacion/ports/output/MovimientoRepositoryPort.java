package com.banco.operacionesbancarias.aplicacion.ports.output;

import java.util.List;
import java.time.LocalDateTime;
import java.util.Optional;

import com.banco.operacionesbancarias.dominio.modelo.Cuenta;
import com.banco.operacionesbancarias.dominio.modelo.Movimiento;

public interface MovimientoRepositoryPort {
	Movimiento save(Movimiento movimiento);

	Optional<Movimiento> findById(Long id);

	List<Movimiento> findByCuentaOrderByFechaDesc(Cuenta cuenta);

	List<Movimiento> findByCuentaIdOrderByFechaDesc(Long cuentaId);

	List<Movimiento> findByCuentaAndFechaBetweenOrderByFechaAsc(Cuenta cuenta, LocalDateTime fechaInicio,
			LocalDateTime fechaFin);

	Optional<Movimiento> findTopByCuentaIdOrderByFechaDesc(Long cuentaId);

	Optional<Movimiento> findTopByCuentaIdAndIdNotOrderByFechaDesc(Long cuentaId, Long movimientoId);

	boolean existsByCuentaId(Long cuentaId);

	void deleteAllByCuentaId(Long cuentaId);

	void delete(Movimiento movimiento);
}
