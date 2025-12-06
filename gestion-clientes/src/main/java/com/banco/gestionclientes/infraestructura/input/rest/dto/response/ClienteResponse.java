package com.banco.gestionclientes.infraestructura.input.rest.dto.response;

import java.time.LocalDateTime;

import com.banco.gestionclientes.dominio.enums.Genero;
import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ClienteResponse {

	private Long id;
	private String clienteId;
	private String nombre;
	private Genero genero;
	private Integer edad;
	private String identificacion;
	private String direccion;
	private String telefono;
	private Boolean estado;
	private LocalDateTime fechaCreacion;
}
