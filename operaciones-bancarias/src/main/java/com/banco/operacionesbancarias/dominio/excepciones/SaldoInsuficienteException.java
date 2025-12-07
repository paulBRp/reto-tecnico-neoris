package com.banco.operacionesbancarias.dominio.excepciones;

public class SaldoInsuficienteException extends RuntimeException {

	private static final long serialVersionUID = 8042174665543315598L;

	public SaldoInsuficienteException() {
		super("Saldo no disponible para realizar la operación");
	}

	public SaldoInsuficienteException(String numeroCuenta) {
		super("Saldo no disponible en la cuenta: " + numeroCuenta);
	}
}
