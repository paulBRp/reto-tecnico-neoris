package com.banco.operacionesbancarias.infraestructura.input.rest.dto.request;

import com.banco.operacionesbancarias.dominio.enums.TipoMovimientoEnum;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegistrarMovimientoRequest {

	@NotBlank(message = "El número de cuenta es obligatorio")
	private String numeroCuenta;

	@NotNull(message = "El tipo de movimiento es obligatorio")
	private TipoMovimientoEnum tipoMovimiento;

	@NotNull(message = "El valor es obligatorio")
	@DecimalMin(value = "0.01", message = "El valor debe ser mayor a cero")
	private BigDecimal valor;
}