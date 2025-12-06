package com.banco.gestionclientes.dominio.exepciones;

public class ClienteNoEncontradoException extends RuntimeException {
	private static final long serialVersionUID = 3861859347010024378L;

	public ClienteNoEncontradoException(Long id) {
		super("Cliente no encontrado con id " + id);
	}
}