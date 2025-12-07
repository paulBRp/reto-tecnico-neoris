package com.banco.operacionesbancarias.aplicacion.service;

import com.banco.operacionesbancarias.aplicacion.ports.input.EliminarCuentaUseCase;
import com.banco.operacionesbancarias.aplicacion.ports.input.GestionarCuentasClienteUseCase;
import com.banco.operacionesbancarias.aplicacion.ports.output.CuentaRepositoryPort;
import com.banco.operacionesbancarias.dominio.modelo.Cuenta;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class GestionarCuentasClienteUseCaseImpl implements GestionarCuentasClienteUseCase {

	private final CuentaRepositoryPort cuentaRepository;
	private final EliminarCuentaUseCase eliminarCuentaUseCase;

	@Override
	public void inactivarCuentasDeCliente(String clienteId) {
		cuentaRepository.marcarCuentasInactivas(clienteId);
		log.info("Cuentas del cliente {} marcadas como inactivas", clienteId);
	}

	@Override
	public void activarCuentasDeCliente(String clienteId) {
		cuentaRepository.marcarCuentasActivas(clienteId);
		log.info("Cuentas del cliente {} marcadas como activas", clienteId);
	}

	@Override
	public void eliminarCuentasDeCliente(String clienteId) {
		List<Cuenta> cuentas = cuentaRepository.findByClienteId(clienteId);

		if (cuentas.isEmpty()) {
			log.warn("No se encontraron cuentas para el cliente {}", clienteId);
			return;
		}

		log.info("Eliminando {} cuentas del cliente {}", cuentas.size(), clienteId);
		cuentas.forEach(cuenta -> eliminarCuentaUseCase.eliminar(cuenta.getId()));
	}
}