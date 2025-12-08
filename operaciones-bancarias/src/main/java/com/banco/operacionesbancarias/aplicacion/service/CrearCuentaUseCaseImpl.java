package com.banco.operacionesbancarias.aplicacion.service;

import com.banco.operacionesbancarias.aplicacion.ports.input.CrearCuentaUseCase;
import com.banco.operacionesbancarias.aplicacion.ports.output.ClienteServicePort;
import com.banco.operacionesbancarias.aplicacion.ports.output.CuentaRepositoryPort;
import com.banco.operacionesbancarias.dominio.excepciones.ClienteNoEncontradoException;
import com.banco.operacionesbancarias.dominio.excepciones.CuentaDuplicadaException;
import com.banco.operacionesbancarias.dominio.modelo.Cliente;
import com.banco.operacionesbancarias.dominio.modelo.Cuenta;
import com.banco.operacionesbancarias.dominio.service.CuentaDomainService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class CrearCuentaUseCaseImpl implements CrearCuentaUseCase {

	private final CuentaRepositoryPort cuentaRepository;
	private final ClienteServicePort clienteService;
	private final CuentaDomainService domainService;

	@Override
	public Cuenta crear(Cuenta cuenta) {
		log.info("Creando cuenta {} para cliente: {}", cuenta.getNumeroCuenta(), cuenta.getClienteId());

		// 1. Validar duplicados
		if (cuentaRepository.existsByNumeroCuenta(cuenta.getNumeroCuenta())) {
			log.warn("La cuenta {} ya existe", cuenta.getNumeroCuenta());
			throw new CuentaDuplicadaException(cuenta.getNumeroCuenta());
		}

		// 2. Validar cliente externo - LANZAR EXCEPCIÓN SI NO EXISTE
		Cliente cliente = clienteService.obtenerClientePorClienteId(cuenta.getClienteId()).orElseThrow(() -> {
			log.warn("No se encontró cliente con ID {}", cuenta.getClienteId());
			return new ClienteNoEncontradoException("Cliente no encontrado con ClienteId: " + cuenta.getClienteId());
		});

		// 3. Asignar nombre del cliente a la cuenta
		cuenta.setClienteNombre(cliente.getNombre());

		// 4. Enriquecer información de cuenta
		domainService.inicializarSaldoInicial(cuenta);

		// 5. Guardar cuenta
		Cuenta cuentaGuardada = cuentaRepository.save(cuenta);

		log.info("Cuenta {} creada con saldo inicial de {}", cuentaGuardada.getNumeroCuenta(),
				cuentaGuardada.getSaldoInicial());

		return cuentaGuardada;
	}
}
