package com.banco.operacionesbancarias.dominio.excepciones;

public class MovimientoInvalidoException extends RuntimeException {

	private static final long serialVersionUID = 3148565535970457306L;

	public MovimientoInvalidoException(String mensaje) {
		super(mensaje);
	}
}