package com.banco.operacionesbancarias.aplicacion.ports.input;

public interface GestionarCuentasClienteUseCase {
	void inactivarCuentasDeCliente(String clienteId);

	void activarCuentasDeCliente(String clienteId);

	void eliminarCuentasDeCliente(String clienteId);
}
