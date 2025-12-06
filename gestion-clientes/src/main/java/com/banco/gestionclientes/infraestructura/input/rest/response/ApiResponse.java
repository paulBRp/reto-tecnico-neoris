package com.banco.gestionclientes.infraestructura.input.rest.response;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class ApiResponse<T> {

	private T data;
	private String message;

	public static <T> ApiResponse<T> ok(T data, String message) {
		return new ApiResponse<>(data, message);
	}
}
