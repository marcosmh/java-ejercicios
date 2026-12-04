package com.sistema.reportes.mantenimiento.app;

import com.sistema.reportes.mantenimiento.app.core.ReporteMantenimiento;

import java.io.*;
import java.util.Scanner;

/**
 * Gestiona los reportes de mantenimiento desde un menú interactivo.
 *
 * <p>Permite agregar reportes, almacenarlos en un archivo binario,
 * recuperarlos, exportarlos como texto y mostrarlos por consola.
 * Los reportes se mantienen en memoria mientras se ejecuta el programa.</p>
 *
 */
public class GestorReporte {

    /**
     * Cantidad máxima de reportes que admite el sistema.
     */
    private static final int MAX_REPORTES = 10;

    /**
     * Arreglo que contiene los reportes registrados.
     */
    private static ReporteMantenimiento[] reportes = new ReporteMantenimiento[MAX_REPORTES];

    /**
     * Cantidad actual de reportes almacenados en el arreglo.
     */
    private static int contador = 0;

    /**
     * Inicia la aplicación y controla el ciclo principal del menú.
     *
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            menuSistema();
            opcion = opcionMenu(sc);
        } while (opcion != 6);
        sc.close();
    }

    /**
     * Lee una opción ingresada por el usuario y ejecuta la operación correspondiente.
     *
     */
    private static int opcionMenu(Scanner sc) {
        int opcion;
        try {

            opcion = Integer.parseInt(sc.nextLine());

            switch (opcion) {
                case 1:
                    agregarReporte(sc);
                    break;
                case 2:
                    guardarBinario("reportes.dat");
                    break;
                case 3:
                    leerBinario("reportes.dat");
                    break;
                case 4:
                    exportarTexto("reportes.txt");
                    break;
                case 5:
                    mostrarReportes();
                    break;
                case 6:
                    System.out.println("Programa finalizado.");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }

        } catch (NumberFormatException e) {
            opcion = 0;
            System.out.println("Debe ingresar un número válido.");
        }
        return opcion;
    }

    /**
     * Muestra en consola las opciones disponibles del sistema.
     */
    private static void menuSistema() {
        System.out.println("\n==================================");
        System.out.println(" SISTEMA DE REPORTES");
        System.out.println("==================================");
        System.out.println("1. Agregar reporte");
        System.out.println("2. Guardar en archivo binario");
        System.out.println("3. Leer desde archivo binario");
        System.out.println("4. Exportar a archivo de texto");
        System.out.println("5. Mostrar reportes");
        System.out.println("6. Salir");
        System.out.print("Seleccione una opción: ");
    }

    /**
     * Solicita por consola los datos de un nuevo reporte y lo agrega a la colección.
     *
     * <p>Comprueba que exista espacio disponible, que el identificador no esté repetido
     * y que los datos numéricos sean válidos antes de crear el reporte.</p>
     *
     */
    public static void agregarReporte(Scanner sc) {

        if (contador >= MAX_REPORTES) {
            System.out.println("Se alcanzó el límite máximo de reportes.");
            return;
        }

        try {

            System.out.print("ID: ");
            int id = Integer.parseInt(sc.nextLine());

            if (existeId(id)) {
                System.out.println("Ya existe un reporte con ese ID.");
                return;
            }

            System.out.print("Nombre del técnico: ");
            String tecnico = sc.nextLine();

            System.out.print("Fecha (dd/mm/aaaa): ");
            String fecha = sc.nextLine();

            System.out.print("Descripción del problema: ");
            String descripcion = sc.nextLine();

            System.out.print("Solución aplicada: ");
            String solucion = sc.nextLine();

            System.out.print("Costo estimado: ");
            double costo = Double.parseDouble(sc.nextLine());

            reportes[contador] = new ReporteMantenimiento(id, tecnico, fecha, descripcion, solucion, costo);

            contador++;

            System.out.println("Reporte agregado correctamente.");

        } catch (NumberFormatException e) {
            System.out.println("Error: Datos numéricos inválidos.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /**
     * Verifica si ya existe un reporte con el identificador indicado.
     *
     */
    public static boolean existeId(int id) {
        for (int i = 0; i < contador; i++) {
            if (reportes[i].getId() == id) {
                return true;
            }
        }
        return false;
    }

    /**
     * Guarda los reportes registrados en un archivo binario.
     *
     */
    public static void guardarBinario(String archivo) {

        if (contador == 0) {
            System.out.println("No hay reportes para guardar.");
            return;
        }

        /*
         * Abre el archivo en modo binario y crea el flujo de salida.
         * Los recursos se cierran automáticamente al finalizar el bloque
         * gracias a la declaración try-with-resources.
         */
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(archivo))) {

            // Guarda primero la cantidad de reportes almacenados.
            out.writeInt(contador);

            // Recorre únicamente los reportes registrados y los serializa.
            for (int i = 0; i < contador; i++) {
                out.writeObject(reportes[i]);
            }

            System.out.println("Reportes guardados correctamente.");

        } catch (IOException e) {
            // Informa si ocurre un problema al crear el archivo o escribir los datos.
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }

    /**
     * Carga los reportes almacenados desde un archivo binario.
     *
     */
    public static void leerBinario(String archivo) {

        /*
         * Abre el archivo binario y crea el flujo de entrada.
         * Los recursos se cierran automáticamente al finalizar el bloque
         * gracias a la declaración try-with-resources.
         */
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(archivo))) {

            // Recupera la cantidad de reportes que fueron guardados.
            contador = in.readInt();

            // Lee cada objeto y lo agrega nuevamente al arreglo.
            for (int i = 0; i < contador; i++) {
                reportes[i] = (ReporteMantenimiento) in.readObject();
            }

            System.out.println("Reportes cargados correctamente.");

        } catch (FileNotFoundException e) {
            // Se ejecuta cuando el archivo indicado no existe.
            System.out.println("El archivo no existe.");

        } catch (IOException e) {
            // Se ejecuta si ocurre un problema durante la lectura.
            System.out.println("Error de lectura: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            // Se ejecuta si el objeto almacenado pertenece a una clase no disponible.
            System.out.println("Error de clase: " + e.getMessage());
        }
    }

    /**
     * Exporta los reportes registrados a un archivo de texto legible.
     *
     */
    public static void exportarTexto(String archivo) {

        if (contador == 0) {
            System.out.println("No existen reportes para exportar.");
            return;
        }

        /*
         * Crea el archivo de texto y un flujo con almacenamiento en búfer.
         * El flujo se cierra automáticamente al terminar el bloque.
         */
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(archivo))) {

            // Escribe el título principal del reporte.
            writer.write("REPORTE GENERAL DE MANTENIMIENTO");
            writer.newLine();

            // Escribe la línea separadora y deja una línea en blanco.
            writer.write("=================================");
            writer.newLine();
            writer.newLine();

            // Convierte cada reporte a texto y lo escribe en el archivo.
            for (int i = 0; i < contador; i++) {
                writer.write(reportes[i].toString());
                writer.newLine();
            }

            System.out.println("Archivo de texto generado correctamente.");
        } catch (IOException e) {
            System.out.println("Error al exportar: " + e.getMessage());
        }
    }

    /**
     * Muestra por consola todos los reportes registrados actualmente.
     */
    public static void mostrarReportes() {

        if (contador == 0) {
            System.out.println("No hay reportes registrados.");
            return;
        }

        System.out.println("\n===== REPORTES REGISTRADOS =====");

        for (int i = 0; i < contador; i++) {
            System.out.println(reportes[i]);
        }
    }

}
