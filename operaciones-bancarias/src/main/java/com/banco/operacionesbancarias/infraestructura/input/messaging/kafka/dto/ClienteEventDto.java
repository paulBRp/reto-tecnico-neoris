package com.banco.operacionesbancarias.infraestructura.input.messaging.kafka.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClienteEventDto {
	private String evento;
	private String clienteId;
}