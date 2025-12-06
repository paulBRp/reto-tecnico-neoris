package com.banco.gestionclientes.dominio.excepciones;

public class ErrorPublicacionEventoException extends RuntimeException {

	private static final long serialVersionUID = 7595895126179159560L;

	public ErrorPublicacionEventoException(String mensaje) {
		super(mensaje);
	}

	public ErrorPublicacionEventoException(String mensaje, Throwable causa) {
		super(mensaje, causa);
	}
}
