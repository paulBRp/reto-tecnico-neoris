package com.banco.operacionesbancarias.infraestructura.input.rest.controller;

import com.banco.operacionesbancarias.aplicacion.ports.input.ActualizarMovimientoUseCase;
import com.banco.operacionesbancarias.aplicacion.ports.input.EliminarMovimientoUseCase;
import com.banco.operacionesbancarias.aplicacion.ports.input.ObtenerMovimientoUseCase;
import com.banco.operacionesbancarias.aplicacion.ports.input.RegistrarMovimientoUseCase;
import com.banco.operacionesbancarias.dominio.modelo.Movimiento;
import com.banco.operacionesbancarias.infraestructura.input.rest.dto.request.ActualizarMovimientoRequest;
import com.banco.operacionesbancarias.infraestructura.input.rest.dto.request.RegistrarMovimientoRequest;
import com.banco.operacionesbancarias.infraestructura.input.rest.dto.response.MovimientoResponse;
import com.banco.operacionesbancarias.infraestructura.input.rest.mapper.MovimientoRestMapper;
import com.banco.operacionesbancarias.infraestructura.input.rest.response.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Controlador REST para gestión de movimientos bancarios
 */
@RestController
@RequestMapping("/movimientos")
@RequiredArgsConstructor
public class MovimientoController {

	private final RegistrarMovimientoUseCase registrarMovimientoUseCase;
	private final ActualizarMovimientoUseCase actualizarMovimientoUseCase;
	private final ObtenerMovimientoUseCase obtenerMovimientoUseCase;
	private final EliminarMovimientoUseCase eliminarMovimientoUseCase;

	@PostMapping
	public ResponseEntity<ApiResponse<MovimientoResponse>> registrar(
			@Valid @RequestBody RegistrarMovimientoRequest request) {

		// Convertir request a dominio
		Movimiento movimiento = MovimientoRestMapper.toDomain(request);

		// Ejecutar caso de uso
		Movimiento movimientoRegistrado = registrarMovimientoUseCase.registrar(movimiento, request.getNumeroCuenta());

		// Convertir a response
		MovimientoResponse response = MovimientoRestMapper.toResponse(movimientoRegistrado);

		return ResponseEntity.status(HttpStatus.CREATED)
				.body(ApiResponse.ok(response, "Movimiento registrado exitosamente"));
	}

	@GetMapping("/cuenta/{cuentaId}")
	public ResponseEntity<ApiResponse<List<MovimientoResponse>>> listarPorCuenta(@PathVariable Long cuentaId) {

		// Ejecutar caso de uso
		List<Movimiento> movimientos = obtenerMovimientoUseCase.listarPorCuenta(cuentaId);

		// Convertir a response
		List<MovimientoResponse> response = movimientos.stream().map(MovimientoRestMapper::toResponse)
				.collect(Collectors.toList());

		return ResponseEntity.ok(ApiResponse.ok(response, "Movimientos obtenidos exitosamente"));
	}

	@PutMapping("/{id}")
	public ResponseEntity<ApiResponse<MovimientoResponse>> actualizar(@PathVariable Long id,
			@Valid @RequestBody ActualizarMovimientoRequest request) {

		// Convertir request a dominio
		Movimiento cambios = MovimientoRestMapper.toDomain(request);

		// Ejecutar caso de uso
		Movimiento movimientoActualizado = actualizarMovimientoUseCase.actualizar(id, cambios);

		// Convertir a response
		MovimientoResponse response = MovimientoRestMapper.toResponse(movimientoActualizado);

		return ResponseEntity.ok(ApiResponse.ok(response, "Movimiento actualizado exitosamente"));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<ApiResponse<Void>> eliminar(@PathVariable Long id) {

		// Ejecutar caso de uso
		eliminarMovimientoUseCase.eliminar(id);

		return ResponseEntity.ok(ApiResponse.ok("Movimiento eliminado exitosamente"));
	}
}