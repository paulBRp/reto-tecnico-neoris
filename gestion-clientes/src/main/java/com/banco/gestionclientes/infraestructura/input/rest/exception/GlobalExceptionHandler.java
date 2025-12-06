package com.banco.gestionclientes.infraestructura.input.rest.exception;

import com.banco.gestionclientes.dominio.excepciones.ActualizacionInvalidaException;
import com.banco.gestionclientes.dominio.excepciones.CambioContrasenaInvalidoException;
import com.banco.gestionclientes.dominio.excepciones.ClienteNoEncontradoException;
import com.banco.gestionclientes.dominio.excepciones.ClienteYaExisteException;
import com.banco.gestionclientes.dominio.excepciones.ErrorPublicacionEventoException;
import com.banco.gestionclientes.infraestructura.input.rest.response.ApiResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

	/**
	 * Maneja excepciones cuando un cliente no es encontrado HTTP 404 - Not Found
	 */
	@ExceptionHandler(ClienteNoEncontradoException.class)
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public ApiResponse<Void> handleClienteNoEncontrado(ClienteNoEncontradoException ex, WebRequest request) {
		log.warn("Cliente no encontrado: {}", ex.getMessage());
		return ApiResponse.ok(null, ex.getMessage());
	}

	/**
	 * Maneja excepciones cuando un cliente ya existe HTTP 409 - Conflict
	 */
	@ExceptionHandler(ClienteYaExisteException.class)
	@ResponseStatus(HttpStatus.CONFLICT)
	public ApiResponse<Void> handleClienteYaExiste(ClienteYaExisteException ex, WebRequest request) {
		log.warn("Conflicto - Cliente ya existe: {}", ex.getMessage());
		return ApiResponse.ok(null, ex.getMessage());
	}

	/**
	 * Maneja excepciones de cambio de contraseña inválido HTTP 400 - Bad Request
	 */
	@ExceptionHandler(CambioContrasenaInvalidoException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public ApiResponse<Void> handleCambioContrasenaInvalido(CambioContrasenaInvalidoException ex, WebRequest request) {
		log.warn("Cambio de contraseña inválido: {}", ex.getMessage());
		return ApiResponse.ok(null, ex.getMessage());
	}

	/**
	 * Maneja excepciones de actualización inválida HTTP 400 - Bad Request
	 */
	@ExceptionHandler(ActualizacionInvalidaException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public ApiResponse<Void> handleActualizacionInvalida(ActualizacionInvalidaException ex, WebRequest request) {
		log.error("Error en actualización: {}", ex.getMessage(), ex);
		return ApiResponse.ok(null, ex.getMessage());
	}

	/**
	 * Maneja excepciones de publicación de eventos (Kafka) HTTP 500 - Internal
	 * Server Error
	 */
	@ExceptionHandler(ErrorPublicacionEventoException.class)
	@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
	public ApiResponse<Void> handleErrorPublicacionEvento(ErrorPublicacionEventoException ex, WebRequest request) {
		log.error("Error publicando evento: {}", ex.getMessage(), ex);
		return ApiResponse.ok(null,
				"Error al procesar el evento. La operación se completó pero la notificación falló.");
	}

	/**
	 * Maneja errores de validación de Bean Validation (@Valid, @Validated) HTTP 400
	 * - Bad Request
	 */
	@ExceptionHandler(MethodArgumentNotValidException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public ApiResponse<Map<String, String>> handleValidationErrors(MethodArgumentNotValidException ex) {
		Map<String, String> errors = new HashMap<>();

		ex.getBindingResult().getAllErrors().forEach(error -> {
			String fieldName = ((FieldError) error).getField();
			String errorMessage = error.getDefaultMessage();
			errors.put(fieldName, errorMessage);
		});

		log.warn("Errores de validación: {}", errors);
		return ApiResponse.ok(errors, "Errores de validación en los campos proporcionados");
	}

	/**
	 * Maneja IllegalArgumentException HTTP 400 - Bad Request
	 */
	@ExceptionHandler(IllegalArgumentException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public ApiResponse<Void> handleIllegalArgument(IllegalArgumentException ex, WebRequest request) {
		log.warn("Argumento inválido: {}", ex.getMessage());
		return ApiResponse.ok(null, ex.getMessage());
	}

	/**
	 * Maneja cualquier RuntimeException no capturada específicamente HTTP 500 -
	 * Internal Server Error
	 */
	@ExceptionHandler(RuntimeException.class)
	@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
	public ApiResponse<Void> handleRuntimeException(RuntimeException ex, WebRequest request) {
		log.error("Error inesperado en tiempo de ejecución: {}", ex.getMessage(), ex);
		return ApiResponse.ok(null, "Ha ocurrido un error inesperado. Por favor, contacte al administrador.");
	}

	/**
	 * Maneja todas las excepciones no capturadas por handlers específicos HTTP 500
	 * - Internal Server Error
	 */
	@ExceptionHandler(Exception.class)
	@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
	public ApiResponse<Void> handleGenericException(Exception ex, WebRequest request) {
		log.error("Error no controlado: {}", ex.getMessage(), ex);
		return ApiResponse.ok(null, "Error interno del servidor. Por favor, intente nuevamente más tarde.");
	}
}