package com.banco.operacionesbancarias;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test")
@DisplayName("Tests de Integración - Operaciones Bancarias")
class OperacionesBancariasApplicationTests {

	@Test
	@DisplayName("El contexto de Spring debería cargar correctamente")
	void contextLoads() {
		// Este test verifica que:
		// 1. El contexto de Spring arranca sin errores
		// 2. Todas las dependencias se inyectan correctamente
		// 3. No hay errores de configuración
	}
}