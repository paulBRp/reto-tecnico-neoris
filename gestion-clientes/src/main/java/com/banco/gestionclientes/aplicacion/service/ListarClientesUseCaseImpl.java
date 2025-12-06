package com.banco.gestionclientes.aplicacion.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.banco.gestionclientes.aplicacion.ports.input.ListarClientesUseCase;
import com.banco.gestionclientes.aplicacion.ports.output.ClienteRepositoryPort;
import com.banco.gestionclientes.dominio.modelo.Cliente;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ListarClientesUseCaseImpl implements ListarClientesUseCase {

	private final ClienteRepositoryPort repository;

	@Override
	public List<Cliente> listar() {
		return repository.findAll();
	}
}