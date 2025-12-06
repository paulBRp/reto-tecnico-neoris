package com.banco.gestionclientes.dominio.service;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.banco.gestionclientes.dominio.modelo.Cliente;

@Service
public class ClienteDomainService {

	public void validarCambioContrasena(String nueva, Cliente actual, PasswordChecker checker) {

		if (checker.matches(nueva, actual.getContrasena())) {
			throw new IllegalArgumentException("La nueva contraseña no puede ser igual a la actual");
		}

		if (actual.getContrasenaAnterior() != null && checker.matches(nueva, actual.getContrasenaAnterior())) {
			throw new IllegalArgumentException("La nueva contraseña no puede ser igual a la anterior");
		}
	}

	public void aplicarActualizacion(Cliente actual, Cliente cambios) {
		if (cambios.getNombre() != null && !cambios.getNombre().isBlank()) {
			actual.setNombre(cambios.getNombre());
		}
		if (cambios.getGenero() != null) {
			actual.setGenero(cambios.getGenero());
		}
		if (cambios.getEdad() != null) {
			actual.setEdad(cambios.getEdad());
		}
		if (cambios.getIdentificacion() != null && !cambios.getIdentificacion().isBlank()) {
			actual.setIdentificacion(cambios.getIdentificacion());
		}
		if (cambios.getDireccion() != null && !cambios.getDireccion().isBlank()) {
			actual.setDireccion(cambios.getDireccion());
		}
		if (cambios.getTelefono() != null && !cambios.getTelefono().isBlank()) {
			actual.setTelefono(cambios.getTelefono());
		}
		if (cambios.getEstado() != null) {
			actual.setEstado(cambios.getEstado());
		}
	}

	public boolean cambioEstado(Cliente old, Cliente updated) {
		return !old.getEstado().equals(updated.getEstado());
	}

	public String generarClienteId() {
		return "CLI-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
	}

	public interface PasswordChecker {
		boolean matches(String raw, String encoded);
	}
}
