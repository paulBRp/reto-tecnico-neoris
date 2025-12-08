package com.banco.gestionclientes.dominio.excepciones;

public class ClienteYaExisteException extends RuntimeException {
	private static final long serialVersionUID = -111224161024123196L;

	public ClienteYaExisteException(String clienteId) {
		super("El cliente con  '" + clienteId + "' ya existe.");
	}

	public ClienteYaExisteException(String clienteId, Throwable causa) {
		super("El cliente con  '" + clienteId + "' ya existe.", causa);
	}
}
