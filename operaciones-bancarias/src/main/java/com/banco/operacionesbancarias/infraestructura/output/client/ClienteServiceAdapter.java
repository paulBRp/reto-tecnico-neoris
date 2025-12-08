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

import java.time.Duration;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class ClienteServiceAdapter implements ClienteServicePort {

	@Qualifier("webClient")
	private final WebClient webClient;

	private final ClienteClientMapper mapper;

	private static final Duration TIMEOUT = Duration.ofSeconds(5);

	@Override
	public Optional<Cliente> obtenerClientePorClienteId(String clienteId) {
		try {
			ApiResponse<ClienteResponse> apiResponse = webClient.get().uri("/clientes/codigo/{clienteId}", clienteId).retrieve()
					.bodyToMono(new ParameterizedTypeReference<ApiResponse<ClienteResponse>>() {
					}).block(TIMEOUT);

			if (apiResponse == null || apiResponse.getData() == null) {
				return Optional.empty();
			}

			Cliente cliente = mapper.toDomain(apiResponse.getData());
			return Optional.of(cliente);

		} catch (ClienteNoEncontradoException e) {
			// Si el endpoint devuelve 404
			return Optional.empty();
		} catch (Exception e) {
			// Cualquier otro error
			return Optional.empty();
		}
	}

	@Override
	public Optional<Cliente> obtenerClientePorId(Long id) {
		try {
			ApiResponse<ClienteResponse> apiResponse = webClient.get().uri("/{id}", id).retrieve()
					.bodyToMono(new ParameterizedTypeReference<ApiResponse<ClienteResponse>>() {
					}).block(TIMEOUT);

			if (apiResponse == null || apiResponse.getData() == null) {
				return Optional.empty();
			}

			Cliente cliente = mapper.toDomain(apiResponse.getData());
			return Optional.of(cliente);

		} catch (ClienteNoEncontradoException e) {
			return Optional.empty();
		} catch (Exception e) {
			return Optional.empty();
		}
	}
}
