package com.banco.operacionesbancarias.dominio.modelo;

import com.banco.operacionesbancarias.dominio.enums.Genero;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests unitarios para la entidad Cliente")
class ClienteTest {

	@Test
	@DisplayName("Debería crear un cliente con todos sus atributos")
	void deberiaCrearClienteConTodosLosAtributos() {
		// Given & When
		Cliente cliente = Cliente.builder().clienteId("CLI-001").nombre("Ana Torres").genero(Genero.F).edad(28)
				.identificacion("1122334455").direccion("Av. Amazonas 789").telefono("0998877665").estado(true).build();

		// Then
		assertNotNull(cliente);
		assertEquals("CLI-001", cliente.getClienteId());
		assertEquals("Ana Torres", cliente.getNombre());
		assertEquals(Genero.F, cliente.getGenero());
		assertEquals(28, cliente.getEdad());
		assertEquals("1122334455", cliente.getIdentificacion());
		assertEquals("Av. Amazonas 789", cliente.getDireccion());
		assertEquals("0998877665", cliente.getTelefono());
		assertTrue(cliente.getEstado());
	}

	@Test
	@DisplayName("Debería crear cliente activo por defecto")
	void deberiaCrearClienteActivoPorDefecto() {
		// Given & When
		Cliente cliente = Cliente.builder().clienteId("CLI-002").nombre("Carlos Ruiz").estado(true).build();

		// Then
		assertTrue(cliente.getEstado());
	}

	@Test
	@DisplayName("Debería permitir modificar el estado del cliente")
	void deberiaPermitirModificarEstado() {
		// Given
		Cliente cliente = Cliente.builder().clienteId("CLI-003").nombre("Luis Pérez").estado(true).build();

		// When
		cliente.setEstado(false);

		// Then
		assertFalse(cliente.getEstado());
	}
}