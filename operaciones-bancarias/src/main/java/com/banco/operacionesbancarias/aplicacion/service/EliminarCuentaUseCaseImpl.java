package com.banco.operacionesbancarias.aplicacion.service;

import com.banco.operacionesbancarias.aplicacion.ports.input.EliminarCuentaUseCase;
import com.banco.operacionesbancarias.aplicacion.ports.output.CuentaRepositoryPort;
import com.banco.operacionesbancarias.aplicacion.ports.output.MovimientoRepositoryPort;
import com.banco.operacionesbancarias.dominio.excepciones.CuentaNoEncontradaException;
import com.banco.operacionesbancarias.dominio.modelo.Cuenta;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class EliminarCuentaUseCaseImpl implements EliminarCuentaUseCase {

	private final CuentaRepositoryPort cuentaRepository;
	private final MovimientoRepositoryPort movimientoRepository;

	@Override
	public void eliminar(Long id) {
		Cuenta cuenta = cuentaRepository.findById(id).orElseThrow(() -> new CuentaNoEncontradaException(id));

		log.info("Eliminando movimientos asociados a la cuenta {}", cuenta.getNumeroCuenta());
		movimientoRepository.deleteAllByCuentaId(cuenta.getId());

		log.info("Eliminando cuenta {}", cuenta.getNumeroCuenta());
		cuentaRepository.delete(cuenta);

		log.info("Cuenta {} y sus movimientos asociados eliminados correctamente", cuenta.getNumeroCuenta());
	}
}
