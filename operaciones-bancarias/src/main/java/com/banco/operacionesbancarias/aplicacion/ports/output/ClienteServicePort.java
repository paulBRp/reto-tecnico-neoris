package com.banco.operacionesbancarias.aplicacion.ports.output;

import com.banco.operacionesbancarias.dominio.modelo.Cliente;
import reactor.core.publisher.Mono;

public interface ClienteServicePort {

	Cliente obtenerClientePorClienteId(String clienteId);

	Cliente obtenerClientePorId(String id);
}