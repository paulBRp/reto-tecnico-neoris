package com.banco.operacionesbancarias.infraestructura.input.rest.dto.request;

import com.banco.operacionesbancarias.dominio.enums.TipoCuentaEnum;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CrearCuentaRequest {

	@NotBlank(message = "El número de cuenta es obligatorio")
	@Size(max = 20, message = "El número de cuenta no puede tener más de 20 caracteres")
	private String numeroCuenta;

	@NotNull(message = "El tipo de cuenta es obligatorio")
	private TipoCuentaEnum tipoCuenta;

	@NotNull(message = "El saldo inicial es obligatorio")
	@PositiveOrZero(message = "El saldo inicial debe ser mayor o igual a cero")
	@Digits(integer = 12, fraction = 2, message = "El saldo inicial no es válido")
	private BigDecimal saldoInicial;

	@NotNull(message = "El ID del cliente es obligatorio")
	private String clienteId;
}