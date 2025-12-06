package com.banco.gestionclientes.dominio.modelo;

import com.banco.gestionclientes.dominio.enums.Genero;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Persona {

	private Long id;
	private String nombre;
	private Genero genero;
	private Integer edad;
	private String identificacion;
	private String direccion;
	private String telefono;
}
