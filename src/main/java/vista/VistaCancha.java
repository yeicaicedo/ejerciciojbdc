/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

/**
 *
 * @author USUARIO
 */
import java.util.Scanner;

public class VistaCancha {

    private Scanner scanner;

    public VistaCancha() {
        scanner = new Scanner(System.in);
    }

    // MENU
    public int mostrarMenu() {

        System.out.println("\n===== MENU =====");

        System.out.println("1. Registrar cancha");

        System.out.println("2. Consultar canchas");

        System.out.println("3. Actualizar cancha");

        System.out.println("4. Salir");

        System.out.print("Seleccione una opcion: ");

        return Integer.parseInt(scanner.nextLine());
    }

    public String pedirNombre() {
        System.out.print("Ingrese el nombre de la cancha: ");
        return scanner.nextLine();
    }

    public String pedirDeporte() {
        System.out.print("Ingrese el deporte (ej. Futbol, Tenis): ");
        return scanner.nextLine();
    }

    public int pedirCapacidad() {
        System.out.print("Ingrese la capacidad (numero de jugadores): ");
        return Integer.parseInt(scanner.nextLine());
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(">>> " + mensaje);
    }

    // MENU ACTUALIZAR
    public int escogerCampoActualizar() {

        System.out.println("\n¿Que desea actualizar?");

        System.out.println("1. Nombre");

        System.out.println("2. Deporte");

        System.out.println("3. Capacidad");

        System.out.print("Seleccione una opcion: ");

        return Integer.parseInt(scanner.nextLine());
    }

    // NUEVA INFO
    public String pedirNuevoValor() {
        System.out.print("Ingrese el nuevo valor: ");
        return scanner.nextLine();
    }
}
