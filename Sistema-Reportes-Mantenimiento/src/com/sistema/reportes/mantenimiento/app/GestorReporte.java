package com.sistema.reportes.mantenimiento.app;

import com.sistema.reportes.mantenimiento.app.core.ReporteMantenimiento;

import java.io.*;
import java.util.Scanner;

public class GestorReporte {

    private static final int MAX_REPORTES = 10;
    private static ReporteMantenimiento[] reportes = new ReporteMantenimiento[MAX_REPORTES];
    private static int contador = 0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            menuSistema();
            opcion = opcionMenu(sc);
        } while (opcion != 6);
        sc.close();
    }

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

    public static boolean existeId(int id) {
        for (int i = 0; i < contador; i++) {
            if (reportes[i].getId() == id) {
                return true;
            }
        }
        return false;
    }

    public static void guardarBinario(String archivo) {

        if (contador == 0) {
            System.out.println("No hay reportes para guardar.");
            return;
        }

        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(archivo))) {

            out.writeInt(contador);
            for (int i = 0; i < contador; i++) {
                out.writeObject(reportes[i]);
            }

            System.out.println("Reportes guardados correctamente.");

        } catch (IOException e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }

    public static void leerBinario(String archivo) {

        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(archivo))) {

            contador = in.readInt();

            for (int i = 0; i < contador; i++) {
                reportes[i] = (ReporteMantenimiento) in.readObject();
            }

            System.out.println("Reportes cargados correctamente.");

        } catch (FileNotFoundException e) {
            System.out.println("El archivo no existe.");

        } catch (IOException e) {
            System.out.println("Error de lectura: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            System.out.println("Error de clase: " + e.getMessage());
        }
    }

    public static void exportarTexto(String archivo) {

        if (contador == 0) {
            System.out.println("No existen reportes para exportar.");
            return;
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(archivo))) {

            writer.write("REPORTE GENERAL DE MANTENIMIENTO");
            writer.newLine();
            writer.write("=================================");
            writer.newLine();
            writer.newLine();

            for (int i = 0; i < contador; i++) {
                writer.write(reportes[i].toString());
                writer.newLine();
            }
            System.out.println("Archivo de texto generado correctamente.");
        } catch (IOException e) {
            System.out.println("Error al exportar: " + e.getMessage());
        }
    }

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
