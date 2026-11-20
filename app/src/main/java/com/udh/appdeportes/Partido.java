
package com.udh.appdeportes;

import java.util.ArrayList;

public class Partido {

    private int idPartido;
    private String fecha;
    private String hora;
    private String lugar;
    private String estado;
    private Equipo equipoLocal;
    private Equipo equipoVisitante;
    private Torneo torneo;

    public static ArrayList<Partido> listaPartidos = new ArrayList<>();

    public Partido(int idPartido, String fecha, String hora, String lugar,
                   String estado, Equipo equipoLocal, Equipo equipoVisitante,
                   Torneo torneo) {

        this.idPartido = idPartido;
        this.fecha = fecha;
        this.hora = hora;
        this.lugar = lugar;
        this.estado = estado;
        this.equipoLocal = equipoLocal;
        this.equipoVisitante = equipoVisitante;
        this.torneo = torneo;
    }

    public int getIdPartido() {
        return idPartido;
    }

    public String getFecha() {
        return fecha;
    }

    public String getHora() {
        return hora;
    }

    public String getLugar() {
        return lugar;
    }

    public String getEstado() {
        return estado;
    }

    public Equipo getEquipoLocal() {
        return equipoLocal;
    }

    public Equipo getEquipoVisitante() {
        return equipoVisitante;
    }

    public Torneo getTorneo() {
        return torneo;
    }
}
