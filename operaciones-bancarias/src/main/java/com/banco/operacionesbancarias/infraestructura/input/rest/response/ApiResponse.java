package com.banco.operacionesbancarias.infraestructura.input.rest.response;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@JsonInclude(JsonInclude.Include.NON_NULL)

public class ApiResponse<T> {

	private Boolean success;
	private T data;
	private String message;
	private LocalDateTime timestamp;

	/**
	 * Respuesta exitosa con datos
	 */
	public static <T> ApiResponse<T> ok(T data, String message) {
		return new ApiResponse<>(true, data, message, LocalDateTime.now());
	}

	/**
	 * Respuesta exitosa solo con mensaje (sin datos)
	 */
	public static <T> ApiResponse<T> ok(String message) {
		return new ApiResponse<>(true, null, message, LocalDateTime.now());
	}

	/**
	 * Respuesta de error con mensaje
	 */
	public static <T> ApiResponse<T> error(String message) {
		return new ApiResponse<>(false, null, message, LocalDateTime.now());
	}

	/**
	 * Respuesta de error con datos adicionales (por ejemplo, errores de validación)
	 */
	public static <T> ApiResponse<T> error(T errorDetails, String message) {
		return new ApiResponse<>(false, errorDetails, message, LocalDateTime.now());
	}
}
