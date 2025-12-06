package com.banco.gestionclientes.aplicacion.ports.output;

public interface EventPublisherPort {

	void clienteCreado(String clienteId);

	void clienteActualizado(String clienteId);

	void clienteEliminado(String clienteId);

	void clienteActivado(String clienteId);

	void clienteDesactivado(String clienteId);
}