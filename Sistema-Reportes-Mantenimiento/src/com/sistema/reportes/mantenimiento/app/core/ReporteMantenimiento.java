package com.sistema.reportes.mantenimiento.app.core;

import java.io.Serializable;

public class ReporteMantenimiento implements Serializable  {

    private static final long serialVersionUID = 1L;

    private int id;
    private String tecnico;
    private String fecha;
    private String descripcion;
    private String solucion;
    private double costo;

    public ReporteMantenimiento(int id, String tecnico, String fecha, String descripcion,
                          String solucion, double costo) {

        if (costo < 0) {
            throw new IllegalArgumentException("El costo no puede ser negativo.");
        }

        this.id = id;
        this.tecnico = tecnico;
        this.fecha = fecha;
        this.descripcion = descripcion;
        this.solucion = solucion;
        this.costo = costo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTecnico() {
        return tecnico;
    }

    public void setTecnico(String tecnico) {
        this.tecnico = tecnico;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getSolucion() {
        return solucion;
    }

    public void setSolucion(String solucion) {
        this.solucion = solucion;
    }

    public double getCosto() {
        return costo;
    }

    public void setCosto(double costo) {
        if (costo < 0) {
            throw new IllegalArgumentException("El costo no puede ser negativo.");
        }
        this.costo = costo;
    }

    @Override
    public String toString() {

        return "ID: " + id +
                "\nNombre del técnico: " + tecnico +
                "\nFecha: " + fecha +
                "\nDescripción del problema: " + descripcion +
                "\nSolución aplicada: " + solucion +
                "\nCosto estimado: $" +
                String.format("%.2f", costo) +
                "\n------------------------------------";
    }
}
