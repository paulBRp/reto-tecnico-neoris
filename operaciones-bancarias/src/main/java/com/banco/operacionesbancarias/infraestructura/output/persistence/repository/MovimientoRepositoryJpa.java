package com.banco.operacionesbancarias.infraestructura.output.persistence.repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.banco.operacionesbancarias.infraestructura.output.persistence.entity.CuentaEntity;
import com.banco.operacionesbancarias.infraestructura.output.persistence.entity.MovimientoEntity;

@Repository
public interface MovimientoRepositoryJpa extends JpaRepository<MovimientoEntity, Long> {
	List<MovimientoEntity> findByCuentaOrderByFechaDesc(CuentaEntity cuenta);

	List<MovimientoEntity> findByCuentaAndFechaBetweenOrderByFechaAsc(CuentaEntity cuenta, LocalDateTime fechaInicio,
			LocalDateTime fechaFin);

	List<MovimientoEntity> findByCuentaIdOrderByFechaDesc(Long cuentaId);

	Optional<MovimientoEntity> findTopByCuentaIdOrderByFechaDesc(Long cuentaId);

	Optional<MovimientoEntity> findTopByCuentaIdAndIdNotOrderByFechaDesc(Long cuentaId, Long excludeId);

	void deleteAllByCuentaId(Long cuentaId);

	boolean existsByCuentaId(Long cuentaId);
}
