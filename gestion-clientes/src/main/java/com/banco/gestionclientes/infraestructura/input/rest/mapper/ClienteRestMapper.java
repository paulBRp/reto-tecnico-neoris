package com.banco.gestionclientes.infraestructura.input.rest.mapper;

import com.banco.gestionclientes.dominio.modelo.Cliente;
import com.banco.gestionclientes.infraestructura.input.rest.dto.ClienteDTO;

public class ClienteRestMapper {

	public static Cliente toDomain(ClienteDTO dto) {
		Cliente cliente = new Cliente();
		cliente.setNombre(dto.getNombre());
		cliente.setGenero(dto.getGenero());
		cliente.setEdad(dto.getEdad());
		cliente.setIdentificacion(dto.getIdentificacion());
		cliente.setDireccion(dto.getDireccion());
		cliente.setTelefono(dto.getTelefono());
		cliente.setContrasena(dto.getContrasena());
		cliente.setEstado(dto.getEstado());
		cliente.setClienteId(dto.getClienteId());
		return cliente;
	}

	public static ClienteDTO toDTO(Cliente cliente) {
		ClienteDTO dto = new ClienteDTO();
		dto.setNombre(cliente.getNombre());
		dto.setGenero(cliente.getGenero());
		dto.setEdad(cliente.getEdad());
		dto.setIdentificacion(cliente.getIdentificacion());
		dto.setDireccion(cliente.getDireccion());
		dto.setTelefono(cliente.getTelefono());
		dto.setContrasena(cliente.getContrasena());
		dto.setEstado(cliente.getEstado());
		dto.setClienteId(cliente.getClienteId());
		return dto;
	}
}
