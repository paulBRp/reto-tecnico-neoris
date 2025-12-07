package com.banco.operacionesbancarias.infraestructura.output.persistence.mapper;

import com.banco.operacionesbancarias.dominio.modelo.Cuenta;
import com.banco.operacionesbancarias.infraestructura.output.persistence.entity.CuentaEntity;
import org.springframework.stereotype.Component;

@Component
public class CuentaPersistenceMapper {

	/**
	 * Convierte de modelo de dominio a entidad JPA
	 */
	public CuentaEntity toEntity(Cuenta cuenta) {
		if (cuenta == null) {
			return null;
		}

		return CuentaEntity.builder().id(cuenta.getId()).numeroCuenta(cuenta.getNumeroCuenta())
				.tipoCuenta(cuenta.getTipoCuenta()).saldoInicial(cuenta.getSaldoInicial()).estado(cuenta.getEstado())
				.clienteId(cuenta.getClienteId()).fechaCreacion(cuenta.getFechaCreacion()).build();
	}

	/**
	 * Convierte de entidad JPA a modelo de dominio
	 */
	public Cuenta toDomain(CuentaEntity entity) {
		if (entity == null) {
			return null;
		}

		return Cuenta.builder().id(entity.getId()).numeroCuenta(entity.getNumeroCuenta())
				.tipoCuenta(entity.getTipoCuenta()).saldoInicial(entity.getSaldoInicial()).estado(entity.getEstado())
				.clienteId(entity.getClienteId()).fechaCreacion(entity.getFechaCreacion())
				.clienteNombre(entity.getClienteNombre()).build();
	}
}