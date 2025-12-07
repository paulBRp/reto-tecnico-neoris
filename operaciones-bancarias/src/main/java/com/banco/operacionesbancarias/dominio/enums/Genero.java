package com.banco.operacionesbancarias.dominio.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum Genero {
	M("Masculino"), F("Femenino"), O("Otro");

	private final String etiqueta;

	Genero(String etiqueta) {
		this.etiqueta = etiqueta;
	}

	@JsonValue
	public String getEtiqueta() {
		return etiqueta;
	}

	@JsonCreator
	public static Genero desdeTexto(String valor) {
		if (valor == null) {
			return null;
		}
		String normalizado = valor.trim().toLowerCase();
		for (Genero g : values()) {
			if (g.etiqueta.toLowerCase().equals(normalizado) || g.name().toLowerCase().equals(normalizado)) {
				return g;
			}
		}
		throw new IllegalArgumentException("Valor de género inválido: " + valor);
	}
}