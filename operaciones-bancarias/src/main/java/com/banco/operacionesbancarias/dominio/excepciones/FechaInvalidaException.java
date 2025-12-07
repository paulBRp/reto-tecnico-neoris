package com.banco.operacionesbancarias.dominio.excepciones;

public class FechaInvalidaException extends RuntimeException {
	private static final long serialVersionUID = -2403097184507293233L;

	public FechaInvalidaException(String mensaje) {
		super(mensaje);
	}

}
