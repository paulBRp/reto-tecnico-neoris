package com.banco.operacionesbancarias.dominio.excepciones;

public class CuentaInactivaException extends RuntimeException {
	private static final long serialVersionUID = 6858353091480737256L;

	public CuentaInactivaException(String numeroCuenta) {
		super("No se pueden registrar movimientos en una cuenta inactiva: " + numeroCuenta);
	}
}
