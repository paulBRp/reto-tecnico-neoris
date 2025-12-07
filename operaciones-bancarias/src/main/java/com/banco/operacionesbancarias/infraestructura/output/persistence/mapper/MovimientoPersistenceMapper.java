package com.banco.operacionesbancarias.infraestructura.output.persistence.mapper;

import com.banco.operacionesbancarias.dominio.modelo.Movimiento;
import com.banco.operacionesbancarias.infraestructura.output.persistence.entity.MovimientoEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class MovimientoPersistenceMapper {

	private final CuentaPersistenceMapper cuentaMapper;

	public MovimientoEntity toEntity(Movimiento movimiento) {
		if (movimiento == null) {
			return null;
		}

		return MovimientoEntity.builder().id(movimiento.getId()).fecha(movimiento.getFecha())
				.tipoMovimiento(movimiento.getTipoMovimiento()).valor(movimiento.getValor())
				.saldo(movimiento.getSaldo())
				.cuenta(movimiento.getCuenta() != null ? cuentaMapper.toEntity(movimiento.getCuenta()) : null).build();
	}

	public Movimiento toDomain(MovimientoEntity entity) {
		if (entity == null) {
			return null;
		}

		return Movimiento.builder().id(entity.getId()).fecha(entity.getFecha())
				.tipoMovimiento(entity.getTipoMovimiento()).valor(entity.getValor()).saldo(entity.getSaldo())
				.cuenta(entity.getCuenta() != null ? cuentaMapper.toDomain(entity.getCuenta()) : null).build();
	}
}