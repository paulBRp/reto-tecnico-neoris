package com.banco.operacionesbancarias.dominio.excepciones;

public class CuentaNoEncontradaException extends RuntimeException {
	private static final long serialVersionUID = -322069298977626628L;

	public CuentaNoEncontradaException(Long id) {
		super("Cuenta no encontrada con ID: " + id);
	}

	public CuentaNoEncontradaException(String numeroCuenta) {
		super("Cuenta no encontrada con número: " + numeroCuenta);
	}
}
