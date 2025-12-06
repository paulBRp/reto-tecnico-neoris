package com.banco.gestionclientes.aplicacion.ports.input;

import com.banco.gestionclientes.dominio.modelo.Cliente;

public interface CrearClienteUseCase {
	Cliente crear(Cliente cliente);
}
