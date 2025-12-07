package com.banco.operacionesbancarias.dominio.service;

import com.banco.operacionesbancarias.dominio.enums.TipoMovimientoEnum;
import com.banco.operacionesbancarias.dominio.excepciones.MovimientoInvalidoException;
import com.banco.operacionesbancarias.dominio.excepciones.SaldoInsuficienteException;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class MovimientoDomainService {

	public BigDecimal normalizarValorSegunTipo(BigDecimal valor, TipoMovimientoEnum tipo) {
		if (tipo == TipoMovimientoEnum.RETIRO && valor.signum() > 0) {
			return valor.negate();
		} else if (tipo == TipoMovimientoEnum.DEPOSITO && valor.signum() < 0) {
			return valor.abs();
		}
		return valor;
	}

	public BigDecimal calcularNuevoSaldo(BigDecimal saldoBase, BigDecimal valorMovimiento) {
		BigDecimal nuevoSaldo = saldoBase.add(valorMovimiento);

		if (nuevoSaldo.compareTo(BigDecimal.ZERO) < 0) {
			throw new SaldoInsuficienteException();
		}

		return nuevoSaldo;
	}

	public <T> void validarModificacionMovimiento(Long movimientoId, List<T> movimientos,
			java.util.function.Function<T, Long> idExtractor) {

		if (movimientos.isEmpty()) {
			throw new MovimientoInvalidoException("No existen movimientos para esta cuenta");
		}

		T ultimoMovimiento = movimientos.get(0);
		Long ultimoId = idExtractor.apply(ultimoMovimiento);

		if (!ultimoId.equals(movimientoId) && movimientos.size() > 1) {
			throw new MovimientoInvalidoException(
					"Solo se puede modificar o eliminar el último o el único movimiento de la cuenta");
		}
	}
}