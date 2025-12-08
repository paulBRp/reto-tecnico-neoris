package com.banco.gestionclientes.aplicacion.service;

import org.springframework.stereotype.Service;

import com.banco.gestionclientes.aplicacion.ports.input.CrearClienteUseCase;
import com.banco.gestionclientes.aplicacion.ports.output.ClienteRepositoryPort;
import com.banco.gestionclientes.aplicacion.ports.output.EventPublisherPort;
import com.banco.gestionclientes.dominio.excepciones.ClienteYaExisteException;
import com.banco.gestionclientes.dominio.excepciones.ErrorPublicacionEventoException;
import com.banco.gestionclientes.dominio.modelo.Cliente;
import com.banco.gestionclientes.dominio.service.ClienteDomainService;

import lombok.RequiredArgsConstructor;

import org.springframework.security.crypto.password.PasswordEncoder;

@Service
@RequiredArgsConstructor
public class CrearClienteUseCaseImpl implements CrearClienteUseCase {

	private final ClienteRepositoryPort repository;
	private final PasswordEncoder passwordEncoder;
	private final EventPublisherPort eventPublisher;
	private final ClienteDomainService domainService;

	@Override
	public Cliente crear(Cliente cliente) {

		// 1. Generar clienteId si no existe
		if (cliente.getClienteId() == null || cliente.getClienteId().isBlank()) {
			String nuevoId = domainService.generarClienteId();
			cliente.setClienteId(nuevoId);
		}

		// 2. Validar que el clienteId no exista
		if (repository.findByClienteId(cliente.getClienteId()).isPresent()) {
			throw new ClienteYaExisteException("ID: " + cliente.getClienteId());
		}

		// 3. Validar que la identificación no exista (NUEVO)
		if (repository.findByIdentificacion(cliente.getIdentificacion()).isPresent()) {
			throw new ClienteYaExisteException("identificación: " + cliente.getIdentificacion());
		}

		// 4. Codificar contraseña
		String contrasenaCodificada = passwordEncoder.encode(cliente.getContrasena());
		cliente.setContrasena(contrasenaCodificada);

		// 5. Guardar cliente
		Cliente clienteCreado = repository.save(cliente);

		// 6. Publicar evento
		try {
			eventPublisher.clienteCreado(clienteCreado.getClienteId());
		} catch (Exception ex) {
			throw new ErrorPublicacionEventoException("No se pudo publicar el evento de creación del cliente", ex);
		}

		return clienteCreado;
	}

}