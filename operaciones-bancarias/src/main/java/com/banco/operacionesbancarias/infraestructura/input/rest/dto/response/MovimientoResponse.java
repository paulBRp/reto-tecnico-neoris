package com.banco.operacionesbancarias.infraestructura.input.rest.dto.response;

import com.banco.operacionesbancarias.dominio.enums.TipoMovimientoEnum;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class MovimientoResponse {

	private Long id;
	private LocalDateTime fecha;
	private TipoMovimientoEnum tipoMovimiento;
	private BigDecimal valor;
	private BigDecimal saldo;

	// Información de la cuenta
	private String numeroCuenta;
	private String clienteNombre;
	private String clienteId;
}