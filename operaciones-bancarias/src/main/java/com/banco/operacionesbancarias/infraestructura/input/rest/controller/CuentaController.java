package com.banco.operacionesbancarias.infraestructura.input.rest.controller;

import com.banco.operacionesbancarias.aplicacion.ports.input.ActualizarCuentaUseCase;
import com.banco.operacionesbancarias.aplicacion.ports.input.CrearCuentaUseCase;
import com.banco.operacionesbancarias.aplicacion.ports.input.EliminarCuentaUseCase;
import com.banco.operacionesbancarias.aplicacion.ports.input.ObtenerCuentaUseCase;
import com.banco.operacionesbancarias.dominio.modelo.Cuenta;
import com.banco.operacionesbancarias.infraestructura.input.rest.dto.request.ActualizarCuentaRequest;
import com.banco.operacionesbancarias.infraestructura.input.rest.dto.request.CrearCuentaRequest;
import com.banco.operacionesbancarias.infraestructura.input.rest.dto.response.CuentaResponse;
import com.banco.operacionesbancarias.infraestructura.input.rest.mapper.CuentaRestMapper;
import com.banco.operacionesbancarias.infraestructura.input.rest.response.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/cuentas")
@RequiredArgsConstructor
public class CuentaController {

	private final CrearCuentaUseCase crearCuentaUseCase;
	private final ObtenerCuentaUseCase obtenerCuentaUseCase;
	private final ActualizarCuentaUseCase actualizarCuentaUseCase;
	private final EliminarCuentaUseCase eliminarCuentaUseCase;

	@PostMapping
	public ResponseEntity<ApiResponse<CuentaResponse>> crear(@Valid @RequestBody CrearCuentaRequest request) {
		Cuenta cuenta = CuentaRestMapper.toDomain(request);

		Cuenta cuentaCreada = crearCuentaUseCase.crear(cuenta);

		CuentaResponse response = CuentaRestMapper.toResponse(cuentaCreada);

		URI location = URI.create("/api/cuentas/" + cuentaCreada.getId());

		ApiResponse<CuentaResponse> apiResponse = ApiResponse.ok(response, "Cuenta creada correctamente");

		return ResponseEntity.created(location).body(apiResponse);
	}

	@GetMapping
	public ResponseEntity<ApiResponse<List<CuentaResponse>>> listar() {
		List<Cuenta> cuentas = obtenerCuentaUseCase.listar();

		List<CuentaResponse> responses = cuentas.stream().map(CuentaRestMapper::toResponse)
				.collect(Collectors.toList());

		ApiResponse<List<CuentaResponse>> apiResponse = ApiResponse.ok(responses,
				"Listado de cuentas obtenido correctamente");

		return ResponseEntity.ok(apiResponse);
	}

	@GetMapping("/{id}")
	public ResponseEntity<ApiResponse<CuentaResponse>> buscarPorId(@PathVariable Long id) {
		Cuenta cuenta = obtenerCuentaUseCase.buscarPorId(id)
				.orElseThrow(() -> new RuntimeException("Cuenta no encontrada con id: " + id));

		CuentaResponse response = CuentaRestMapper.toResponse(cuenta);

		ApiResponse<CuentaResponse> apiResponse = ApiResponse.ok(response, "Cuenta obtenida correctamente");

		return ResponseEntity.ok(apiResponse);
	}

	@PutMapping("/{id}")
	public ResponseEntity<ApiResponse<CuentaResponse>> actualizar(@PathVariable Long id,
			@Valid @RequestBody ActualizarCuentaRequest request) {

		Cuenta cambios = CuentaRestMapper.toDomain(request);

		Cuenta cuentaActualizada = actualizarCuentaUseCase.actualizar(id, cambios);

		CuentaResponse response = CuentaRestMapper.toResponse(cuentaActualizada);

		ApiResponse<CuentaResponse> apiResponse = ApiResponse.ok(response, "Cuenta actualizada correctamente");

		return ResponseEntity.ok(apiResponse);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<ApiResponse<Void>> eliminar(@PathVariable Long id) {
		eliminarCuentaUseCase.eliminar(id);

		ApiResponse<Void> apiResponse = ApiResponse.ok("Cuenta eliminada correctamente");

		return ResponseEntity.ok(apiResponse);
	}
}