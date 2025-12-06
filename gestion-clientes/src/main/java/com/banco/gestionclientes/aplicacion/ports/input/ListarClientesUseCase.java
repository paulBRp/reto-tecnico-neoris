package com.banco.gestionclientes.aplicacion.ports.input;

import java.util.List;

import com.banco.gestionclientes.dominio.modelo.Cliente;

public interface ListarClientesUseCase {
	List<Cliente> listar();
}