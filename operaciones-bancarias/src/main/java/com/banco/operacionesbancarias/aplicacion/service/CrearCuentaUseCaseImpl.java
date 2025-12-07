package com.banco.operacionesbancarias.aplicacion.service;

import com.banco.operacionesbancarias.aplicacion.ports.input.CrearCuentaUseCase;
import com.banco.operacionesbancarias.aplicacion.ports.output.ClienteServicePort;
import com.banco.operacionesbancarias.aplicacion.ports.output.CuentaRepositoryPort;
import com.banco.operacionesbancarias.dominio.excepciones.CuentaDuplicadaException;
import com.banco.operacionesbancarias.dominio.modelo.Cliente;
import com.banco.operacionesbancarias.dominio.modelo.Cuenta;
import com.banco.operacionesbancarias.dominio.service.CuentaDomainService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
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
		// 1. Validar duplicados
		if (cuentaRepository.existsByNumeroCuenta(cuenta.getNumeroCuenta())) {
			throw new CuentaDuplicadaException(cuenta.getNumeroCuenta());
		}

		// 2. Validar cliente externo
		Cliente cliente = clienteService.obtenerClientePorClienteId(cuenta.getClienteId());

		// 3. Enriquecer información de cuenta
		cuenta.setClienteNombre(cliente.getNombre());
		domainService.inicializarSaldoInicial(cuenta);

		// 4. Guardar cuenta
		Cuenta cuentaGuardada = cuentaRepository.save(cuenta);

		log.info("Cuenta {} creada con saldo inicial de {}", cuentaGuardada.getNumeroCuenta(),
				cuentaGuardada.getSaldoInicial());

		return cuentaGuardada;
	}
}
