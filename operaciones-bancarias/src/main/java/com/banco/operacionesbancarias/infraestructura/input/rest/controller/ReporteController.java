package com.banco.operacionesbancarias.infraestructura.input.rest.controller;

import com.banco.operacionesbancarias.aplicacion.ports.input.GenerarReporteUseCase;
import com.banco.operacionesbancarias.dominio.excepciones.FechaInvalidaException;
import com.banco.operacionesbancarias.dominio.modelo.Reporte;
import com.banco.operacionesbancarias.infraestructura.input.rest.dto.response.ReporteResponse;
import com.banco.operacionesbancarias.infraestructura.input.rest.mapper.ReporteRestMapper;
import com.banco.operacionesbancarias.infraestructura.input.rest.response.ApiResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Controlador REST para generación de reportes de estado de cuenta
 */
@RestController
@RequestMapping("/reportes")
@RequiredArgsConstructor
@Slf4j
public class ReporteController {

	private final GenerarReporteUseCase generarReporteUseCase;

	@GetMapping
	public ResponseEntity<ApiResponse<List<ReporteResponse>>> generar(@RequestParam String clienteId,
			@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaInicio,
			@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaFin) {

		log.info("Generando reporte para cliente={} desde {} hasta {}", clienteId, fechaInicio, fechaFin);

		// Validar rango de fechas
		if (fechaInicio.isAfter(fechaFin)) {
			log.warn("Rango de fechas inválido: fechaInicio={} > fechaFin={}", fechaInicio, fechaFin);
			throw new FechaInvalidaException("La fecha de inicio no puede ser posterior a la fecha fin");
		}

		// Ejecutar caso de uso
		List<Reporte> reportes = generarReporteUseCase.generar(clienteId, fechaInicio, fechaFin);

		// Convertir a response
		List<ReporteResponse> response = reportes.stream().map(ReporteRestMapper::toResponse)
				.collect(Collectors.toList());

		log.info("Reporte generado exitosamente para cliente={}, {} cuentas encontradas", clienteId, response.size());

		return ResponseEntity.ok(ApiResponse.ok(response, "Reporte generado exitosamente"));
	}
}