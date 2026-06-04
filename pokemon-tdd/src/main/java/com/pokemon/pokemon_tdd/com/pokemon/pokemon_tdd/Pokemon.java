package com.pokemon.pokemon_tdd;

import java.util.List;

public class Pokemon {

    private String nombre;
    private Tipo tipo;
    private int vidaMaxima;
    private int vidaActual;
    private int defensa;
    private Estado estado;
    private List<Habilidad> habilidades;

    public Pokemon(String nombre, Tipo tipo, int vidaMaxima, int vidaActual,
                   int defensa, Estado estado, List<Habilidad> habilidades) {

        if (nombre == null || nombre.trim().isEmpty())
            throw new IllegalArgumentException("Nombre inválido");

        if (tipo == null)
            throw new IllegalArgumentException("Tipo inválido");

        if (vidaMaxima <= 0)
            throw new IllegalArgumentException("La vida máxima debe ser mayor que 0");

        if (vidaActual < 0 || vidaActual > vidaMaxima)
            throw new IllegalArgumentException("Vida actual inválida");

        if (defensa < 0)
            throw new IllegalArgumentException("Defensa inválida");

        if (estado == null)
            throw new IllegalArgumentException("Estado inválido");

        if (habilidades == null)
            throw new IllegalArgumentException("La lista de habilidades no puede ser null");

        if (habilidades.size() > 4)
            throw new IllegalArgumentException("Un Pokémon solo puede tener hasta 4 habilidades");

        // Evitar estado incoherente
        if (vidaActual == 0 && estado == Estado.ACTIVO)
            throw new IllegalArgumentException(
                    "Un Pokémon con 0 PS no puede estar ACTIVO");

        this.nombre = nombre;
        this.tipo = tipo;
        this.vidaMaxima = vidaMaxima;
        this.vidaActual = vidaActual;
        this.defensa = defensa;
        this.estado = estado;
        this.habilidades = habilidades;
    }

    // Getters

    public String getNombre() {
        return nombre;
    }

    public Tipo getTipo() {
        return tipo;
    }

    public int getVidaMaxima() {
        return vidaMaxima;
    }

    public int getVidaActual() {
        return vidaActual;
    }

    public int getDefensa() {
        return defensa;
    }

    public Estado getEstado() {
        return estado;
    }

    public List<Habilidad> getHabilidades() {
        return habilidades;
    }

    // Métodos

    public void recibirDanio(int dano) {

        if (estado == Estado.DEBILITADO)
            return;

        int danoReal = dano - defensa;

        if (danoReal < 1)
            danoReal = 1;

        vidaActual -= danoReal;

        if (vidaActual <= 0) {
            vidaActual = 0;
            estado = Estado.DEBILITADO;
        }
    }

    public void curarse() {
        vidaActual = vidaMaxima;
        estado = Estado.ACTIVO;
    }

    public boolean estaDebilitado() {
        return estado == Estado.DEBILITADO;
    }

    public void reiniciarEstado() {

        if (estado == Estado.DEBILITADO && vidaActual > 0) {
            estado = Estado.ACTIVO;
        }
    }

    @Override
    public String toString() {
        return "Pokemon [nombre=" + nombre +
               ", tipo=" + tipo +
               ", vidaActual=" + vidaActual +
               "/" + vidaMaxima +
               ", defensa=" + defensa +
               ", estado=" + estado + "]";
    }
}