package com.banco.gestionclientes.aplicacion.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.banco.gestionclientes.aplicacion.ports.input.ObtenerClienteUseCase;
import com.banco.gestionclientes.aplicacion.ports.output.ClienteRepositoryPort;
import com.banco.gestionclientes.dominio.excepciones.ClienteNoEncontradoException;
import com.banco.gestionclientes.dominio.modelo.Cliente;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ObtenerClienteUseCaseImpl implements ObtenerClienteUseCase {

	private final ClienteRepositoryPort repository;

	@Override
	public Optional<Cliente> obtenerPorId(Long id) {
		return repository.findById(id);
	}

	@Override
	public Optional<Cliente> obtenerPorClienteId(String clienteId) {
		return repository.findByClienteId(clienteId);
	}

	@Override
	public List<Cliente> listarTodos() {
		return repository.findAll();
	}

	@Override
	public Cliente buscarPorId(Long id) {
		return repository.findById(id).orElseThrow(() -> new ClienteNoEncontradoException(id));
	}
}