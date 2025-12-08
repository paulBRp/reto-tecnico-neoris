package com.banco.operacionesbancarias.aplicacion.service;

import com.banco.operacionesbancarias.aplicacion.ports.input.GenerarReporteUseCase;
import com.banco.operacionesbancarias.aplicacion.ports.output.ClienteServicePort;
import com.banco.operacionesbancarias.aplicacion.ports.output.CuentaRepositoryPort;
import com.banco.operacionesbancarias.aplicacion.ports.output.MovimientoRepositoryPort;
import com.banco.operacionesbancarias.dominio.excepciones.ReporteException;
import com.banco.operacionesbancarias.dominio.modelo.Cliente;
import com.banco.operacionesbancarias.dominio.modelo.Cuenta;
import com.banco.operacionesbancarias.dominio.modelo.Movimiento;
import com.banco.operacionesbancarias.dominio.modelo.Reporte;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
@Slf4j
public class GenerarReporteUseCaseImpl implements GenerarReporteUseCase {

	private final CuentaRepositoryPort cuentaRepository;
	private final MovimientoRepositoryPort movimientoRepository;
	private final ClienteServicePort clienteService;

	@Override
	public List<Reporte> generar(String clienteId, LocalDate fechaInicio, LocalDate fechaFin) {
		// 1. Buscar cuentas del cliente
		List<Cuenta> cuentas = cuentaRepository.findByClienteId(clienteId);

		if (cuentas.isEmpty()) {
			throw new ReporteException("No se encontraron cuentas para el cliente " + clienteId);
		}

		// 2. Generar reporte por cada cuenta
		return cuentas.stream().map(cuenta -> generarReporteCuenta(cuenta, fechaInicio, fechaFin))
				.collect(Collectors.toList());
	}

	private Reporte generarReporteCuenta(Cuenta cuenta, LocalDate fechaInicio, LocalDate fechaFin) {
		// 1. Enriquecer con nombre de cliente
		enriquecerConNombreCliente(cuenta);

		// 2. Recuperar movimientos dentro del rango de fechas
		List<Movimiento> movimientos = movimientoRepository.findByCuentaAndFechaBetweenOrderByFechaAsc(cuenta,
				fechaInicio.atStartOfDay(), fechaFin.atTime(23, 59, 59));

		// 3. Construir reporte
		return Reporte.builder().clienteNombre(cuenta.getClienteNombre()).numeroCuenta(cuenta.getNumeroCuenta())
				.tipoCuenta(cuenta.getTipoCuenta()).saldoInicial(cuenta.getSaldoInicial()).estado(cuenta.getEstado())
				.movimientos(movimientos).build();
	}

	private void enriquecerConNombreCliente(Cuenta cuenta) {
		try {
			Optional<Cliente> clienteOpt = clienteService.obtenerClientePorClienteId(cuenta.getClienteId());

			if (clienteOpt.isPresent()) {
				// Cliente encontrado
				Cliente cliente = clienteOpt.get();
				cuenta.setClienteNombre(cliente.getNombre());
			} else {
				// Cliente no encontrado
				cuenta.setClienteNombre("(Cliente no encontrado)");
				log.warn("No se encontró cliente con ID {}", cuenta.getClienteId());
			}

		} catch (Exception e) {
			// Error inesperado (timeout, servidor caído, etc.)
			cuenta.setClienteNombre("(Error al consultar cliente)");
			log.error("Error obteniendo nombre para clienteId {}: {}", cuenta.getClienteId(), e.getMessage());
		}
	}
}