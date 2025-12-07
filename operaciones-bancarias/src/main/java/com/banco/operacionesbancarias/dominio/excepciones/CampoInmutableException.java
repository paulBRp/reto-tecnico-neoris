package com.banco.operacionesbancarias.dominio.excepciones;

public class CampoInmutableException extends RuntimeException {

	private static final long serialVersionUID = -1767721929788047878L;

	public CampoInmutableException(String campo) {
		super("El campo '" + campo + "' no puede ser modificado");
	}
}