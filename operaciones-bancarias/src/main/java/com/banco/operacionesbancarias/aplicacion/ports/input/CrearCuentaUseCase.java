package com.banco.operacionesbancarias.aplicacion.ports.input;

import com.banco.operacionesbancarias.dominio.modelo.Cuenta;

public interface CrearCuentaUseCase {
    Cuenta crear(Cuenta cuenta);
}

