package com.pokemon.pokemon_tdd;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;

public class CombateTest {

	@Test
	void testCrearCombate() {

		Entrenador e1 = new Entrenador("Ash");
		Entrenador e2 = new Entrenador("Gary");

		Combate combate = new Combate(e1, e2);

		assertNotNull(combate);
		assertEquals(e1, combate.getTurnoActual());
	}

	@Test
	void testCalcularDanio() {

		Pokemon defensor = new Pokemon("Bulbasaur", Tipo.PLANTA, 100, 100, 20, Estado.ACTIVO, new ArrayList<>());

		Habilidad habilidad = new Habilidad("Lanzallamas", Tipo.FUEGO, 50);

		Entrenador e1 = new Entrenador("Ash");
		Entrenador e2 = new Entrenador("Gary");

		Combate combate = new Combate(e1, e2);

		assertEquals(30, combate.calcularDanio(habilidad, defensor));
	}

	@Test
	void testDanioMinimoUno() {

		Pokemon defensor = new Pokemon("Bulbasaur", Tipo.PLANTA, 100, 100, 50, Estado.ACTIVO, new ArrayList<>());

		Habilidad habilidad = new Habilidad("Placaje", Tipo.NORMAL, 10);

		Entrenador e1 = new Entrenador("Ash");
		Entrenador e2 = new Entrenador("Gary");

		Combate combate = new Combate(e1, e2);

		assertEquals(1, combate.calcularDanio(habilidad, defensor));
	}

	@Test
	void testCambioTurno() {

		Entrenador e1 = new Entrenador("Ash");
		Entrenador e2 = new Entrenador("Gary");

		Pokemon p1 = new Pokemon("Pikachu", Tipo.ELECTRICO, 100, 100, 10, Estado.ACTIVO, new ArrayList<>());

		Pokemon p2 = new Pokemon("Charmander", Tipo.FUEGO, 100, 100, 10, Estado.ACTIVO, new ArrayList<>());

		e1.anadirPokemon(p1);
		e2.anadirPokemon(p2);

		Habilidad ataque = new Habilidad("Impactrueno", Tipo.ELECTRICO, 30);

		Combate combate = new Combate(e1, e2);

		combate.realizarTurno(ataque);

		assertEquals(e2, combate.getTurnoActual());
	}

	@Test
	void testDeterminarGanador() {

		Entrenador e1 = new Entrenador("Ash");
		Entrenador e2 = new Entrenador("Gary");

		Pokemon p1 = new Pokemon("Pikachu", Tipo.ELECTRICO, 100, 100, 10, Estado.ACTIVO, new ArrayList<>());

		Pokemon p2 = new Pokemon("Charmander", Tipo.FUEGO, 10, 10, 0, Estado.ACTIVO, new ArrayList<>());

		e1.anadirPokemon(p1);
		e2.anadirPokemon(p2);

		Habilidad ataque = new Habilidad("Impactrueno", Tipo.ELECTRICO, 100);

		Combate combate = new Combate(e1, e2);

		combate.realizarTurno(ataque);

		assertTrue(combate.combateFinalizado());
		assertEquals(e1, combate.getGanador());
	}
}