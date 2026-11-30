package com.udh.appdeportes;

import java.util.ArrayList;

public class Participante {

    private int idParticipante;
    private String nombres;
    private String apellidos;
    private String correo;
    private String telefono;

    public static ArrayList<Participante> listaParticipantes = new ArrayList<>();

    public Participante(int idParticipante, String nombres, String apellidos, String correo, String telefono) {
        this.idParticipante = idParticipante;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.correo = correo;
        this.telefono = telefono;
    }

    public int getIdParticipante() {
        return idParticipante;
    }

    public String getNombres() {
        return nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public String getCorreo() {
        return correo;
    }

    public String getTelefono() {
        return telefono;
    }
}