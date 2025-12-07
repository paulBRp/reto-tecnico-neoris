package com.banco.operacionesbancarias.infraestructura.input.rest.exception;

import com.banco.operacionesbancarias.dominio.excepciones.*;
import com.banco.operacionesbancarias.infraestructura.input.rest.response.ApiResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

	@ExceptionHandler(CuentaNoEncontradaException.class)
	public ResponseEntity<ApiResponse<Void>> handleCuentaNoEncontrada(CuentaNoEncontradaException ex) {
		log.warn("Cuenta no encontrada: {}", ex.getMessage());
		ApiResponse<Void> response = ApiResponse.error(ex.getMessage());
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
	}

	@ExceptionHandler(CuentaDuplicadaException.class)
	public ResponseEntity<ApiResponse<Void>> handleCuentaDuplicada(CuentaDuplicadaException ex) {
		log.warn("Cuenta duplicada: {}", ex.getMessage());
		ApiResponse<Void> response = ApiResponse.error(ex.getMessage());
		return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
	}

	@ExceptionHandler(ClienteNoEncontradoException.class)
	public ResponseEntity<ApiResponse<Void>> handleClienteNoEncontrado(ClienteNoEncontradoException ex) {
		log.warn("Cliente no encontrado: {}", ex.getMessage());
		ApiResponse<Void> response = ApiResponse.error(ex.getMessage());
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
	}

	@ExceptionHandler(SaldoInsuficienteException.class)
	public ResponseEntity<ApiResponse<Void>> handleSaldoInsuficiente(SaldoInsuficienteException ex) {
		log.warn("Saldo insuficiente: {}", ex.getMessage());
		ApiResponse<Void> response = ApiResponse.error(ex.getMessage());
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
	}

	@ExceptionHandler(CuentaInactivaException.class)
	public ResponseEntity<ApiResponse<Void>> handleCuentaInactiva(CuentaInactivaException ex) {
		log.warn("Cuenta inactiva: {}", ex.getMessage());
		ApiResponse<Void> response = ApiResponse.error(ex.getMessage());
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
	}

	@ExceptionHandler(CampoInmutableException.class)
	public ResponseEntity<ApiResponse<Void>> handleCampoInmutable(CampoInmutableException ex) {
		log.warn("Campo inmutable: {}", ex.getMessage());
		ApiResponse<Void> response = ApiResponse.error(ex.getMessage());
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
	}

	@ExceptionHandler(MovimientoNoEncontradoException.class)
	public ResponseEntity<ApiResponse<Void>> handleMovimientoNoEncontrado(MovimientoNoEncontradoException ex) {
		log.warn("Movimiento no encontrado: {}", ex.getMessage());
		ApiResponse<Void> response = ApiResponse.error(ex.getMessage());
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
	}

	@ExceptionHandler(MovimientoInvalidoException.class)
	public ResponseEntity<ApiResponse<Void>> handleMovimientoInvalido(MovimientoInvalidoException ex) {
		log.warn("Movimiento inválido: {}", ex.getMessage());
		ApiResponse<Void> response = ApiResponse.error(ex.getMessage());
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
	}

	@ExceptionHandler(ReporteException.class)
	@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
	public ApiResponse<Void> handleReporteException(ReporteException ex, WebRequest request) {
		log.error("Error generando reporte: {}", ex.getMessage(), ex);
		return ApiResponse.error(ex.getMessage());
	}

	@ExceptionHandler(FechaInvalidaException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public ApiResponse<Void> handleFechaInvalida(FechaInvalidaException ex, WebRequest request) {
		log.warn("Fecha inválida: {}", ex.getMessage());
		return ApiResponse.error(ex.getMessage());
	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ApiResponse<Map<String, String>>> handleValidationExceptions(
			MethodArgumentNotValidException ex) {

		Map<String, String> errors = new HashMap<>();

		ex.getBindingResult().getAllErrors().forEach(error -> {
			String fieldName = ((FieldError) error).getField();
			String errorMessage = error.getDefaultMessage();
			errors.put(fieldName, errorMessage);
		});

		log.warn("Errores de validación: {}", errors);

		ApiResponse<Map<String, String>> response = ApiResponse.error(errors,
				"Error de validación en los datos enviados");

		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
	}

	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<ApiResponse<Void>> handleIllegalArgument(IllegalArgumentException ex) {
		log.warn("Argumento ilegal: {}", ex.getMessage());
		ApiResponse<Void> response = ApiResponse.error(ex.getMessage());
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<ApiResponse<Void>> handleGenericException(Exception ex) {
		log.error("Error inesperado: {}", ex.getMessage(), ex);
		ApiResponse<Void> response = ApiResponse.error("Error interno del servidor");
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
	}
}