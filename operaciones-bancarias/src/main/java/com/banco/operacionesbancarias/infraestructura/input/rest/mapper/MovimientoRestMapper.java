package com.banco.operacionesbancarias.infraestructura.input.rest.mapper;

import com.banco.operacionesbancarias.dominio.modelo.Movimiento;
import com.banco.operacionesbancarias.infraestructura.input.rest.dto.request.ActualizarMovimientoRequest;
import com.banco.operacionesbancarias.infraestructura.input.rest.dto.request.RegistrarMovimientoRequest;
import com.banco.operacionesbancarias.infraestructura.input.rest.dto.response.MovimientoResponse;

public class MovimientoRestMapper {

	public static Movimiento toDomain(RegistrarMovimientoRequest request) {
		if (request == null) {
			return null;
		}

		return Movimiento.builder().tipoMovimiento(request.getTipoMovimiento()).valor(request.getValor()).build();
	}

	public static Movimiento toDomain(ActualizarMovimientoRequest request) {
		if (request == null) {
			return null;
		}

		return Movimiento.builder().tipoMovimiento(request.getTipoMovimiento()).valor(request.getValor())
				.fecha(request.getFecha()).build();
	}

	public static MovimientoResponse toResponse(Movimiento movimiento) {
		if (movimiento == null) {
			return null;
		}

		MovimientoResponse.MovimientoResponseBuilder builder = MovimientoResponse.builder().id(movimiento.getId())
				.fecha(movimiento.getFecha()).tipoMovimiento(movimiento.getTipoMovimiento())
				.valor(movimiento.getValor()).saldo(movimiento.getSaldo());

		// Agregar información de la cuenta si está disponible
		if (movimiento.getCuenta() != null) {
			builder.numeroCuenta(movimiento.getCuenta().getNumeroCuenta())
					.clienteNombre(movimiento.getCuenta().getClienteNombre())
					.clienteId(movimiento.getCuenta().getClienteId());
		}

		return builder.build();
	}
}