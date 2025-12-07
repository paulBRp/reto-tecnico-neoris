package com.banco.operacionesbancarias.infraestructura.input.rest.dto.response;

import com.banco.operacionesbancarias.dominio.enums.TipoCuentaEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CuentaResponse {
	private Long id;
	private String numeroCuenta;
	private TipoCuentaEnum tipoCuenta;
	private BigDecimal saldoInicial;
	private Boolean estado;
	private String clienteId;
	private String clienteNombre;
	private LocalDateTime fechaCreacion;
}