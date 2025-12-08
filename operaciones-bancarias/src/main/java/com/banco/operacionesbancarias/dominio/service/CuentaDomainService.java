package com.banco.operacionesbancarias.dominio.service;

import com.banco.operacionesbancarias.dominio.excepciones.CampoInmutableException;
import com.banco.operacionesbancarias.dominio.modelo.Cuenta;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@Slf4j
public class CuentaDomainService {

	public void validarCamposInmutables(Cuenta actual, Cuenta cambios) {
		if (!actual.getNumeroCuenta().equals(cambios.getNumeroCuenta())) {
			log.atError().log("Cuenta actual: {} - Cuenta cambios: {}", actual.getNumeroCuenta(),
					cambios.getNumeroCuenta());

			throw new CampoInmutableException("número de cuenta");
		}

		if (!actual.getClienteId().equals(cambios.getClienteId())) {
			throw new CampoInmutableException("cliente asociado");
		}
	}

	public void validarModificacionSaldoInicial(Cuenta cuentaExistente, BigDecimal nuevoSaldoInicial,
			boolean tieneMovimientos) {

		if (tieneMovimientos && nuevoSaldoInicial != null
				&& nuevoSaldoInicial.compareTo(cuentaExistente.getSaldoInicial()) != 0) {
			throw new CampoInmutableException("saldo inicial de una cuenta con movimientos");
		}
	}

	public void aplicarCambios(Cuenta cuentaExistente, Cuenta cambios, boolean tieneMovimientos) {

		if (cambios.getTipoCuenta() != null) {
			cuentaExistente.setTipoCuenta(cambios.getTipoCuenta());
		}

		if (cambios.getEstado() != null) {
			cuentaExistente.setEstado(cambios.getEstado());
		}

		if (!tieneMovimientos && cambios.getSaldoInicial() != null) {
			cuentaExistente.setSaldoInicial(cambios.getSaldoInicial());
		}
	}

	public void inicializarSaldoInicial(Cuenta cuenta) {
		if (cuenta.getSaldoInicial() == null) {
			cuenta.setSaldoInicial(BigDecimal.ZERO);
		}
	}
}
