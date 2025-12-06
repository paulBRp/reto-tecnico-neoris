package com.banco.gestionclientes.infraestructura.output.persistence.mapper;

import org.springframework.stereotype.Component;

import com.banco.gestionclientes.dominio.modelo.Cliente;
import com.banco.gestionclientes.infraestructura.output.persistence.entity.ClienteEntity;

@Component
public class ClientePersistenceMapper {

	public ClienteEntity toEntity(Cliente cliente) {
		ClienteEntity entity = new ClienteEntity();
		entity.setId(cliente.getId());
		entity.setClienteId(cliente.getClienteId());
		entity.setNombre(cliente.getNombre());
		entity.setGenero(cliente.getGenero());
		entity.setEdad(cliente.getEdad());
		entity.setIdentificacion(cliente.getIdentificacion());
		entity.setDireccion(cliente.getDireccion());
		entity.setTelefono(cliente.getTelefono());
		entity.setContrasena(cliente.getContrasena());
		entity.setContrasenaAnterior(cliente.getContrasenaAnterior());
		entity.setEstado(cliente.getEstado());
		entity.setFechaCreacion(cliente.getFechaCreacion());
		return entity;
	}

	public Cliente toDomain(ClienteEntity entity) {
		Cliente cliente = new Cliente();
		cliente.setId(entity.getId());
		cliente.setClienteId(entity.getClienteId());
		cliente.setNombre(entity.getNombre());
		cliente.setGenero(entity.getGenero());
		cliente.setEdad(entity.getEdad());
		cliente.setIdentificacion(entity.getIdentificacion());
		cliente.setDireccion(entity.getDireccion());
		cliente.setTelefono(entity.getTelefono());
		cliente.setContrasena(entity.getContrasena());
		cliente.setContrasenaAnterior(entity.getContrasenaAnterior());
		cliente.setEstado(entity.getEstado());
		cliente.setFechaCreacion(entity.getFechaCreacion());
		return cliente;
	}
}
