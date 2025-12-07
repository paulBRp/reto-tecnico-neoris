package com.banco.operacionesbancarias.infraestructura.output.persistence.repository;

import com.banco.operacionesbancarias.aplicacion.ports.output.CuentaRepositoryPort;
import com.banco.operacionesbancarias.dominio.modelo.Cuenta;
import com.banco.operacionesbancarias.infraestructura.output.persistence.mapper.CuentaPersistenceMapper;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class CuentaRepositoryAdapter implements CuentaRepositoryPort {

	private final CuentaRepositoryJpa cuentaRepositoryJpa;
	private final CuentaPersistenceMapper mapper;

	@Override
	@Transactional
	public Cuenta save(Cuenta cuenta) {
		return mapper.toDomain(cuentaRepositoryJpa.save(mapper.toEntity(cuenta)));
	}

	@Override
	@Transactional(readOnly = true)
	public Optional<Cuenta> findById(Long id) {
		return cuentaRepositoryJpa.findById(id).map(mapper::toDomain);
	}

	@Override
	@Transactional(readOnly = true)
	public Optional<Cuenta> findByNumeroCuenta(String numeroCuenta) {
		return cuentaRepositoryJpa.findByNumeroCuenta(numeroCuenta).map(mapper::toDomain);
	}

	@Override
	@Transactional(readOnly = true)
	public List<Cuenta> findAll() {
		return cuentaRepositoryJpa.findAll().stream().map(mapper::toDomain).collect(Collectors.toList());
	}

	@Override
	@Transactional(readOnly = true)
	public List<Cuenta> findByClienteId(String clienteId) {
		return cuentaRepositoryJpa.findByClienteId(clienteId).stream().map(mapper::toDomain)
				.collect(Collectors.toList());
	}

	@Override
	@Transactional(readOnly = true)
	public boolean existsByNumeroCuenta(String numeroCuenta) {
		return cuentaRepositoryJpa.existsByNumeroCuenta(numeroCuenta);
	}

	@Override
	@Transactional
	public void deleteById(Long id) {
		cuentaRepositoryJpa.deleteById(id);
	}

	@Override
	@Transactional
	public void delete(Cuenta cuenta) {
		cuentaRepositoryJpa.delete(mapper.toEntity(cuenta));
	}

	@Override
	@Transactional
	public void marcarCuentasInactivas(String clienteId) {
		cuentaRepositoryJpa.marcarCuentasInactivas(clienteId);
	}

	@Override
	@Transactional
	public void marcarCuentasActivas(String clienteId) {
		cuentaRepositoryJpa.marcarCuentasActivas(clienteId);
	}
}