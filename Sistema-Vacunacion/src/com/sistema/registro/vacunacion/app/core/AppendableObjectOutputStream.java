package com.sistema.registro.vacunacion.app.core;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Permite agregar objetos de registro a un archivo de datos existente sin
 * escribir nuevamente la cabecera estándar de ObjectOutputStream.
 */
public class AppendableObjectOutputStream extends ObjectOutputStream {

    /**
     * Crea el flujo de salida y escribe una cabecera compatible con el flujo
     * de salida del archivo al que se conectará.
     *
     */
    public AppendableObjectOutputStream(OutputStream out)
            throws IOException {
        super(out);
    }

    /**
     * Omite la escritura de una cabecera nueva al abrir un flujo para continuar
     * en un archivo que ya contiene registros serializados.
     *
     */
    @Override
    protected void writeStreamHeader() throws IOException {
        reset();
    }

    /** Nombre del archivo que almacena los registros de vacunación. */
    private static final String ARCHIVO = "vacunados.dat";

    /**
     * Guarda un registro de vacunación en el archivo de datos.
     * Si el archivo no existe, lo crea con una cabecera válida; si ya existe,
     * agrega el nuevo objeto sin sobrescribir los registros anteriores.
     *
     */
    public void registrar(RegistroVacunacion registro) {

        File archivo = new File(ARCHIVO);

        try {
            if (!archivo.exists()) {
                ObjectOutputStream salida = new ObjectOutputStream(new FileOutputStream(archivo));
                salida.writeObject(registro);
                salida.close();
            } else {
                AppendableObjectOutputStream salida = new AppendableObjectOutputStream(new FileOutputStream(archivo, true));
                salida.writeObject(registro);
                salida.close();
            }
            System.out.println("Registro guardado correctamente.");
        } catch (IOException e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }

    /**
     * Lee todos los registros almacenados y los muestra en la consola.
     * Cuando se alcanza el final del archivo, la lectura termina.
     */
    public void mostrarRegistros() {
        File archivo = new File(ARCHIVO);

        if (!archivo.exists()) {
            System.out.println("No existen registros.");
            return;
        }

        try (ObjectInputStream entrada = new ObjectInputStream(new FileInputStream(archivo))) {

            while (true) {
                RegistroVacunacion r = (RegistroVacunacion) entrada.readObject();
                System.out.println(r);
            }

        } catch (EOFException e) {
            System.out.println("Fin de registros." + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /**
     * Busca un registro por CURP sin distinguir entre mayúsculas y minúsculas.
     * Muestra el registro encontrado y deja de buscar después de la primera
     * coincidencia.
     *
     */
    public void buscarPorCurp(String curp) {

        File archivo = new File(ARCHIVO);

        if (!archivo.exists()) {
            System.out.println("No existen registros.");
            return;
        }

        boolean encontrado = false;

        try (ObjectInputStream entrada = new ObjectInputStream(new FileInputStream(archivo))) {

            while (true) {
                RegistroVacunacion r = (RegistroVacunacion) entrada.readObject();

                if (r.getCurp().equalsIgnoreCase(curp)) {
                    System.out.println("\nRegistro encontrado:");
                    System.out.println(r);
                    encontrado = true;
                    break;
                }
            }

        } catch (EOFException e) {
            if (!encontrado) {
                System.out.println("CURP no encontrada.");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /**
     * Exporta todos los registros almacenados a un archivo de texto llamado
     * 
     */
    public void exportarReporte() {

        File archivo = new File(ARCHIVO);

        if (!archivo.exists()) {
            System.out.println("No existen registros.");
            return;
        }

        try (
                ObjectInputStream entrada =
                        new ObjectInputStream(
                                new FileInputStream(archivo));

                PrintWriter writer = new PrintWriter(new BufferedWriter(new FileWriter("reporte.txt")))
        ) {

            writer.println("===== REPORTE DE VACUNACIÓN =====");
            writer.println();

            while (true) {
                RegistroVacunacion r = (RegistroVacunacion) entrada.readObject();
                writer.println(r);
            }

        } catch (EOFException e) {
            System.out.println("Reporte exportado correctamente.");

        } catch (Exception e) {
            System.out.println("Error al exportar: " + e.getMessage());
        }
    }

    /**
     * Crea una copia de respaldo del archivo de vacunación.
     * El nombre incluye la fecha actual en formato {@code aaaaMMdd}.
     */
    public void crearRespaldo() {

        try {

            String fecha = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));

            String nombreRespaldo = "respaldo_vacunados_" + fecha + ".dat";

            Files.copy(
                    new File(ARCHIVO).toPath(),
                    new File(nombreRespaldo).toPath(),
                    StandardCopyOption.REPLACE_EXISTING
            );

            System.out.println("Respaldo generado: " + nombreRespaldo);

        } catch (IOException e) {
            System.out.println("Error al crear respaldo: " + e.getMessage());
        }
    }
}
