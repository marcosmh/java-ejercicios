package com.sistema.registro.vacunacion.app.core;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class AppendableObjectOutputStream extends ObjectOutputStream {

    public AppendableObjectOutputStream(OutputStream out)
            throws IOException {
        super(out);
    }

    @Override
    protected void writeStreamHeader() throws IOException {
        reset();
    }

    private static final String ARCHIVO = "vacunados.dat";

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
