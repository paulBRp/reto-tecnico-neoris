package com.banco.operacionesbancarias.aplicacion.ports.input;

import java.time.LocalDate;
import java.util.List;

import com.banco.operacionesbancarias.dominio.modelo.Reporte;

public interface GenerarReporteUseCase {
	List<Reporte> generar(String clienteId, LocalDate fechaInicio, LocalDate fechaFin);

}
