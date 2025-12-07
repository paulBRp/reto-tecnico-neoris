package com.banco.operacionesbancarias.dominio.modelo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

import com.banco.operacionesbancarias.dominio.enums.TipoCuentaEnum;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Reporte {
	private String clienteNombre;
	private String numeroCuenta;
	private TipoCuentaEnum tipoCuenta;
	private BigDecimal saldoInicial;
	private Boolean estado;
	private List<Movimiento> movimientos;
}