package com.pokemon.pokemon_tdd;

public class Combate {

	private Entrenador entrenador1;
	private Entrenador entrenador2;
	private Entrenador turnoActual;
	private Entrenador ganador;

	public Combate(Entrenador entrenador1, Entrenador entrenador2) {

		if (entrenador1 == null || entrenador2 == null) {
			throw new IllegalArgumentException();
		}

		this.entrenador1 = entrenador1;
		this.entrenador2 = entrenador2;
		this.turnoActual = entrenador1;
	}

	public Entrenador getEntrenador1() {
		return entrenador1;
	}

	public Entrenador getEntrenador2() {
		return entrenador2;
	}

	public Entrenador getTurnoActual() {
		return turnoActual;
	}

	public Entrenador getGanador() {
		return ganador;
	}

	public int calcularDanio(Habilidad habilidad, Pokemon defensor) {

		int danio = habilidad.getPotencia() - defensor.getDefensa();

		if (danio < 1) {
			danio = 1;
		}

		return danio;
	}

	public void realizarTurno(Habilidad habilidad) {

		Entrenador atacante = turnoActual == entrenador1 ? entrenador1 : entrenador2;

		Entrenador defensor = turnoActual == entrenador1 ? entrenador2 : entrenador1;

		Pokemon pokemonAtacante = atacante.getPokemonActivo();
		Pokemon pokemonDefensor = defensor.getPokemonActivo();

		int danio = calcularDanio(habilidad, pokemonDefensor);

		pokemonDefensor.recibirDanio(danio + pokemonDefensor.getDefensa());

		if (!defensor.tienePokemonDisponibles()) {
			ganador = atacante;
		}

		cambiarTurno();
	}

	private void cambiarTurno() {

		if (turnoActual == entrenador1) {
			turnoActual = entrenador2;
		} else {
			turnoActual = entrenador1;
		}
	}

	public boolean combateFinalizado() {
		return ganador != null;
	}
}