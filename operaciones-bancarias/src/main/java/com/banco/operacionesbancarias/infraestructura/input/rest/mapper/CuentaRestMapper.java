package com.banco.operacionesbancarias.infraestructura.input.rest.mapper;

import com.banco.operacionesbancarias.dominio.modelo.Cuenta;
import com.banco.operacionesbancarias.infraestructura.input.rest.dto.request.ActualizarCuentaRequest;
import com.banco.operacionesbancarias.infraestructura.input.rest.dto.request.CrearCuentaRequest;
import com.banco.operacionesbancarias.infraestructura.input.rest.dto.response.CuentaResponse;

public class CuentaRestMapper {

	private CuentaRestMapper() {
	}

	public static Cuenta toDomain(CrearCuentaRequest request) {
		if (request == null) {
			return null;
		}

		return Cuenta.builder().numeroCuenta(request.getNumeroCuenta()).tipoCuenta(request.getTipoCuenta())
				.saldoInicial(request.getSaldoInicial()).clienteId(request.getClienteId()).estado(true) // Por defecto
																										// activo
				.build();
	}

	public static Cuenta toDomain(ActualizarCuentaRequest request) {
		if (request == null) {
			return null;
		}

		return Cuenta.builder().saldoInicial(request.getSaldoInicial()).estado(request.getEstado()).build();
	}

	public static CuentaResponse toResponse(Cuenta cuenta) {
		if (cuenta == null) {
			return null;
		}

		return CuentaResponse.builder().id(cuenta.getId()).numeroCuenta(cuenta.getNumeroCuenta())
				.tipoCuenta(cuenta.getTipoCuenta()).saldoInicial(cuenta.getSaldoInicial()).estado(cuenta.getEstado())
				.clienteId(cuenta.getClienteId()).clienteNombre(cuenta.getClienteNombre())
				.fechaCreacion(cuenta.getFechaCreacion()).build();
	}
}