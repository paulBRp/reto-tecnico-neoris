package com.banco.gestionclientes.aplicacion.ports.input;

import com.banco.gestionclientes.dominio.modelo.Cliente;

public interface ActualizarClienteUseCase {
	Cliente actualizar(Long id, Cliente cliente);
}