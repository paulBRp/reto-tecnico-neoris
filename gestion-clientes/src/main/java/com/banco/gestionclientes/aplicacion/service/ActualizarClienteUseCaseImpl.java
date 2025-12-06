package com.banco.gestionclientes.aplicacion.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.banco.gestionclientes.aplicacion.ports.input.ActualizarClienteUseCase;
import com.banco.gestionclientes.aplicacion.ports.output.ClienteRepositoryPort;
import com.banco.gestionclientes.aplicacion.ports.output.EventPublisherPort;
import com.banco.gestionclientes.dominio.excepciones.ActualizacionInvalidaException;
import com.banco.gestionclientes.dominio.excepciones.CambioContrasenaInvalidoException;
import com.banco.gestionclientes.dominio.excepciones.ClienteNoEncontradoException;
import com.banco.gestionclientes.dominio.excepciones.ErrorPublicacionEventoException;
import com.banco.gestionclientes.dominio.modelo.Cliente;
import com.banco.gestionclientes.dominio.service.ClienteDomainService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ActualizarClienteUseCaseImpl implements ActualizarClienteUseCase {

	private final ClienteRepositoryPort repository;
	private final EventPublisherPort eventPublisher;
	private final PasswordEncoder passwordEncoder;
	private final ClienteDomainService domainService;

	@Override
	public Cliente actualizar(Long id, Cliente cambios) {

		// 1. Buscar cliente
		Cliente actual = repository.findById(id).orElseThrow(() -> new ClienteNoEncontradoException(id));

		boolean estabaActivo = actual.getEstado();

		try {
			// 2. Aplicar actualización de campos
			domainService.aplicarActualizacion(actual, cambios);

			// 3. Cambio de contraseña
			if (cambios.getContrasena() != null && !cambios.getContrasena().isBlank()) {

				try {
					domainService.validarCambioContrasena(cambios.getContrasena(), actual, passwordEncoder::matches);
				} catch (Exception ex) {
					throw new CambioContrasenaInvalidoException("Contraseña no válida: " + ex.getMessage());
				}

				actual.setContrasenaAnterior(actual.getContrasena());
				actual.setContrasena(passwordEncoder.encode(cambios.getContrasena()));
			}

			// 4. Guardar cambios
			Cliente actualizado = repository.save(actual);

			// 5. Publicar eventos de estado
			try {
				if (estabaActivo && !actualizado.getEstado()) {
					eventPublisher.clienteDesactivado(actualizado.getClienteId());
				} else if (!estabaActivo && actualizado.getEstado()) {
					eventPublisher.clienteActivado(actualizado.getClienteId());
				}
			} catch (Exception ex) {
				throw new ErrorPublicacionEventoException("No se pudo publicar el evento de actualización del cliente",
						ex);
			}

			return actualizado;

		} catch (RuntimeException ex) {
			throw new ActualizacionInvalidaException(
					"Error al actualizar el cliente con id " + id + ": " + ex.getMessage(), ex);
		}
	}
}
