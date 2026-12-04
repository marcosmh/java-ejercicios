package com.sistema.registro.vacunacion.app.core;

import java.io.Serializable;

/**
 * Representa la información de una persona registrada para vacunación.
 * Esta clase puede convertirse en un objeto serializable y almacenarse en un archivo.
 */
public class RegistroVacunacion implements Serializable {

    /** Identificador de versión utilizado durante la serialización. */
    private static final long serialVersionUID = 1L;

    /** CURP de la persona vacunada. */
    private String curp;
    /** Nombre completo de la persona vacunada. */
    private String nombreCompleto;
    /** Edad de la persona vacunada. */
    private int edad;
    /** Nombre o tipo de vacuna aplicada. */
    private String tipoVacuna;

    /** Crea un registro vacío. */
    public RegistroVacunacion() {
    }

    /**
     * Crea un registro con toda la información de vacunación.
     *
     */
    public RegistroVacunacion(String curp, String nombreCompleto,
                              int edad, String tipoVacuna) {
        this.curp = curp;
        this.nombreCompleto = nombreCompleto;
        this.edad = edad;
        this.tipoVacuna = tipoVacuna;
    }

    /**
     * Obtiene la CURP registrada.
     *
     */
    public String getCurp() {
        return curp;
    }

    /**
     * Actualiza la CURP registrada.
     *
     */
    public void setCurp(String curp) {
        this.curp = curp;
    }

    /**
     * Obtiene el nombre completo registrado.
     *
     */
    public String getNombreCompleto() {
        return nombreCompleto;
    }

    /**
     * Actualiza el nombre completo registrado.
     *
     */
    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    /**
     * Obtiene la edad registrada.
     *
     */
    public int getEdad() {
        return edad;
    }

    /**
     * Actualiza la edad registrada.
     *
     */
    public void setEdad(int edad) {
        this.edad = edad;
    }

    /**
     * Obtiene el tipo de vacuna registrado.
     *
     */
    public String getTipoVacuna() {
        return tipoVacuna;
    }

    /**
     * Actualiza el tipo de vacuna registrado.
     *
     */
    public void setTipoVacuna(String tipoVacuna) {
        this.tipoVacuna = tipoVacuna;
    }

    /**
     * Convierte el registro en texto para mostrarlo en consola o en un reporte.
     *
     */
    @Override
    public String toString() {
        return "\nCURP: " + curp +
                "\nNombre: " + nombreCompleto +
                "\nEdad: " + edad +
                "\nVacuna: " + tipoVacuna +
                "\n---------------------------";
    }
}
