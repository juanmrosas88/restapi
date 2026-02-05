package com.primerapi.restapi.dto;

public class DtoArbolRecurso {

    private String especie;
    private double alturaEnMetros;
    private String estadoSalud;
    private int edadAnios;
    private String ubicacion;

    public DtoArbolRecurso() {
    }

    public DtoArbolRecurso(String especie, double alturaEnMetros, String estadoSalud, int edadAnios, String ubicacion) {
        this.especie = especie;
        this.alturaEnMetros = alturaEnMetros;
        this.estadoSalud = estadoSalud;
        this.edadAnios = edadAnios;
        this.ubicacion = ubicacion;
    }

    public String getEspecie() {
        return especie;
    }

    public double getAlturaEnMetros() {
        return alturaEnMetros;
    }

    public String getEstadoSalud() {
        return estadoSalud;
    }

    public int getEdadAnios() {
        return edadAnios;
    }

    public String getUbicacion() {
        return ubicacion;
    }
}