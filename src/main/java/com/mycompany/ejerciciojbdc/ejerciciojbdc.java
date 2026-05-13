/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejerciciojbdc;

/**
 *
 * @author USUARIO
 */
import controlador.ControladorCancha;
import modelo.CanchaDAO;
import vista.VistaCancha;

public class ejerciciojbdc {

    public static void main(String[] args) {
        System.out.println("jdbc");
        // 1. Instanciar la Vista
        VistaCancha vista = new VistaCancha();

        // 2. Instanciar el DAO (Modelo)
        CanchaDAO dao = new CanchaDAO();

        // 3. Instanciar el Controlador pasándole la vista y el DAO
        ControladorCancha controlador = new ControladorCancha(vista, dao);

        int opcion;
        do {
            opcion = vista.mostrarMenu();

            switch (opcion) {
                case 1:
                    controlador.registrarNuevaCancha();
                    break;

                case 2:
                    controlador.mostrarCanchas();
                    break;

                case 3:
                    controlador.actualizarCancha();
                    break;

                case 4:
                    System.out.println("Saliendo...");
                    break;
            }
        } while (opcion != 4);
    }
}
