package com.banco.operacionesbancarias.aplicacion.ports.output;

import java.util.List;
import java.util.Optional;

import com.banco.operacionesbancarias.dominio.modelo.Cuenta;

public interface CuentaRepositoryPort {
	Cuenta save(Cuenta cuenta);

	Optional<Cuenta> findById(Long id);

	Optional<Cuenta> findByNumeroCuenta(String numeroCuenta);

	List<Cuenta> findAll();

	List<Cuenta> findByClienteId(String clienteId);

	boolean existsByNumeroCuenta(String numeroCuenta);

	void deleteById(Long id);

	void delete(Cuenta cuenta);

	void marcarCuentasInactivas(String clienteId);

	void marcarCuentasActivas(String clienteId);
}
