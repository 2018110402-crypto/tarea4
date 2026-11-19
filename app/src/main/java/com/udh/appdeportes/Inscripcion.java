
package com.udh.appdeportes;

import java.util.ArrayList;

public class Inscripcion {

    private int idInscripcion;
    private String fechaInscripcion;
    private String estado;
    private Equipo equipo;
    private Torneo torneo;

    public static ArrayList<Inscripcion> listaInscripciones = new ArrayList<>();

    public Inscripcion(int idInscripcion, String fechaInscripcion, String estado, Equipo equipo, Torneo torneo) {
        this.idInscripcion = idInscripcion;
        this.fechaInscripcion = fechaInscripcion;
        this.estado = estado;
        this.equipo = equipo;
        this.torneo = torneo;
    }

    public int getIdInscripcion() {
        return idInscripcion;
    }

    public String getFechaInscripcion() {
        return fechaInscripcion;
    }

    public String getEstado() {
        return estado;
    }

    public Equipo getEquipo() {
        return equipo;
    }

    public Torneo getTorneo() {
        return torneo;
    }
}
