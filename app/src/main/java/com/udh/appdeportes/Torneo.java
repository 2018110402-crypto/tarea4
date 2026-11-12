package com.udh.appdeportes;
import java.util.ArrayList;
public class Torneo {
    private String nombre;
    private String fechaInicio;
    private String fechaFin;
    private String estado;
    public static ArrayList<Torneo> listaTorneos = new ArrayList<>();
    public Torneo(String nombre, String fechaInicio, String fechaFin, String estado) {
        this.nombre = nombre;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.estado = estado;
    }
    public String getNombre() {
        return nombre;
    }
    public String getFechaInicio() {
        return fechaInicio;
    }
    public String getFechaFin() {
        return fechaFin;
    }
    public String getEstado() {
        return estado;
    }
}