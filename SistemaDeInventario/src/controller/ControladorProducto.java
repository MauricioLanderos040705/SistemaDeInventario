package controller;

import model.Producto;
import Repository.RepositorioEnMemoria;
import java.util.Scanner;

public class ControladorProducto {

    private RepositorioEnMemoria<Producto> repositorio;
    private Scanner scanner;

    public ControladorProducto(RepositorioEnMemoria<Producto> repositorio, Scanner scanner) {
        this.repositorio = repositorio;
        this.scanner = scanner;
    }

    public void menu() {

        int opcion;

        do {
            System.out.println("\n--- PRODUCTOS ---");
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
        System.out.print("Código: ");
        String codigo = scanner.nextLine();

        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();

        System.out.print("Precio: ");
        double precio = scanner.nextDouble();

        System.out.print("Cantidad: ");
        int cantidad = scanner.nextInt();
        scanner.nextLine();

        Producto p = new Producto(codigo, nombre, precio, cantidad);
        repositorio.agregar(p);

        System.out.println("Producto agregado.");
    }

    private void listar() {
        for (Producto p : repositorio.obtenerTodos()) {
            System.out.println(p);
        }
    }

    private void eliminar() {
        listar();
        System.out.print("Índice a eliminar: ");
        int indice = scanner.nextInt();
        scanner.nextLine();

        repositorio.eliminar(indice);
        System.out.println("Producto eliminado.");
    }
}