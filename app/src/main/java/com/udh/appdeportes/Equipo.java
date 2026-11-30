package com.udh.appdeportes;

import java.util.ArrayList;

public class Equipo {

    private int idEquipo;
    private String nombre;
    private String categoria;
    private String entrenador;
    private ArrayList<Participante> participantes = new ArrayList<>();

    public static ArrayList<Equipo> listaEquipos = new ArrayList<>();

    public Equipo(int idEquipo, String nombre, String categoria, String entrenador) {
        this.idEquipo = idEquipo;
        this.nombre = nombre;
        this.categoria = categoria;
        this.entrenador = entrenador;
    }

    public int getIdEquipo() {
        return idEquipo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getEntrenador() {
        return entrenador;
    }

    public ArrayList<Participante> getParticipantes() {
        return participantes;
    }

    public void agregarParticipante(Participante participante) {
        participantes.add(participante);
    }
}