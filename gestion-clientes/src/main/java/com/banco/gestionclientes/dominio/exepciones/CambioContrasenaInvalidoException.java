package com.banco.gestionclientes.dominio.exepciones;

public class CambioContrasenaInvalidoException extends RuntimeException {

	private static final long serialVersionUID = 2834111102218440221L;

	public CambioContrasenaInvalidoException(String mensaje) {
		super(mensaje);
	}

	public CambioContrasenaInvalidoException(String mensaje, Throwable causa) {
		super(mensaje, causa);
	}
}
