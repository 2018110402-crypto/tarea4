package com.udh.appdeportes;

import java.util.ArrayList;

public class Resultado {

    private int idResultado;
    private int puntuacionLocal;
    private int puntuacionVisitante;
    private Partido partido;

    public static ArrayList<Resultado> listaResultados = new ArrayList<>();

    public Resultado(int idResultado, int puntuacionLocal, int puntuacionVisitante, Partido partido) {
        this.idResultado = idResultado;
        this.puntuacionLocal = puntuacionLocal;
        this.puntuacionVisitante = puntuacionVisitante;
        this.partido = partido;
    }

    public int getIdResultado() {
        return idResultado;
    }

    public int getPuntuacionLocal() {
        return puntuacionLocal;
    }

    public int getPuntuacionVisitante() {
        return puntuacionVisitante;
    }

    public Partido getPartido() {
        return partido;
    }
}