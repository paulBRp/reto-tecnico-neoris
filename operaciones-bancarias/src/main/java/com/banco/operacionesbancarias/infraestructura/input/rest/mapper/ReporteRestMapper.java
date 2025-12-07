package com.banco.operacionesbancarias.infraestructura.input.rest.mapper;

import com.banco.operacionesbancarias.dominio.modelo.Reporte;
import com.banco.operacionesbancarias.infraestructura.input.rest.dto.response.ReporteResponse;

import java.util.stream.Collectors;

public class ReporteRestMapper {

	public static ReporteResponse toResponse(Reporte reporte) {
		if (reporte == null) {
			return null;
		}

		return ReporteResponse.builder().clienteNombre(reporte.getClienteNombre())
				.numeroCuenta(reporte.getNumeroCuenta()).tipoCuenta(reporte.getTipoCuenta())
				.saldoInicial(reporte.getSaldoInicial()).estado(reporte.getEstado())
				.movimientos(reporte.getMovimientos() != null ? reporte.getMovimientos().stream()
						.map(MovimientoRestMapper::toResponse).collect(Collectors.toList()) : null)
				.build();
	}
}