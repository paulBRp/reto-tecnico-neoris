package com.banco.gestionclientes.infraestructura.input.rest.dto.request;

import com.banco.gestionclientes.dominio.enums.Genero;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ActualizarClienteRequest {

	@Size(min = 3, max = 100, message = "El nombre debe tener entre 3 y 100 caracteres")
	private String nombre;

	private Genero genero;

	@Min(value = 18, message = "El cliente debe ser mayor de edad")
	@Max(value = 120, message = "La edad máxima es 120 años")
	private Integer edad;

	@Size(max = 150, message = "La dirección no puede exceder 150 caracteres")
	private String direccion;

	@Pattern(regexp = "^[0-9\\-\\+\\s()]{7,20}$", message = "El teléfono no tiene un formato válido")
	private String telefono;

	@Size(min = 8, max = 20, message = "La contraseña debe tener entre 8 y 20 caracteres")
	@Pattern(regexp = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$", message = "La contraseña debe contener al menos una mayúscula, una minúscula, un número y un carácter especial")
	private String contrasena;

	private Boolean estado;
}