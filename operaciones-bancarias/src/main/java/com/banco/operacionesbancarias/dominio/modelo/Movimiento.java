package com.banco.operacionesbancarias.dominio.modelo;

import com.banco.operacionesbancarias.dominio.enums.TipoMovimientoEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Movimiento {

	private Long id;
	private LocalDateTime fecha;
	private TipoMovimientoEnum tipoMovimiento;
	private BigDecimal valor;
	private BigDecimal saldo;
	private Cuenta cuenta;
}
