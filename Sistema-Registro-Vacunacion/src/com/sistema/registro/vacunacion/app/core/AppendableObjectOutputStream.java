package com.sistema.registro.vacunacion.app.core;

import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.OutputStream;

/**
 * Permite agregar objetos serializados a un archivo sin escribir una cabecera nueva.
 */
public class AppendableObjectOutputStream extends ObjectOutputStream {

    /**
     * Crea el flujo de salida de objetos sobre el flujo de salida indicado.
     *
     * @param out flujo de salida donde se escribiran los objetos
     * @throws IOException si ocurre un error al iniciar el flujo
     */
    public AppendableObjectOutputStream(OutputStream out) throws IOException {
        super(out);
    }

    /**
     * Omite la escritura de la cabecera del flujo para continuar una secuencia existente.
     *
     * @throws IOException si ocurre un error al reiniciar el estado del flujo
     */
    @Override
    protected void writeStreamHeader() throws IOException {
        reset();
    }




}
