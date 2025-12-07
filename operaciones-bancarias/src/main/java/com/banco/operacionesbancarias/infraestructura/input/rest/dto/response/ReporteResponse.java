package com.banco.operacionesbancarias.infraestructura.input.rest.dto.response;

import com.banco.operacionesbancarias.dominio.enums.TipoCuentaEnum;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ReporteResponse {

	private String clienteNombre;
	private String numeroCuenta;
	private TipoCuentaEnum tipoCuenta;
	private BigDecimal saldoInicial;
	private Boolean estado;
	private List<MovimientoResponse> movimientos;
}