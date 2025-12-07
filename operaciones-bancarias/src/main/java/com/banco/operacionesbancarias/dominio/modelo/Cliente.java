package com.banco.operacionesbancarias.dominio.modelo;

import java.time.LocalDateTime;

import com.banco.operacionesbancarias.dominio.enums.Genero;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class Cliente {
	// Campos heredados de Persona
	private Long id;
	private String nombre;
	private Genero genero;
	private Integer edad;
	private String identificacion;
	private String direccion;
	private String telefono;

	// Campos propios de Cliente
	private String clienteId;
	private String contrasena;
	private String contrasenaAnterior;
	private Boolean estado;
	private LocalDateTime fechaCreacion;
}