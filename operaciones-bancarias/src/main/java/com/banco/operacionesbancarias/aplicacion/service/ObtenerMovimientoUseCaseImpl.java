package com.banco.operacionesbancarias.aplicacion.service;

import com.banco.operacionesbancarias.aplicacion.ports.input.ObtenerMovimientoUseCase;
import com.banco.operacionesbancarias.aplicacion.ports.output.ClienteServicePort;
import com.banco.operacionesbancarias.aplicacion.ports.output.CuentaRepositoryPort;
import com.banco.operacionesbancarias.aplicacion.ports.output.MovimientoRepositoryPort;
import com.banco.operacionesbancarias.dominio.excepciones.ClienteNoEncontradoException;
import com.banco.operacionesbancarias.dominio.excepciones.CuentaNoEncontradaException;
import com.banco.operacionesbancarias.dominio.modelo.Cliente;
import com.banco.operacionesbancarias.dominio.modelo.Cuenta;
import com.banco.operacionesbancarias.dominio.modelo.Movimiento;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
@Slf4j
public class ObtenerMovimientoUseCaseImpl implements ObtenerMovimientoUseCase {

	private final MovimientoRepositoryPort movimientoRepository;
	private final CuentaRepositoryPort cuentaRepository;
	private final ClienteServicePort clienteService;

	@Override
	public List<Movimiento> listarPorCuenta(Long cuentaId) {
		// 1. Buscar cuenta
		Cuenta cuenta = cuentaRepository.findById(cuentaId)
				.orElseThrow(() -> new CuentaNoEncontradaException(cuentaId));

		// 2. Enriquecer con nombre de cliente
		enriquecerConNombreCliente(cuenta);

		// 3. Obtener movimientos
		List<Movimiento> movimientos = movimientoRepository.findByCuentaOrderByFechaDesc(cuenta);

		// 4. Asignar cuenta a cada movimiento
		movimientos.forEach(m -> m.setCuenta(cuenta));

		return movimientos;
	}

	private void enriquecerConNombreCliente(Cuenta cuenta) {
		try {
			Cliente cliente = clienteService.obtenerClientePorClienteId(cuenta.getClienteId());
			cuenta.setClienteNombre(cliente.getNombre());

		} catch (ClienteNoEncontradoException e) {
			cuenta.setClienteNombre("(Cliente no encontrado)");
			log.warn("No se encontró cliente con ID {}: {}", cuenta.getClienteId(), e.getMessage());

		} catch (Exception e) {
			cuenta.setClienteNombre("(Error al consultar cliente)");
			log.error("Error obteniendo nombre para clienteId {}: {}", cuenta.getClienteId(), e.getMessage());
		}
	}
}
