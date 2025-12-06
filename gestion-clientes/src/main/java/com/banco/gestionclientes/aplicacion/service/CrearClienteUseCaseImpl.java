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

		if (cliente.getClienteId() == null || cliente.getClienteId().isBlank()) {
			String nuevoId = domainService.generarClienteId();
			cliente.setClienteId(nuevoId);
		}

		if (repository.findByClienteId(cliente.getClienteId()).isPresent()) {
			throw new ClienteYaExisteException(cliente.getClienteId());
		}

		String contrasenaCodificada = passwordEncoder.encode(cliente.getContrasena());
		cliente.setContrasena(contrasenaCodificada);

		Cliente clienteCreado = repository.save(cliente);

		try {
			eventPublisher.clienteCreado(clienteCreado.getClienteId());
		} catch (Exception ex) {
			throw new ErrorPublicacionEventoException("No se pudo publicar el evento de creación del cliente", ex);
		}

		return clienteCreado;
	}
}