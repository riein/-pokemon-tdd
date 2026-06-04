package com.pokemon.pokemon_tdd;

import java.util.ArrayList;
import java.util.List;

public class Entrenador {

    private String nombre;
    private List<Pokemon> equipo;
    private Pokemon pokemonActivo;
    private char rango;

    public Entrenador(String nombre) {

        if (nombre == null || nombre.trim().isEmpty())
            throw new IllegalArgumentException();

        this.nombre = nombre;
        this.equipo = new ArrayList<>(); 
        this.rango = 'Z';
    }

    public String getNombre() { return nombre; }
    public List<Pokemon> getEquipo() { return equipo; }
    public Pokemon getPokemonActivo() { return pokemonActivo; }
    public char getRango() { return rango; }

    public void anadirPokemon(Pokemon p) {

        if (p == null)
            throw new IllegalArgumentException();

        if (equipo.size() >= 6)
            throw new IllegalStateException();

        equipo.add(p);

        if (pokemonActivo == null && !p.estaDebilitado())
            pokemonActivo = p;
    }

    public void cambiarPokemonActivo(Pokemon p) {

        if (p == null || !equipo.contains(p) || p.estaDebilitado())
            throw new IllegalArgumentException();

        pokemonActivo = p;
    }

    public boolean tienePokemonDisponibles() {

        for (Pokemon p : equipo)
            if (!p.estaDebilitado())
                return true;

        return false;
    }

    public int getNumeroPokemonDebilitados() {

        int count = 0;

        for (Pokemon p : equipo)
            if (p.estaDebilitado())
                count++;

        return count;
    }

    public void subirRango() {
        if (rango > 'A') rango--;
    }

    public void bajarRango() {
        if (rango < 'Z') rango++;
    }
}