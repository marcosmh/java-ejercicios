package com.sistema.registro.vacunacion.app.core;

import java.io.Serializable;

/**
 * Representa los datos de una vacunacion registrados en el sistema.
 */
public class RegistroVacunacion implements Serializable {

    private static final long serialVersionUID = 1L;

    private String curp;
    private String nombreCompleto;
    private int edad;
    private String tipoVacuna;

    /**
     * Crea un registro vacio.
     */
    public RegistroVacunacion() {

    }

    /**
     * Crea un registro con todos sus datos.
     *
     */
    public RegistroVacunacion(String curp, String nombreCompleto, int edad, String tipoVacuna) {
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
     * Establece la CURP registrada.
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
     * Establece el nombre completo registrado.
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
     * Establece la edad registrada.
     *
     */
    public void setEdad(int edad) {
        this.edad = edad;
    }

    /**
     * Obtiene el tipo de vacuna registrada.
     *
     */
    public String getTipoVacuna() {
        return tipoVacuna;
    }

    /**
     * Establece el tipo de vacuna registrada.
     *
     */
    public void setTipoVacuna(String tipoVacuna) {
        this.tipoVacuna = tipoVacuna;
    }

    /**
     * Devuelve una representacion legible de los datos del registro.
     *
     */
    @Override
    public String toString() {

        return "CURP: " + curp +
                "\nNombre: " + nombreCompleto +
                "\nEdad: " + edad +
                "\nVacuna: " + tipoVacuna +
                "\n--------------------------------";
    }

}
