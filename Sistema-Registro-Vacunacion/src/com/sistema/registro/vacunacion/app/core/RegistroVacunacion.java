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
     * @param curp CURP de la persona vacunada
     * @param nombreCompleto nombre completo de la persona vacunada
     * @param edad edad de la persona vacunada
     * @param tipoVacuna vacuna aplicada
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
     * @return CURP de la persona vacunada
     */
    public String getCurp() {
        return curp;
    }

    /**
     * Establece la CURP registrada.
     *
     * @param curp CURP de la persona vacunada
     */
    public void setCurp(String curp) {
        this.curp = curp;
    }

    /**
     * Obtiene el nombre completo registrado.
     *
     * @return nombre completo de la persona vacunada
     */
    public String getNombreCompleto() {
        return nombreCompleto;
    }

    /**
     * Establece el nombre completo registrado.
     *
     * @param nombreCompleto nombre completo de la persona vacunada
     */
    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    /**
     * Obtiene la edad registrada.
     *
     * @return edad de la persona vacunada
     */
    public int getEdad() {
        return edad;
    }

    /**
     * Establece la edad registrada.
     *
     * @param edad edad de la persona vacunada
     */
    public void setEdad(int edad) {
        this.edad = edad;
    }

    /**
     * Obtiene el tipo de vacuna registrada.
     *
     * @return nombre de la vacuna aplicada
     */
    public String getTipoVacuna() {
        return tipoVacuna;
    }

    /**
     * Establece el tipo de vacuna registrada.
     *
     * @param tipoVacuna nombre de la vacuna aplicada
     */
    public void setTipoVacuna(String tipoVacuna) {
        this.tipoVacuna = tipoVacuna;
    }

    /**
     * Devuelve una representacion legible de los datos del registro.
     *
     * @return cadena con la CURP, el nombre, la edad y la vacuna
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
