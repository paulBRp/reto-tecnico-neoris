package com.banco.operacionesbancarias.infraestructura.output.persistence.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.banco.operacionesbancarias.infraestructura.output.persistence.entity.CuentaEntity;

@Repository
public interface CuentaRepositoryJpa extends JpaRepository<CuentaEntity, Long> {
	Optional<CuentaEntity> findByNumeroCuenta(String numeroCuenta);

	boolean existsByNumeroCuenta(String numeroCuenta);

	List<CuentaEntity> findByClienteId(String clienteId);

	@Modifying
	@Query("UPDATE CuentaEntity c SET c.estado = false WHERE c.clienteId = :clienteId")
	void marcarCuentasInactivas(@Param("clienteId") String clienteId);

	@Modifying
	@Query("UPDATE CuentaEntity c SET c.estado = true WHERE c.clienteId = :clienteId")
	void marcarCuentasActivas(String clienteId);
}