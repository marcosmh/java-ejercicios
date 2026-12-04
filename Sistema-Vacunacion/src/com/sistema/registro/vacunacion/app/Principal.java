package com.sistema.registro.vacunacion.app;

import com.sistema.registro.vacunacion.app.core.GestorVacunacion;
import com.sistema.registro.vacunacion.app.core.RegistroVacunacion;

import java.util.Scanner;

/**
 * Clase principal del sistema de registro de vacunación.
 * Presenta un menú interactivo y dirige las operaciones al gestor de vacunación.
 */
public class Principal {

    /**
     * Inicia el programa, muestra el menú y procesa las opciones hasta que
     * el usuario selecciona la opción de salir.
     *
     */
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        GestorVacunacion gestor = new GestorVacunacion();

        int opcion;

        do {
            menuSistema();
            opcion = opcionesMenu(teclado, gestor);
        } while (opcion != 6);

        teclado.close();
    }

    /**
     * Muestra en la consola las opciones disponibles del sistema.
     */
    private static void menuSistema() {
        System.out.println("=============================================");
        System.out.println("Sistema de Registro de Vacunación");
        System.out.println("=============================================");
        System.out.println("1. Registrar vacunado");
        System.out.println("2. Mostrar registros");
        System.out.println("3. Buscar por CURP");
        System.out.println("4. Exportar reporte");
        System.out.println("5. Crear respaldo");
        System.out.println("6. Salir");
        System.out.print("Opción: ");
    }

    /**
     * Lee la opción seleccionada por el usuario y ejecuta la operación
     * correspondiente del gestor de vacunación.
     *
     */
    private static int opcionesMenu(Scanner teclado, GestorVacunacion gestor) {
        int opcion;
        opcion = teclado.nextInt();
        teclado.nextLine();

        switch (opcion) {

            case 1:
                System.out.print("CURP: ");
                String curp = teclado.nextLine();

                System.out.print("Nombre completo: ");
                String nombre = teclado.nextLine();

                System.out.print("Edad: ");
                int edad = teclado.nextInt();
                teclado.nextLine();

                System.out.print("Tipo de vacuna: ");
                String vacuna = teclado.nextLine();

                RegistroVacunacion registro = new RegistroVacunacion(curp, nombre, edad, vacuna);

                gestor.registrar(registro);
                break;

            case 2:
                gestor.mostrarRegistros();
                break;
            case 3:
                System.out.print("Ingrese CURP: ");
                String buscar = teclado.nextLine();

                gestor.buscarPorCurp(buscar);
                break;
            case 4:
                gestor.exportarReporte();
                break;
            case 5:
                gestor.crearRespaldo();
                break;
            case 6:
                System.out.println("Fin del programa.");
                break;
            default:
                System.out.println("Opción inválida.");
        }
        return opcion;
    }

}
