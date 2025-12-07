package com.banco.operacionesbancarias.aplicacion.service;

import com.banco.operacionesbancarias.aplicacion.ports.input.ObtenerCuentaUseCase;
import com.banco.operacionesbancarias.aplicacion.ports.output.ClienteServicePort;
import com.banco.operacionesbancarias.aplicacion.ports.output.CuentaRepositoryPort;
import com.banco.operacionesbancarias.dominio.excepciones.ClienteNoEncontradoException;
import com.banco.operacionesbancarias.dominio.modelo.Cliente;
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
	private final ClienteServicePort clienteService;

	@Override
	public List<Cuenta> listar() {
		List<Cuenta> cuentas = cuentaRepository.findAll();
		cuentas.forEach(this::enriquecerConNombreCliente);
		return cuentas;
	}

	@Override
	public Optional<Cuenta> buscarPorId(Long id) {
		return cuentaRepository.findById(id).map(cuenta -> {
			enriquecerConNombreCliente(cuenta);
			return cuenta;
		});
	}

	@Override
	public Optional<Cuenta> buscarPorNumeroCuenta(String numeroCuenta) {
		return cuentaRepository.findByNumeroCuenta(numeroCuenta).map(cuenta -> {
			enriquecerConNombreCliente(cuenta);
			return cuenta;
		});
	}

	private void enriquecerConNombreCliente(Cuenta cuenta) {
		try {
			Cliente cliente = clienteService.obtenerClientePorClienteId(cuenta.getClienteId());
			cuenta.setClienteNombre(cliente.getNombre());

		} catch (ClienteNoEncontradoException e) {
			cuenta.setClienteNombre("(Cliente no encontrado)");
			log.warn("No se encontró cliente con ID {}: {}", cuenta.getClienteId(), e.getMessage());

		} catch (Exception e) {
			cuenta.setClienteNombre("(Error al consultar cliente)");
			log.error("Error obteniendo nombre para clienteId {}: {}", cuenta.getClienteId(), e.getMessage());
		}
	}
}