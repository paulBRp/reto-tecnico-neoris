package com.banco.gestionclientes.infraestructura.output.persistence.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Component;

import com.banco.gestionclientes.aplicacion.ports.output.ClienteRepositoryPort;
import com.banco.gestionclientes.dominio.modelo.Cliente;
import com.banco.gestionclientes.infraestructura.output.persistence.entity.ClienteEntity;
import com.banco.gestionclientes.infraestructura.output.persistence.mapper.ClientePersistenceMapper;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class ClienteRepositoryAdapter implements ClienteRepositoryPort {

	private final ClienteRepositoryJpa clienteRepositoryJpa;
	private final ClientePersistenceMapper mapper;

	@Override
	public Cliente save(Cliente cliente) {
		ClienteEntity entity = mapper.toEntity(cliente);
		ClienteEntity saved = clienteRepositoryJpa.save(entity);
		return mapper.toDomain(saved);
	}

	@Override
	public Optional<Cliente> findById(Long id) {
		return clienteRepositoryJpa.findById(id).map(mapper::toDomain);
	}

	@Override
	public Optional<Cliente> findByClienteId(String clienteId) {
		return clienteRepositoryJpa.findByClienteId(clienteId).map(mapper::toDomain);
	}

	@Override
	public List<Cliente> findAll() {
		return clienteRepositoryJpa.findAll().stream().map(mapper::toDomain).toList();
	}

	@Override
	public void deleteById(Long id) {
		clienteRepositoryJpa.deleteById(id);
	}

	@Override
	public Optional<Cliente> findByIdentificacion(String id) {
		// TODO Auto-generated method stub
		return clienteRepositoryJpa.findByIdentificacion(id).map(mapper::toDomain);
	}
}
