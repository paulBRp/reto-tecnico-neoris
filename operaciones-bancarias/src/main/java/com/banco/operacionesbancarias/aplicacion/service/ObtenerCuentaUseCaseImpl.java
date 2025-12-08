package com.banco.operacionesbancarias.aplicacion.service;

import com.banco.operacionesbancarias.aplicacion.ports.input.ObtenerCuentaUseCase;
import com.banco.operacionesbancarias.aplicacion.ports.output.CuentaRepositoryPort;
import com.banco.operacionesbancarias.dominio.modelo.Cuenta;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
@Slf4j
public class ObtenerCuentaUseCaseImpl implements ObtenerCuentaUseCase {

	private final CuentaRepositoryPort cuentaRepository;
	private final ClienteNombre clienteNombreEnricher;

	@Override
	public List<Cuenta> listar() {
		List<Cuenta> cuentas = cuentaRepository.findAll();
		cuentas.forEach(clienteNombreEnricher::enriquecer);
		return cuentas;
	}

	@Override
	public Optional<Cuenta> buscarPorId(Long id) {
		return cuentaRepository.findById(id).map(cuenta -> {
			clienteNombreEnricher.enriquecer(cuenta);
			return cuenta;
		});
	}

	@Override
	public Optional<Cuenta> buscarPorNumeroCuenta(String numeroCuenta) {
		return cuentaRepository.findByNumeroCuenta(numeroCuenta).map(cuenta -> {
			clienteNombreEnricher.enriquecer(cuenta);
			return cuenta;
		});
	}
}
