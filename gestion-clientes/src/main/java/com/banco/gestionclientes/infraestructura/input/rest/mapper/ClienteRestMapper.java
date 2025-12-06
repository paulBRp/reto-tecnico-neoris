package com.banco.gestionclientes.infraestructura.input.rest.mapper;

import com.banco.gestionclientes.dominio.modelo.Cliente;
import com.banco.gestionclientes.dominio.modelo.Persona;
import com.banco.gestionclientes.infraestructura.input.rest.dto.request.ActualizarClienteRequest;
import com.banco.gestionclientes.infraestructura.input.rest.dto.request.CrearClienteRequest;
import com.banco.gestionclientes.infraestructura.input.rest.dto.response.ClienteResponse;

public class ClienteRestMapper {

	public static Cliente toDomain(CrearClienteRequest request) {
		if (request == null) {
			return null;
		}

		Persona persona = new Persona();
		persona.setNombre(request.getNombre());
		persona.setGenero(request.getGenero());
		persona.setEdad(request.getEdad());
		persona.setIdentificacion(request.getIdentificacion());
		persona.setDireccion(request.getDireccion());
		persona.setTelefono(request.getTelefono());

		Cliente cliente = new Cliente();
		cliente.setNombre(persona.getNombre());
		cliente.setGenero(persona.getGenero());
		cliente.setEdad(persona.getEdad());
		cliente.setIdentificacion(persona.getIdentificacion());
		cliente.setDireccion(persona.getDireccion());
		cliente.setTelefono(persona.getTelefono());
		cliente.setContrasena(request.getContrasena());
		cliente.setEstado(true); // Por defecto activo

		return cliente;
	}

	public static Cliente toDomain(ActualizarClienteRequest request) {
		if (request == null) {
			return null;
		}

		Cliente cliente = new Cliente();
		cliente.setNombre(request.getNombre());
		cliente.setGenero(request.getGenero());
		cliente.setEdad(request.getEdad());
		cliente.setDireccion(request.getDireccion());
		cliente.setTelefono(request.getTelefono());
		cliente.setContrasena(request.getContrasena());
		cliente.setEstado(request.getEstado());

		return cliente;
	}

	public static ClienteResponse toResponse(Cliente cliente) {
		if (cliente == null) {
			return null;
		}

		return ClienteResponse.builder().id(cliente.getId()).clienteId(cliente.getClienteId())
				.nombre(cliente.getNombre()).genero(cliente.getGenero()).edad(cliente.getEdad())
				.identificacion(cliente.getIdentificacion()).direccion(cliente.getDireccion())
				.telefono(cliente.getTelefono()).estado(cliente.getEstado()).fechaCreacion(cliente.getFechaCreacion())
				.build();
	}
}