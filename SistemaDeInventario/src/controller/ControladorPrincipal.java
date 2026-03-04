package controller;

import view.VistaConsola;

public class ControladorPrincipal {

    private VistaConsola vista;
    private ControladorProducto controladorProducto;
    private ControladorCliente controladorCliente;

    public ControladorPrincipal(VistaConsola vista,
                                 ControladorProducto cp,
                                 ControladorCliente cc) {
        this.vista = vista;
        this.controladorProducto = cp;
        this.controladorCliente = cc;
    }

    public void iniciar() {

        int opcion;

        do {
            opcion = vista.mostrarMenuPrincipal();

            switch (opcion) {
                case 1:
                    controladorProducto.menu();
                    break;
                case 2:
                    controladorCliente.menu();
                    break;
            }

        } while (opcion != 3);

        System.out.println("Sistema finalizado.");
    }
}