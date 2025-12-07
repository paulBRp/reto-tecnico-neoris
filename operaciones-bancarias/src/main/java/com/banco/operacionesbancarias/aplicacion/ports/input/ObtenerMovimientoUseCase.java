package com.banco.operacionesbancarias.aplicacion.ports.input;

import java.util.List;

import com.banco.operacionesbancarias.dominio.modelo.Movimiento;

public interface ObtenerMovimientoUseCase {
	List<Movimiento> listarPorCuenta(Long cuentaId);

}
