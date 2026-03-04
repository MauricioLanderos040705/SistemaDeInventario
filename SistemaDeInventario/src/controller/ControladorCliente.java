 package controller;

import model.Cliente;
import Repository.RepositorioEnMemoria;
import java.util.Scanner;

public class ControladorCliente {

    private RepositorioEnMemoria<Cliente> repositorio;
    private Scanner scanner;
    private int contadorId = 1;

    public ControladorCliente(RepositorioEnMemoria<Cliente> repositorio, Scanner scanner) {
        this.repositorio = repositorio;
        this.scanner = scanner;
    }

    public void menu() {

        int opcion;

        do {
            System.out.println("\n--- CLIENTES ---");
            System.out.println("1. Agregar");
            System.out.println("2. Listar");
            System.out.println("3. Eliminar");
            System.out.println("4. Volver");
            System.out.print("Opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    agregar();
                    break;
                case 2:
                    listar();
                    break;
                case 3:
                    eliminar();
                    break;
            }

        } while (opcion != 4);
    }

    private void agregar() {
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        Cliente c = new Cliente(contadorId++, nombre, email);
        repositorio.agregar(c);

        System.out.println("Cliente agregado.");
    }

    private void listar() {
        for (Cliente c : repositorio.obtenerTodos()) {
            System.out.println(c);
        }
    }

    private void eliminar() {
        listar();
        System.out.print("Índice a eliminar: ");
        int indice = scanner.nextInt();
        scanner.nextLine();

        repositorio.eliminar(indice);
        System.out.println("Cliente eliminado.");
    }
}