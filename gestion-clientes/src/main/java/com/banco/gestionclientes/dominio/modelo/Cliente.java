package com.banco.gestionclientes.dominio.modelo;

import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Cliente extends Persona {

	private String clienteId;
	private String contrasena;
	private String contrasenaAnterior;
	private Boolean estado;
	private LocalDateTime fechaCreacion;
}
