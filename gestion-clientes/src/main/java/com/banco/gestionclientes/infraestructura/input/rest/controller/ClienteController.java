package com.banco.gestionclientes.infraestructura.input.rest.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.banco.gestionclientes.aplicacion.ports.input.*;
import com.banco.gestionclientes.dominio.modelo.Cliente;
import com.banco.gestionclientes.infraestructura.input.rest.dto.request.ActualizarClienteRequest;
import com.banco.gestionclientes.infraestructura.input.rest.dto.request.CrearClienteRequest;
import com.banco.gestionclientes.infraestructura.input.rest.dto.response.ClienteResponse;
import com.banco.gestionclientes.infraestructura.input.rest.mapper.ClienteRestMapper;
import com.banco.gestionclientes.infraestructura.input.rest.response.ApiResponse;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/clientes")
@RequiredArgsConstructor
public class ClienteController {

	private final CrearClienteUseCase crearClienteUseCase;
	private final ActualizarClienteUseCase actualizarClienteUseCase;
	private final ListarClientesUseCase listarClientesUseCase;
	private final ObtenerClienteUseCase obtenerClienteUseCase;
	private final EliminarClienteUseCase eliminarClienteUseCase;

	@PostMapping
	public ResponseEntity<ApiResponse<ClienteResponse>> crear(@Valid @RequestBody CrearClienteRequest request) {

		Cliente clienteDominio = ClienteRestMapper.toDomain(request);
		Cliente clienteCreado = crearClienteUseCase.crear(clienteDominio);
		ClienteResponse response = ClienteRestMapper.toResponse(clienteCreado);

		return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok(response, "Cliente creado exitosamente"));
	}

	/**
	 * PUT /clientes/{id} Actualiza un cliente existente (actualización parcial)
	 */
	@PutMapping("/{id}")
	public ResponseEntity<ApiResponse<ClienteResponse>> actualizar(@PathVariable Long id,
			@Valid @RequestBody ActualizarClienteRequest request) {

		Cliente cambios = ClienteRestMapper.toDomain(request);
		Cliente clienteActualizado = actualizarClienteUseCase.actualizar(id, cambios);
		ClienteResponse response = ClienteRestMapper.toResponse(clienteActualizado);

		return ResponseEntity.ok(ApiResponse.ok(response, "Cliente actualizado exitosamente"));
	}

	/**
	 * GET /clientes Lista todos los clientes del sistema
	 */
	@GetMapping
	public ResponseEntity<ApiResponse<List<ClienteResponse>>> listar() {

		List<Cliente> clientes = listarClientesUseCase.listar();

		List<ClienteResponse> response = clientes.stream().map(ClienteRestMapper::toResponse)
				.collect(Collectors.toList());

		return ResponseEntity.ok(ApiResponse.ok(response, "Listado de clientes obtenido exitosamente"));
	}

	/**
	 * GET /clientes/{id} Obtiene un cliente por su ID numérico
	 */
	@GetMapping("/{id}")
	public ResponseEntity<ApiResponse<ClienteResponse>> obtenerPorId(@PathVariable Long id) {

		Cliente cliente = obtenerClienteUseCase.buscarPorId(id);
		ClienteResponse response = ClienteRestMapper.toResponse(cliente);

		return ResponseEntity.ok(ApiResponse.ok(response, "Cliente obtenido exitosamente"));
	}

	/**
	 * GET /clientes/codigo/{clienteId} Obtiene un cliente por su código único
	 */
	@GetMapping("/codigo/{clienteId}")
	public ResponseEntity<ApiResponse<ClienteResponse>> obtenerPorClienteId(@PathVariable String clienteId) {

		Cliente cliente = obtenerClienteUseCase.obtenerPorClienteId(clienteId)
				.orElseThrow(() -> new RuntimeException("Cliente no encontrado con clienteId: " + clienteId));

		ClienteResponse response = ClienteRestMapper.toResponse(cliente);

		return ResponseEntity.ok(ApiResponse.ok(response, "Cliente obtenido exitosamente"));
	}

	/**
	 * DELETE /clientes/{id} Elimina un cliente del sistema
	 */
	@DeleteMapping("/{id}")
	public ResponseEntity<ApiResponse<Void>> eliminar(@PathVariable Long id) {

		eliminarClienteUseCase.eliminar(id);

		return ResponseEntity.ok(ApiResponse.ok("Cliente eliminado exitosamente"));
	}
}