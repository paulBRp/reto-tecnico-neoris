package com.banco.gestionclientes.infraestructura.input.rest.dto.request;

import com.banco.gestionclientes.dominio.enums.Genero;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CrearClienteRequest {

	@NotBlank(message = "El nombre es obligatorio")
	@Size(min = 3, max = 100, message = "El nombre debe tener entre 3 y 100 caracteres")
	private String nombre;

	@NotNull(message = "El género es obligatorio")
	private Genero genero;

	@NotNull(message = "La edad es obligatoria")
	@Min(value = 18, message = "El cliente debe ser mayor de edad")
	@Max(value = 120, message = "La edad máxima es 120 años")
	private Integer edad;

	@NotBlank(message = "La identificación es obligatoria")
	@Size(max = 20, message = "La identificación no puede exceder 20 caracteres")
	private String identificacion;

	@Size(max = 150, message = "La dirección no puede exceder 150 caracteres")
	private String direccion;

	@Pattern(regexp = "^[0-9\\-\\+\\s()]{7,20}$", message = "El teléfono no tiene un formato válido")
	private String telefono;

	@NotBlank(message = "La contraseña es obligatoria")
	@Size(min = 8, message = "La contraseña debe tener al menos 8 caracteres")
	@Pattern(regexp = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$", message = "La contraseña debe contener al menos una mayúscula, una minúscula, un número y un carácter especial")
	private String contrasena;
}
