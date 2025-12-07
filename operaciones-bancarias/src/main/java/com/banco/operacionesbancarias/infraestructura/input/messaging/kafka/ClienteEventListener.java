package com.banco.operacionesbancarias.infraestructura.input.messaging.kafka;

import com.banco.operacionesbancarias.aplicacion.ports.input.GestionarCuentasClienteUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@Slf4j
@RequiredArgsConstructor
public class ClienteEventListener {

	private final GestionarCuentasClienteUseCase gestionarCuentasUseCase;

	@KafkaListener(topics = "clientes-eventos", groupId = "operaciones-group", containerFactory = "kafkaListenerContainerFactory")
	public void consumirEvento(Map<String, Object> evento) {
		String tipoEvento = (String) evento.get("evento");
		String clienteId = (String) evento.get("clienteId");

		log.info("Evento recibido: {} para cliente {}", tipoEvento, clienteId);

		try {
			procesarEvento(tipoEvento, clienteId);
		} catch (Exception e) {
			log.error("Error procesando evento {} para cliente {}: {}", tipoEvento, clienteId, e.getMessage(), e);
		}
	}

	private void procesarEvento(String tipoEvento, String clienteId) {
		switch (tipoEvento) {
		case "CLIENTE_DESACTIVADO" -> {
			log.info("Procesando desactivación de cliente {}", clienteId);
			gestionarCuentasUseCase.inactivarCuentasDeCliente(clienteId);
		}
		case "CLIENTE_ACTIVADO" -> {
			log.info("Procesando activación de cliente {}", clienteId);
			gestionarCuentasUseCase.activarCuentasDeCliente(clienteId);
		}
		case "CLIENTE_ELIMINADO" -> {
			log.info("Procesando eliminación de cliente {}", clienteId);
			gestionarCuentasUseCase.eliminarCuentasDeCliente(clienteId);
		}
		default -> {
			log.warn("Evento desconocido recibido: {}", tipoEvento);
		}
		}
	}
}