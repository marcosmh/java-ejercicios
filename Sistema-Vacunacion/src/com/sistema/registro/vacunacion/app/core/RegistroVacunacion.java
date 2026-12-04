package com.sistema.registro.vacunacion.app.core;

import java.io.Serializable;

public class RegistroVacunacion implements Serializable {

    private static final long serialVersionUID = 1L;

    private String curp;
    private String nombreCompleto;
    private int edad;
    private String tipoVacuna;

    public RegistroVacunacion() {
    }

    public RegistroVacunacion(String curp, String nombreCompleto,
                              int edad, String tipoVacuna) {
        this.curp = curp;
        this.nombreCompleto = nombreCompleto;
        this.edad = edad;
        this.tipoVacuna = tipoVacuna;
    }

    public String getCurp() {
        return curp;
    }

    public void setCurp(String curp) {
        this.curp = curp;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getTipoVacuna() {
        return tipoVacuna;
    }

    public void setTipoVacuna(String tipoVacuna) {
        this.tipoVacuna = tipoVacuna;
    }

    @Override
    public String toString() {
        return "\nCURP: " + curp +
                "\nNombre: " + nombreCompleto +
                "\nEdad: " + edad +
                "\nVacuna: " + tipoVacuna +
                "\n---------------------------";
    }
}
