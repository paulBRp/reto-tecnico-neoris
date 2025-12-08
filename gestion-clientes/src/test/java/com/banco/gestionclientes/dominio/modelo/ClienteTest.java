package com.banco.gestionclientes.dominio.modelo;

import com.banco.gestionclientes.dominio.enums.Genero;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests unitarios para la entidad Cliente")
class ClienteTest {

	private Cliente cliente;

	@BeforeEach
	void setUp() {
		// Crear un nuevo cliente antes de cada test para evitar contaminación
		cliente = new Cliente();
	}

	@Test
	@DisplayName("Debería crear un cliente correctamente con todos los atributos")
	void deberiaCrearClienteCorrectamente() {
		// Given
		LocalDateTime ahora = LocalDateTime.now();

		cliente.setClienteId("CLI-001");
		cliente.setContrasena("password123");
		cliente.setEstado(true);
		cliente.setFechaCreacion(ahora);

		// Atributos heredados de Persona
		cliente.setId(1L);
		cliente.setNombre("Juan Pérez");
		cliente.setGenero(Genero.M);
		cliente.setEdad(30);
		cliente.setIdentificacion("1234567890");
		cliente.setDireccion("Av. Principal 123");
		cliente.setTelefono("0987654321");

		// Then - Atributos propios de Cliente
		assertNotNull(cliente);
		assertEquals("CLI-001", cliente.getClienteId());
		assertEquals("password123", cliente.getContrasena());
		assertTrue(cliente.getEstado());
		assertEquals(ahora, cliente.getFechaCreacion());

		// Then - Atributos heredados de Persona
		assertEquals(1L, cliente.getId());
		assertEquals("Juan Pérez", cliente.getNombre());
		assertEquals(Genero.M, cliente.getGenero());
		assertEquals(30, cliente.getEdad());
		assertEquals("1234567890", cliente.getIdentificacion());
		assertEquals("Av. Principal 123", cliente.getDireccion());
		assertEquals("0987654321", cliente.getTelefono());
	}

	@Test
	@DisplayName("Debería heredar correctamente de Persona")
	void deberiaHeredarDePersona() {
		// When - Configurar solo atributos de Persona
		cliente.setNombre("María López");
		cliente.setGenero(Genero.F);
		cliente.setEdad(25);
		cliente.setIdentificacion("0987654321");
		cliente.setDireccion("Calle Secundaria 456");
		cliente.setTelefono("0912345678");

		// Then - Verificar herencia de Persona
		assertTrue(cliente instanceof Persona);
		assertEquals("María López", cliente.getNombre());
		assertEquals(Genero.F, cliente.getGenero());
		assertEquals(25, cliente.getEdad());
		assertEquals("0987654321", cliente.getIdentificacion());
		assertEquals("Calle Secundaria 456", cliente.getDireccion());
		assertEquals("0912345678", cliente.getTelefono());
	}

	@Test
	@DisplayName("Debería cambiar el estado del cliente de activo a inactivo")
	void deberiaCambiarEstadoDelCliente() {
		// Given
		cliente.setClienteId("CLI-002");
		cliente.setNombre("Pedro García");
		cliente.setEstado(true);

		// When
		cliente.setEstado(false);

		// Then
		assertFalse(cliente.getEstado());
	}

	@Test
	@DisplayName("Debería permitir actualizar la contraseña y guardar la anterior")
	void deberiaActualizarContrasena() {
		// Given
		cliente.setClienteId("CLI-003");
		cliente.setContrasena("passwordVieja");

		// When
		String contrasenaAnterior = cliente.getContrasena();
		cliente.setContrasenaAnterior(contrasenaAnterior);
		cliente.setContrasena("passwordNueva");

		// Then
		assertEquals("passwordNueva", cliente.getContrasena());
		assertEquals("passwordVieja", cliente.getContrasenaAnterior());
	}

	@Test
	@DisplayName("Debería crear un cliente usando el constructor con todos los argumentos")
	void deberiaCrearClienteConConstructorCompleto() {
		// Given
		LocalDateTime fechaCreacion = LocalDateTime.of(2024, 1, 15, 10, 30);

		// When
		Cliente clienteCompleto = new Cliente("CLI-004", "password456", null, true, fechaCreacion);

		// Configurar atributos de Persona
		clienteCompleto.setId(2L);
		clienteCompleto.setNombre("Ana Torres");
		clienteCompleto.setGenero(Genero.F);
		clienteCompleto.setEdad(28);

		// Then
		assertEquals("CLI-004", clienteCompleto.getClienteId());
		assertEquals("password456", clienteCompleto.getContrasena());
		assertNull(clienteCompleto.getContrasenaAnterior());
		assertTrue(clienteCompleto.getEstado());
		assertEquals(fechaCreacion, clienteCompleto.getFechaCreacion());
		assertEquals("Ana Torres", clienteCompleto.getNombre());
		assertEquals(28, clienteCompleto.getEdad());
	}

	@Test
	@DisplayName("Debería permitir crear un cliente sin contraseña anterior")
	void deberiaCrearClienteSinContrasenaAnterior() {
		// Given & When
		cliente.setClienteId("CLI-005");
		cliente.setContrasena("primeraPassword");
		cliente.setContrasenaAnterior(null);

		// Then
		assertNotNull(cliente.getContrasena());
		assertNull(cliente.getContrasenaAnterior());
	}
}