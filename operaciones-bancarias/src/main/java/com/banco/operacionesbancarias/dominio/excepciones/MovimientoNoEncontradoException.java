package com.banco.operacionesbancarias.dominio.excepciones;

public class MovimientoNoEncontradoException extends RuntimeException {

	private static final long serialVersionUID = 8925317646518551760L;

	public MovimientoNoEncontradoException(Long id) {
		super("Movimiento no encontrado con ID: " + id);
	}
}
