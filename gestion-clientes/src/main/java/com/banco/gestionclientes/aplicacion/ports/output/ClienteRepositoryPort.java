package com.banco.gestionclientes.aplicacion.ports.output;

import java.util.List;
import java.util.Optional;

import com.banco.gestionclientes.dominio.modelo.Cliente;

public interface ClienteRepositoryPort {
	Cliente save(Cliente cliente);

	Optional<Cliente> findById(Long id);

	Optional<Cliente> findByClienteId(String clienteId);

	Optional<Cliente> findByIdentificacion(String id);

	List<Cliente> findAll();

	void deleteById(Long id);
}
