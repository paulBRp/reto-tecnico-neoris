package com.banco.operacionesbancarias.dominio.excepciones;

public class ClienteNoEncontradoException extends RuntimeException {

	private static final long serialVersionUID = 3508746646956540152L;

	public ClienteNoEncontradoException(String clienteId) {
		super("No se encontró el cliente con ID: " + clienteId);
	}
}
