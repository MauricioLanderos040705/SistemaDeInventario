import java.util.Scanner;

import controller.*;
import Repository.*;
import model.*;
import view.*;

public class SistemaInventario {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        VistaConsola vista = new VistaConsola(scanner);

        RepositorioEnMemoria<Producto> repoProductos = new RepositorioEnMemoria<>();
        RepositorioEnMemoria<Cliente> repoClientes = new RepositorioEnMemoria<>();

        ControladorProducto cp = new ControladorProducto(repoProductos, scanner);
        ControladorCliente cc = new ControladorCliente(repoClientes, scanner);

        ControladorPrincipal principal =
            new ControladorPrincipal(vista, cp, cc);

        principal.iniciar();

        scanner.close();
}
}