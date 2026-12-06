package com.sistema.registro.vacunacion.app.core;

import com.sistema.registro.vacunacion.app.exceptions.DatosInvalidosException;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Gestiona el registro, consulta, exportacion y respaldo de vacunaciones.
 */
public class GestorVacunacion {

    private static final String ARCHIVO = "vacunados.dat";

    /**
     * Valida y registra una vacunacion si la CURP no esta registrada.
     *
     * @param registro datos de la vacunacion que se desea registrar
     */
    public void registrar(RegistroVacunacion registro) {

        try {

            validarRegistro(registro);

            if (existeCurp(registro.getCurp())) {
                throw new DatosInvalidosException("La CURP ya existe");
            }

            guardarRegistro(registro);

        } catch (DatosInvalidosException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /**
     * Verifica que el registro contenga los datos obligatorios.
     *
     * @param r registro que se debe validar
     * @throws DatosInvalidosException si falta algun dato obligatorio o es invalido
     */
    private void validarRegistro(RegistroVacunacion r) throws DatosInvalidosException {

        if (r.getCurp() == null || r.getCurp().trim().isEmpty()) {
            throw new DatosInvalidosException("La CURP es obligatoria");
        }

        if (r.getNombreCompleto() == null || r.getNombreCompleto().trim().isEmpty()) {
            throw new DatosInvalidosException("El nombre es obligatorio");
        }

        if (r.getEdad() <= 0) {
            throw new DatosInvalidosException("Edad inválida");
        }

        if (r.getTipoVacuna() == null || r.getTipoVacuna().trim().isEmpty()) {
            throw new DatosInvalidosException("Indique una vacuna");
        }
    }

    /**
     * Guarda un registro en el archivo de vacunados.
     *
     * @param registro datos de la vacunacion que se almacenaran
     */
    public void guardarRegistro(RegistroVacunacion registro) {
        File archivo = new File(ARCHIVO);
        try {
            if (!archivo.exists()) {
                try (ObjectOutputStream salida = new ObjectOutputStream(new FileOutputStream(archivo))) {
                    salida.writeObject(registro);
                }

            } else {

                try (AppendableObjectOutputStream salida =
                             new AppendableObjectOutputStream(new FileOutputStream(archivo, true))) {

                    salida.writeObject(registro);
                }
            }

            System.out.println("Registro guardado correctamente.");

        } catch (IOException e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }

    /**
     * Muestra por consola todos los registros almacenados.
     */
    public void mostrarRegistros() {

        File archivo = new File(ARCHIVO);

        if (!archivo.exists()) {
            System.out.println("No existen registros.");
            return;
        }

        try (ObjectInputStream entrada = new ObjectInputStream(new FileInputStream(archivo))) {

            System.out.println("\n===== REGISTROS =====");

            while (true) {

                RegistroVacunacion r = (RegistroVacunacion) entrada.readObject();
                System.out.println(r);
            }

        } catch (EOFException e) {
            System.out.println("\nFin de registros.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /**
     * Comprueba si una CURP ya existe en el archivo.
     *
     * @param curp CURP que se desea buscar
     * @return true si la CURP existe; false en caso contrario
     */
    private boolean existeCurp(String curp) {

        File archivo = new File(ARCHIVO);

        if (!archivo.exists()) {
            return false;
        }

        try (ObjectInputStream entrada = new ObjectInputStream(new FileInputStream(archivo))) {

            while (true) {
                RegistroVacunacion r = (RegistroVacunacion) entrada.readObject();
                if (r.getCurp().equalsIgnoreCase(curp)) {
                    return true;
                }
            }

        } catch (EOFException e) {
            return false;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Busca un registro por CURP y lo muestra por consola.
     *
     * @param curp CURP del registro que se desea encontrar
     */
    public void buscarPorCurp(
            String curp) {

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
                    System.out.println("\nRegistro encontrado\n");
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
     * Exporta todos los registros a un archivo de texto llamado reporte.txt.
     */
    public void exportarReporte() {

        File archivo = new File(ARCHIVO);

        if (!archivo.exists()) {
            System.out.println("No existen registros.");
            return;
        }

        try ( ObjectInputStream entrada = new ObjectInputStream(new FileInputStream(archivo));
              PrintWriter writer = new PrintWriter(new BufferedWriter(new FileWriter("reporte.txt"))) ) {

            writer.println("=================================");
            writer.println("REPORTE DE VACUNACION");
            writer.println("=================================");

            writer.println();

            while (true) {
                RegistroVacunacion r = (RegistroVacunacion) entrada.readObject();
                writer.println(r);
            }
        } catch (EOFException e) {
            System.out.println("Reporte exportado.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /**
     * Crea una copia de respaldo del archivo con la fecha actual.
     */
    public void crearRespaldo() {

        try {

            File archivo = new File(ARCHIVO);

            if (!archivo.exists()) {
                System.out.println("No existe archivo para respaldar");
                return;
            }

            String fecha = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
            String nombreRespaldo = "respaldo_vacunados_" + fecha + ".dat";

            Files.copy(
                    archivo.toPath(),
                    new File(nombreRespaldo).toPath(),
                    StandardCopyOption.REPLACE_EXISTING
            );

            System.out.println("Respaldo generado: " + nombreRespaldo);

        } catch (IOException e) {
            System.out.println("Error al respaldar: " + e.getMessage());
        }
    }
}
