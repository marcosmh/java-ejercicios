package com.sistema.registro.vacunacion.app.exceptions;

/**
 * Excepcion utilizada para indicar que los datos ingresados no son validos.
 */
public class DatosInvalidosException extends Exception {

    /**
     * Crea una excepcion con el mensaje que describe el dato invalido.
     *
     * @param mensaje mensaje descriptivo del error encontrado
     */
    public DatosInvalidosException(String mensaje) {
        super(mensaje);
    }

}
