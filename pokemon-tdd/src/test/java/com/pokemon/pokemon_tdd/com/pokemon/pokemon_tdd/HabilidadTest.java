package com.pokemon.pokemon_tdd;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class HabilidadTest {

	@Test
	void testHabilidadValida() {

		Habilidad h = new Habilidad("Lanzallamas", Tipo.FUEGO, 90);

		assertNotNull(h);
		assertEquals("Lanzallamas", h.getNombre());
		assertEquals(Tipo.FUEGO, h.getTipo());
		assertEquals(90, h.getPotencia());
	}

	@Test
	void testNombreVacio() {

		assertThrows(IllegalArgumentException.class, () -> {
			new Habilidad("", Tipo.FUEGO, 90);
		});
	}

	@Test
	void testNombreNull() {

		assertThrows(IllegalArgumentException.class, () -> {
			new Habilidad(null, Tipo.FUEGO, 90);
		});
	}

	@Test
	void testTipoNull() {

		assertThrows(IllegalArgumentException.class, () -> {
			new Habilidad("Lanzallamas", null, 90);
		});
	}

	@Test
	void testPotenciaCero() {

		assertThrows(IllegalArgumentException.class, () -> {
			new Habilidad("Lanzallamas", Tipo.FUEGO, 0);
		});
	}

	@Test
	void testPotenciaNegativa() {

		assertThrows(IllegalArgumentException.class, () -> {
			new Habilidad("Lanzallamas", Tipo.FUEGO, -10);
		});
	}
}