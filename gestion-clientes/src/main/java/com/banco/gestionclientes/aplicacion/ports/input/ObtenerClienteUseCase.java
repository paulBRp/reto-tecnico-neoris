package com.banco.gestionclientes.aplicacion.ports.input;

import java.util.List;
import java.util.Optional;

import com.banco.gestionclientes.dominio.modelo.Cliente;

public interface ObtenerClienteUseCase {

	Optional<Cliente> obtenerPorId(Long id);

	Optional<Cliente> obtenerPorClienteId(String clienteId);

	List<Cliente> listarTodos();

	Cliente buscarPorId(Long id);
}