package com.banco.operacionesbancarias.aplicacion.ports.input;

import java.util.List;
import java.util.Optional;

import com.banco.operacionesbancarias.dominio.modelo.Cuenta;

public interface ObtenerCuentaUseCase {
	List<Cuenta> listar();

	Optional<Cuenta> buscarPorId(Long id);

	Optional<Cuenta> buscarPorNumeroCuenta(String numeroCuenta);
}
