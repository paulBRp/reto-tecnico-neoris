package com.banco.operacionesbancarias.aplicacion.ports.output;

import java.util.Optional;

import com.banco.operacionesbancarias.dominio.modelo.Cliente;

public interface ClienteServicePort {

	Optional<Cliente> obtenerClientePorClienteId(String clienteId);

	Optional<Cliente> obtenerClientePorId(Long id);
}