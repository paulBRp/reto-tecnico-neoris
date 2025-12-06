package com.banco.gestionclientes.aplicacion.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.banco.gestionclientes.aplicacion.ports.input.EliminarClienteUseCase;
import com.banco.gestionclientes.aplicacion.ports.output.ClienteRepositoryPort;
import com.banco.gestionclientes.aplicacion.ports.output.EventPublisherPort;
import com.banco.gestionclientes.dominio.excepciones.ClienteNoEncontradoException;
import com.banco.gestionclientes.dominio.excepciones.ErrorPublicacionEventoException;
import com.banco.gestionclientes.dominio.modelo.Cliente;

@Service
@RequiredArgsConstructor
public class EliminarClienteUseCaseImpl implements EliminarClienteUseCase {

	private final ClienteRepositoryPort repository;
	private final EventPublisherPort eventPublisher;

	@Override
	public void eliminar(Long id) {

		Cliente cliente = repository.findById(id).orElseThrow(() -> new ClienteNoEncontradoException(id));

		repository.deleteById(id);
		try {
			eventPublisher.clienteEliminado(cliente.getClienteId());
		} catch (Exception ex) {
			throw new ErrorPublicacionEventoException("No se pudo publicar el evento de eliminación del cliente", ex);
		}
	}
}