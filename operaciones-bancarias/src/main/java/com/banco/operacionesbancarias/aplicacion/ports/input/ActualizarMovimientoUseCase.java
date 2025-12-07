package com.banco.operacionesbancarias.aplicacion.ports.input;

import com.banco.operacionesbancarias.dominio.modelo.Movimiento;

public interface ActualizarMovimientoUseCase {
	Movimiento actualizar(Long id, Movimiento movimiento);

}
