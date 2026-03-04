package view;

import java.util.Scanner;

public class VistaConsola {

    private Scanner scanner;

    public VistaConsola(Scanner scanner) {
        this.scanner = scanner;
    }

    public int mostrarMenuPrincipal() {
        System.out.println("\n===== SISTEMA INVENTARIO =====");
        System.out.println("1. Gestionar Productos");
        System.out.println("2. Gestionar Clientes");
        System.out.println("3. Salir");
        System.out.print("Seleccione opción: ");
        return scanner.nextInt();
    }

    public Scanner getScanner() {
        return scanner;
    }
}