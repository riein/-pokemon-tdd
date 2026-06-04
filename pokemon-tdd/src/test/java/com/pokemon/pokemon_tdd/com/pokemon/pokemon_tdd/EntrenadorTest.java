package com.pokemon.pokemon_tdd;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;

public class EntrenadorTest {

	@Test
	void testEntrenadorValido() {
		Entrenador e = new Entrenador("Ash");

		assertEquals("Ash", e.getNombre());
		assertEquals('Z', e.getRango());
	}

	@Test
	void testValidacionesNombre() {
		assertThrows(IllegalArgumentException.class, () -> new Entrenador(""));
		assertThrows(IllegalArgumentException.class, () -> new Entrenador(null));
	}

	@Test
	void testAnadirPokemon() {
		Entrenador e = new Entrenador("Ash");
		Pokemon p = new Pokemon("P", Tipo.FUEGO, 100, 100, 10, Estado.ACTIVO, new ArrayList<>());

		e.anadirPokemon(p);

		assertEquals(1, e.getEquipo().size());
		assertEquals(p, e.getPokemonActivo());
	}

	@Test
	void testEquipoCompleto() {
		Entrenador e = new Entrenador("Ash");

		for (int i = 0; i < 6; i++) {
			e.anadirPokemon(new Pokemon("P" + i, Tipo.FUEGO, 100, 100, 10, Estado.ACTIVO, new ArrayList<>()));
		}

		assertThrows(IllegalStateException.class, () -> e
				.anadirPokemon(new Pokemon("Extra", Tipo.FUEGO, 100, 100, 10, Estado.ACTIVO, new ArrayList<>())));
	}

	@Test
	void testCambiarPokemonActivo() {
		Entrenador e = new Entrenador("Ash");

		Pokemon p1 = new Pokemon("P1", Tipo.FUEGO, 100, 100, 10, Estado.ACTIVO, new ArrayList<>());
		Pokemon p2 = new Pokemon("P2", Tipo.FUEGO, 100, 100, 10, Estado.ACTIVO, new ArrayList<>());

		e.anadirPokemon(p1);
		e.anadirPokemon(p2);

		e.cambiarPokemonActivo(p2);

		assertEquals(p2, e.getPokemonActivo());
	}

	@Test
	void testCambiarPokemonNoExiste() {
		Entrenador e = new Entrenador("Ash");

		Pokemon p = new Pokemon("P", Tipo.FUEGO, 100, 100, 10, Estado.ACTIVO, new ArrayList<>());

		assertThrows(IllegalArgumentException.class, () -> e.cambiarPokemonActivo(p));
	}

	@Test
	void testEquipoVacio() {
		Entrenador e = new Entrenador("Ash");

		assertFalse(e.tienePokemonDisponibles());
	}

	@Test
	void testTienePokemonDisponibles() {
		Entrenador e = new Entrenador("Ash");

		e.anadirPokemon(new Pokemon("P", Tipo.FUEGO, 100, 100, 10, Estado.ACTIVO, new ArrayList<>()));

		assertTrue(e.tienePokemonDisponibles());
	}

	@Test
	void testNumeroDebilitados() {
		Entrenador e = new Entrenador("Ash");

		Pokemon p = new Pokemon("P", Tipo.FUEGO, 100, 10, 0, Estado.ACTIVO, new ArrayList<>());
		p.recibirDanio(200);

		e.anadirPokemon(p);

		assertEquals(1, e.getNumeroPokemonDebilitados());
	}

	@Test
	void testRangoSubirBajar() {
		Entrenador e = new Entrenador("Ash");

		e.subirRango();
		assertEquals('Y', e.getRango());

		e.bajarRango();
		assertEquals('Z', e.getRango());
	}

	@Test
	void testBajarRangoMinimo() {
		Entrenador e = new Entrenador("Ash");

		e.bajarRango();
		assertEquals('Z', e.getRango());
	}
}