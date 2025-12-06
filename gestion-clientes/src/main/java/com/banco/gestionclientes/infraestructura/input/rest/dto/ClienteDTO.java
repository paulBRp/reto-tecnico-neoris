package com.banco.gestionclientes.infraestructura.input.rest.dto;

import com.banco.gestionclientes.dominio.enums.Genero;
import com.banco.gestionclientes.infraestructura.input.rest.validation.ValidationGroups;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClienteDTO {

	@NotBlank(groups = ValidationGroups.OnCreate.class)
	private String nombre;

	@NotNull(groups = ValidationGroups.OnCreate.class)
	private Genero genero;

	@NotNull(groups = ValidationGroups.OnCreate.class)
	private Integer edad;

	@NotBlank(groups = ValidationGroups.OnCreate.class)
	private String identificacion;

	private String direccion;
	private String telefono;

	@NotBlank(groups = ValidationGroups.OnCreate.class)
	private String contrasena;

	private Boolean estado;

	private String clienteId;
}
