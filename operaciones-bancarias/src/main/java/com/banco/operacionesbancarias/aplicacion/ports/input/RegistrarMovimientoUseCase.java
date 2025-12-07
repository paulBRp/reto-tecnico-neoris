package com.banco.operacionesbancarias.aplicacion.ports.input;

import com.banco.operacionesbancarias.dominio.modelo.Movimiento;

public interface RegistrarMovimientoUseCase {
	Movimiento registrar(Movimiento movimiento, String numeroCuenta);

}
