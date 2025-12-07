package com.banco.operacionesbancarias.dominio.modelo;

import com.banco.operacionesbancarias.dominio.enums.TipoCuentaEnum;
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
public class Cuenta {

	private Long id;
	private String numeroCuenta;
	private TipoCuentaEnum tipoCuenta;
	private BigDecimal saldoInicial;
	private Boolean estado;
	private String clienteId;
	private LocalDateTime fechaCreacion;
	private String clienteNombre;
}
