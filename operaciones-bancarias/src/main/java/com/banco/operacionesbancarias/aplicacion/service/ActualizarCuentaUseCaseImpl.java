package com.banco.operacionesbancarias.aplicacion.service;

import com.banco.operacionesbancarias.aplicacion.ports.input.ActualizarCuentaUseCase;
import com.banco.operacionesbancarias.aplicacion.ports.output.CuentaRepositoryPort;
import com.banco.operacionesbancarias.aplicacion.ports.output.MovimientoRepositoryPort;
import com.banco.operacionesbancarias.dominio.excepciones.CuentaNoEncontradaException;
import com.banco.operacionesbancarias.dominio.modelo.Cuenta;
import com.banco.operacionesbancarias.dominio.service.CuentaDomainService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class ActualizarCuentaUseCaseImpl implements ActualizarCuentaUseCase {

	private final CuentaRepositoryPort cuentaRepository;
	private final MovimientoRepositoryPort movimientoRepository;
	private final CuentaDomainService domainService;

	@Override
	public Cuenta actualizar(Long id, Cuenta cambios) {
		// 1. Buscar cuenta existente
		Cuenta cuentaExistente = cuentaRepository.findById(id).orElseThrow(() -> new CuentaNoEncontradaException(id));

		// 2. Validar campos inmutables
		domainService.validarCamposInmutables(cuentaExistente, cambios);

		// 3. Verificar si hay movimientos
		boolean tieneMovimientos = movimientoRepository.existsByCuentaId(cuentaExistente.getId());

		// 4. Validar modificación de saldo inicial
		if (cambios.getSaldoInicial() != null) {
			domainService.validarModificacionSaldoInicial(cuentaExistente, cambios.getSaldoInicial(), tieneMovimientos);
		}

		// 5. Aplicar cambios permitidos
		domainService.aplicarCambios(cuentaExistente, cambios, tieneMovimientos);

		// 6. Guardar cambios
		return cuentaRepository.save(cuentaExistente);
	}
}