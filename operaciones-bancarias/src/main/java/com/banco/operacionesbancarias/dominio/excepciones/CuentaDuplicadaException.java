package com.banco.operacionesbancarias.dominio.excepciones;

public class CuentaDuplicadaException extends RuntimeException {
	private static final long serialVersionUID = 752996752140755366L;

	public CuentaDuplicadaException(String numeroCuenta) {
		super("Ya existe una cuenta con el número: " + numeroCuenta);
	}
}
