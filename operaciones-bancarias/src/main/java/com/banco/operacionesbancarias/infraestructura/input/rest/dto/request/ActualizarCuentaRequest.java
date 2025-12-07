package com.banco.operacionesbancarias.infraestructura.input.rest.dto.request;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ActualizarCuentaRequest {

	@PositiveOrZero(message = "El saldo inicial debe ser mayor o igual a cero")
	@Digits(integer = 12, fraction = 2, message = "El saldo inicial no es válido")
	private BigDecimal saldoInicial;

	private Boolean estado;
}