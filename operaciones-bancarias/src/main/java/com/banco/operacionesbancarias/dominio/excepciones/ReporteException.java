package com.banco.operacionesbancarias.dominio.excepciones;

public class ReporteException extends RuntimeException {

	private static final long serialVersionUID = -6840843875588907101L;

	public ReporteException(String mensaje) {
		super(mensaje);
	}

	public ReporteException(String mensaje, Throwable causa) {
		super(mensaje, causa);
	}
}
