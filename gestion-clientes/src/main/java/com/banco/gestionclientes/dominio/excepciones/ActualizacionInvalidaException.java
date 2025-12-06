package com.banco.gestionclientes.dominio.excepciones;

public class ActualizacionInvalidaException extends RuntimeException {

	private static final long serialVersionUID = 9158288120339227165L;

	public ActualizacionInvalidaException(String mensaje) {
		super(mensaje);
	}

	public ActualizacionInvalidaException(String mensaje, Throwable causa) {
		super(mensaje, causa);
	}
}
