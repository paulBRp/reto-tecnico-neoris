package com.banco.operacionesbancarias.infraestructura.output.client.mapper;

import com.banco.operacionesbancarias.dominio.enums.Genero;
import com.banco.operacionesbancarias.dominio.modelo.Cliente;
import com.banco.operacionesbancarias.infraestructura.output.client.dto.response.ClienteResponse;

import org.springframework.stereotype.Component;

/**
 * Mapper para convertir entre ClienteDTO (respuesta del servicio externo) y
 * Cliente (modelo de dominio)
 */
@Component
public class ClienteClientMapper {

	public Cliente toDomain(ClienteResponse response) {
		if (response == null) {
			return null;
		}

		return Cliente.builder()
				// Campos de Persona
				.id(response.getId()).nombre(response.getNombre()).genero(mapGenero(response.getGenero()))
				.edad(response.getEdad()).identificacion(response.getIdentificacion())
				.direccion(response.getDireccion()).telefono(response.getTelefono())
				// Campos de Cliente
				.clienteId(response.getClienteId()).estado(response.getEstado())
				.fechaCreacion(response.getFechaCreacion()).build();
	}

	private Genero mapGenero(String genero) {
		if (genero == null) {
			return null;
		}
		try {
			return Genero.valueOf(genero.toUpperCase());
		} catch (IllegalArgumentException e) {
			return null;
		}
	}
}