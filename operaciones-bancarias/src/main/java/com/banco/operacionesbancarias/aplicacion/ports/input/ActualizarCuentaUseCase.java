package com.banco.operacionesbancarias.aplicacion.ports.input;

import com.banco.operacionesbancarias.dominio.modelo.Cuenta;

public interface ActualizarCuentaUseCase {
    Cuenta actualizar(Long id, Cuenta cuentaActualizada);
}
