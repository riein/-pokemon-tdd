package com.pokemon.pokemon_tdd;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;

public class PokemonTest {

	@Test
	void testPokemonValido() {
		Pokemon p = new Pokemon("Pikachu", Tipo.FUEGO, 100, 80, 20, Estado.ACTIVO, new ArrayList<>());

		assertNotNull(p);
		assertEquals("Pikachu", p.getNombre());
		assertEquals(Tipo.FUEGO, p.getTipo());
		assertEquals(100, p.getVidaMaxima());
		assertEquals(80, p.getVidaActual());
		assertEquals(20, p.getDefensa());
		assertEquals(Estado.ACTIVO, p.getEstado());
	}

	@Test
	void testValidacionesConstructor() {
		assertThrows(IllegalArgumentException.class,
				() -> new Pokemon("", Tipo.FUEGO, 100, 80, 20, Estado.ACTIVO, new ArrayList<>()));
		assertThrows(IllegalArgumentException.class,
				() -> new Pokemon(null, Tipo.FUEGO, 100, 80, 20, Estado.ACTIVO, new ArrayList<>()));
		assertThrows(IllegalArgumentException.class,
				() -> new Pokemon("P", Tipo.FUEGO, 0, 80, 20, Estado.ACTIVO, new ArrayList<>()));
		assertThrows(IllegalArgumentException.class,
				() -> new Pokemon("P", Tipo.FUEGO, 100, 120, 20, Estado.ACTIVO, new ArrayList<>()));
		assertThrows(IllegalArgumentException.class,
				() -> new Pokemon("P", Tipo.FUEGO, 100, 80, -1, Estado.ACTIVO, new ArrayList<>()));
		assertThrows(IllegalArgumentException.class,
				() -> new Pokemon("P", Tipo.FUEGO, 100, 80, 20, null, new ArrayList<>()));
	}

	@Test
	void testMasDeCuatroHabilidades() {
		ArrayList<Habilidad> habs = new ArrayList<>();
		for (int i = 0; i < 5; i++) {
			habs.add(new Habilidad("H" + i, Tipo.FUEGO, 10));
		}

		assertThrows(IllegalArgumentException.class,
				() -> new Pokemon("Pikachu", Tipo.FUEGO, 100, 80, 20, Estado.ACTIVO, habs));
	}

	@Test
	void testRecibirDanio() {
		Pokemon p = new Pokemon("P", Tipo.FUEGO, 100, 100, 10, Estado.ACTIVO, new ArrayList<>());
		p.recibirDanio(30);
		assertEquals(80, p.getVidaActual());
	}

	@Test
	void testDanioMinimo() {
		Pokemon p = new Pokemon("P", Tipo.FUEGO, 100, 100, 50, Estado.ACTIVO, new ArrayList<>());
		p.recibirDanio(10);
		assertEquals(99, p.getVidaActual());
	}

	@Test
	void testDebilitado() {
		Pokemon p = new Pokemon("P", Tipo.FUEGO, 100, 10, 0, Estado.ACTIVO, new ArrayList<>());
		p.recibirDanio(20);
		assertEquals(Estado.DEBILITADO, p.getEstado());
		assertEquals(0, p.getVidaActual());
	}

	@Test
	void testCurarse() {
		Pokemon p = new Pokemon("P", Tipo.FUEGO, 100, 10, 0, Estado.DEBILITADO, new ArrayList<>());
		p.curarse();
		assertEquals(100, p.getVidaActual());
		assertEquals(Estado.ACTIVO, p.getEstado());
	}

	@Test
	void testEstaDebilitado() {
		Pokemon p = new Pokemon("P", Tipo.FUEGO, 100, 0, 0, Estado.DEBILITADO, new ArrayList<>());
		assertTrue(p.estaDebilitado());
	}

	@Test
	void testReiniciarEstado() {
		Pokemon p = new Pokemon("P", Tipo.FUEGO, 100, 10, 0, Estado.DEBILITADO, new ArrayList<>());
		p.reiniciarEstado();
		assertEquals(Estado.ACTIVO, p.getEstado());
	}
}