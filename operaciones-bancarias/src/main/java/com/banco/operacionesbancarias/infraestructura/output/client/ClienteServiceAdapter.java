package com.banco.operacionesbancarias.infraestructura.output.client;

import com.banco.operacionesbancarias.aplicacion.ports.output.ClienteServicePort;
import com.banco.operacionesbancarias.dominio.excepciones.ClienteNoEncontradoException;
import com.banco.operacionesbancarias.dominio.modelo.Cliente;
import com.banco.operacionesbancarias.infraestructura.input.rest.response.ApiResponse;
import com.banco.operacionesbancarias.infraestructura.output.client.dto.response.ClienteResponse;
import com.banco.operacionesbancarias.infraestructura.output.client.mapper.ClienteClientMapper;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.time.Duration;

@Component
@RequiredArgsConstructor
public class ClienteServiceAdapter implements ClienteServicePort {

	@Qualifier("webClient")
	private final WebClient webClient;

	private final ClienteClientMapper mapper;

	private static final Duration TIMEOUT = Duration.ofSeconds(5);

	@Override
	public Cliente obtenerClientePorClienteId(String clienteId) {
		Mono<ApiResponse<ClienteResponse>> responseMono = webClient.get().uri("/codigo/{clienteId}", clienteId)
				.retrieve()
				.onStatus(status -> status.value() == 404,
						response -> Mono.error(
								new ClienteNoEncontradoException("Cliente no encontrado con clienteId: " + clienteId)))
				.onStatus(status -> status.is5xxServerError(),
						response -> Mono.error(new RuntimeException("Error al consultar el servicio de clientes")))
				.bodyToMono(new ParameterizedTypeReference<ApiResponse<ClienteResponse>>() {
				});

		ApiResponse<ClienteResponse> apiResponse = responseMono.block(TIMEOUT);

		if (apiResponse == null || apiResponse.getData() == null) {
			throw new ClienteNoEncontradoException("Cliente no encontrado con clienteId: " + clienteId);
		}

		ClienteResponse clienteResponse = apiResponse.getData();

		return mapper.toDomain(clienteResponse);
	}

	@Override
	public Cliente obtenerClientePorId(String id) {
		Mono<ApiResponse<ClienteResponse>> responseMono = webClient.get().uri("/{id}", id).retrieve()
				.onStatus(status -> status.value() == 404,
						response -> Mono.error(new ClienteNoEncontradoException("Cliente no encontrado con id: " + id)))
				.onStatus(status -> status.is5xxServerError(),
						response -> Mono.error(new RuntimeException("Error al consultar el servicio de clientes")))
				.bodyToMono(new ParameterizedTypeReference<ApiResponse<ClienteResponse>>() {
				});

		ApiResponse<ClienteResponse> apiResponse = responseMono.block(TIMEOUT);

		if (apiResponse == null || apiResponse.getData() == null) {
			throw new ClienteNoEncontradoException("Cliente no encontrado con id: " + id);
		}

		ClienteResponse clienteResponse = apiResponse.getData();

		return mapper.toDomain(clienteResponse);
	}
}