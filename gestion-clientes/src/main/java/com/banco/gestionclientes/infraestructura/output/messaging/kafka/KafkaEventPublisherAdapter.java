package com.banco.gestionclientes.infraestructura.output.messaging.kafka;

import java.time.LocalDateTime;
import java.util.Map;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import com.banco.gestionclientes.aplicacion.ports.output.EventPublisherPort;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class KafkaEventPublisherAdapter implements EventPublisherPort {

	private static final String TOPICO = "clientes-eventos";

	private final KafkaTemplate<String, Object> kafkaTemplate;

	private void enviar(String tipo, String clienteId) {
		Map<String, Object> evento = Map.of("evento", tipo, "clienteId", clienteId, "fecha", LocalDateTime.now());

		kafkaTemplate.send(TOPICO, clienteId, evento);
		kafkaTemplate.flush();
	}

	@Override
	public void clienteCreado(String clienteId) {
		enviar("CLIENTE_CREADO", clienteId);
	}

	@Override
	public void clienteActualizado(String clienteId) {
		enviar("CLIENTE_ACTUALIZADO", clienteId);
	}

	@Override
	public void clienteEliminado(String clienteId) {
		enviar("CLIENTE_ELIMINADO", clienteId);
	}

	@Override
	public void clienteActivado(String clienteId) {
		enviar("CLIENTE_ACTIVADO", clienteId);
	}

	@Override
	public void clienteDesactivado(String clienteId) {
		enviar("CLIENTE_DESACTIVADO", clienteId);
	}
}