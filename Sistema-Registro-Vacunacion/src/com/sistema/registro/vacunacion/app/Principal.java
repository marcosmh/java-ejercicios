package com.sistema.registro.vacunacion.app;

import com.sistema.registro.vacunacion.app.core.GestorVacunacion;
import com.sistema.registro.vacunacion.app.core.RegistroVacunacion;

import java.util.Scanner;

/**
 * Contiene el punto de entrada y el menu de la aplicacion de registro de vacunacion.
 */
public class Principal {

    /**
     * Inicia el sistema y procesa las opciones seleccionadas por el usuario.
     *
     * @param args argumentos de linea de comandos
     */
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        GestorVacunacion gestor = new GestorVacunacion();

        int opcion;

        do {

            opcion = menuOpciones(teclado);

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

                    RegistroVacunacion r = new RegistroVacunacion(curp, nombre, edad, vacuna);
                    gestor.registrar(r);
                    break;
                case 2:
                    gestor.mostrarRegistros();
                    break;
                case 3:
                    System.out.print("CURP a buscar: ");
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
                    System.out.println("Programa finalizado.");
                    break;
                default:
                    System.out.println("Opcion invalida.");
            }

        } while (opcion != 6);

        teclado.close();
    }

    /**
     * Muestra las opciones del menu y obtiene la seleccion del usuario.
     *
     * @param teclado lector usado para obtener la opcion
     * @return numero de opcion seleccionado
     */
    private static int menuOpciones(Scanner teclado) {
        int opcion;
        System.out.println("\n==============================");
        System.out.println(" SISTEMA DE VACUNACION");
        System.out.println("==============================");
        System.out.println("1. Registrar vacunado");
        System.out.println("2. Mostrar registros");
        System.out.println("3. Buscar por CURP");
        System.out.println("4. Exportar reporte");
        System.out.println("5. Crear respaldo");
        System.out.println("6. Salir");
        System.out.print("Opcion: ");

        opcion = teclado.nextInt();
        teclado.nextLine();
        return opcion;
    }
}
