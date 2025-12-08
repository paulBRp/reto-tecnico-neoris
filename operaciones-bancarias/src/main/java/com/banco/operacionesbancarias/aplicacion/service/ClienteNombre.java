package com.banco.operacionesbancarias.aplicacion.service;

import com.banco.operacionesbancarias.aplicacion.ports.output.ClienteServicePort;
import com.banco.operacionesbancarias.dominio.modelo.Cliente;
import com.banco.operacionesbancarias.dominio.modelo.Cuenta;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class ClienteNombre {

	private final ClienteServicePort clienteService;

	public void enriquecer(Cuenta cuenta) {
		try {
			Optional<Cliente> clienteOpt = clienteService.obtenerClientePorClienteId(cuenta.getClienteId());

			if (clienteOpt.isPresent()) {
				Cliente cliente = clienteOpt.get();
				cuenta.setClienteNombre(cliente.getNombre());
			} else {
				cuenta.setClienteNombre("(Cliente no encontrado)");
				log.warn("No se encontró cliente con ID {}", cuenta.getClienteId());
			}

		} catch (Exception e) {
			cuenta.setClienteNombre("(Error al consultar cliente)");
			log.error("Error obteniendo nombre para clienteId {}: {}", cuenta.getClienteId(), e.getMessage());
		}
	}
}
