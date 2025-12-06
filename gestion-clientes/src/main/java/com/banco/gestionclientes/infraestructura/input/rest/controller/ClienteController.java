package com.banco.gestionclientes.infraestructura.input.rest.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.banco.gestionclientes.aplicacion.ports.input.*;
import com.banco.gestionclientes.dominio.modelo.Cliente;
import com.banco.gestionclientes.infraestructura.input.rest.dto.ClienteDTO;
import com.banco.gestionclientes.infraestructura.input.rest.mapper.ClienteRestMapper;
import com.banco.gestionclientes.infraestructura.input.rest.response.ApiResponse;
import com.banco.gestionclientes.infraestructura.input.rest.validation.ValidationGroups.OnCreate;
import com.banco.gestionclientes.infraestructura.input.rest.validation.ValidationGroups.OnUpdate;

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
	public ResponseEntity<ApiResponse<ClienteDTO>> guardar(@Validated(OnCreate.class) @RequestBody ClienteDTO dto) {

		Cliente clienteDominio = ClienteRestMapper.toDomain(dto);
		Cliente clienteGuardado = crearClienteUseCase.crear(clienteDominio);
		ClienteDTO clienteRespuesta = ClienteRestMapper.toDTO(clienteGuardado);

		ApiResponse<ClienteDTO> respuesta = ApiResponse.ok(clienteRespuesta, "Cliente creado correctamente");

		return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);

	}

	@PutMapping("/{id}")
	public ResponseEntity<ApiResponse<ClienteDTO>> actualizar(@PathVariable Long id,
			@Validated(OnUpdate.class) @RequestBody ClienteDTO dto) {

		Cliente clienteDominio = ClienteRestMapper.toDomain(dto);
		Cliente clienteActualizado = actualizarClienteUseCase.actualizar(id, clienteDominio);
		ClienteDTO clienteRespuesta = ClienteRestMapper.toDTO(clienteActualizado);

		ApiResponse<ClienteDTO> respuesta = ApiResponse.ok(clienteRespuesta, "Cliente actualizado correctamente");

		return ResponseEntity.ok(respuesta);
	}

	@GetMapping
	public ResponseEntity<ApiResponse<List<ClienteDTO>>> listar() {

		List<Cliente> clientesDominio = listarClientesUseCase.listar();
		List<ClienteDTO> clientesRespuesta = new ArrayList<>();

		for (Cliente cliente : clientesDominio) {
			ClienteDTO dto = ClienteRestMapper.toDTO(cliente);
			clientesRespuesta.add(dto);
		}
		ApiResponse<List<ClienteDTO>> respuesta = ApiResponse.ok(clientesRespuesta,
				"Listado de clientes obtenido correctamente");

		return ResponseEntity.ok(respuesta);
	}

	@GetMapping("/{id}")
	public ResponseEntity<ApiResponse<ClienteDTO>> obtenerPorId(@PathVariable Long id) {
		Optional<Cliente> optionalCliente = obtenerClienteUseCase.obtenerPorId(id);

		if (optionalCliente.isEmpty()) {
			ApiResponse<ClienteDTO> response = ApiResponse.ok(null, "Cliente no encontrado");

			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
		}

		Cliente cliente = optionalCliente.get();
		ClienteDTO dto = ClienteRestMapper.toDTO(cliente);

		ApiResponse<ClienteDTO> response = ApiResponse.ok(dto, "Cliente obtenido correctamente");

		return ResponseEntity.ok(response);
	}

	@GetMapping("/codigo/{clienteId}")
	public ResponseEntity<ClienteDTO> obtenerPorClienteId(@PathVariable String clienteId) {
		Optional<Cliente> optionalCliente = obtenerClienteUseCase.obtenerPorClienteId(clienteId);

		if (optionalCliente.isEmpty()) {
			return ResponseEntity.notFound().build();
		}

		Cliente cliente = optionalCliente.get();
		ClienteDTO dto = ClienteRestMapper.toDTO(cliente);

		return ResponseEntity.ok(dto);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<ApiResponse<Void>> eliminar(@PathVariable Long id) {

		eliminarClienteUseCase.eliminar(id);

		ApiResponse<Void> response = ApiResponse.ok(null, "Cliente eliminado correctamente");

		return ResponseEntity.ok(response);
	}
}
