package com.sistema.reportes.mantenimiento.app.core;

import java.io.Serializable;

/**
 * Representa un reporte de mantenimiento realizado por un técnico.
 *
 * <p>Contiene los datos identificativos del reporte, la información del
 * problema y su solución, además del costo estimado. La clase es
 * serializable para permitir su almacenamiento en archivos binarios.</p>
 *
 */
public class ReporteMantenimiento implements Serializable  {

    private static final long serialVersionUID = 1L;

    /**
     * Identificador único del reporte.
     */
    private int id;

    /**
     * Nombre del técnico responsable del mantenimiento.
     */
    private String tecnico;

    /**
     * Fecha en la que se realizó el mantenimiento.
     */
    private String fecha;

    /**
     * Descripción detallada del problema detectado.
     */
    private String descripcion;

    /**
     * Solución aplicada al problema.
     */
    private String solucion;

    /**
     * Costo estimado del mantenimiento.
     */
    private double costo;

    /**
     * Crea un reporte de mantenimiento con toda su información.
     *
     * lanza un IllegalArgumentException si el costo es negativo
     */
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

    /**
     * Obtiene el identificador del reporte.
     *
     */
    public int getId() {
        return id;
    }

    /**
     * Modifica el identificador del reporte.
     *
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Obtiene el nombre del técnico responsable.
     *
     */
    public String getTecnico() {
        return tecnico;
    }

    /**
     * Modifica el nombre del técnico responsable.
     *
     */
    public void setTecnico(String tecnico) {
        this.tecnico = tecnico;
    }

    /**
     * Obtiene la fecha del mantenimiento.
     *
     * @return fecha registrada
     */
    public String getFecha() {
        return fecha;
    }

    /**
     * Modifica la fecha del mantenimiento.
     *
     */
    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    /**
     * Obtiene la descripción del problema.
     *
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * Modifica la descripción del problema.
     *
     */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     * Obtiene la solución aplicada.
     *
     */
    public String getSolucion() {
        return solucion;
    }

    /**
     * Modifica la solución aplicada.
     *
     */
    public void setSolucion(String solucion) {
        this.solucion = solucion;
    }

    /**
     * Obtiene el costo estimado del mantenimiento.
     *
     */
    public double getCosto() {
        return costo;
    }

    /**
     * Modifica el costo estimado del mantenimiento.
     *
     * Lanza IllegalArgumentException si el costo es negativo
     */
    public void setCosto(double costo) {
        if (costo < 0) {
            throw new IllegalArgumentException("El costo no puede ser negativo.");
        }
        this.costo = costo;
    }

    /**
     * Devuelve una representación legible de todos los datos del reporte.
     *
     */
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
