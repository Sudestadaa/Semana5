/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

/**
 *
 * @author Luis
 */

import modelo.Inventario;
import modelo.Producto;
import java.util.Scanner;

public class MenuPrincipal {
    private Inventario inventario;
    private Scanner scanner;

    public MenuPrincipal() {
        inventario = new Inventario();
        scanner = new Scanner(System.in);
    }

    public void mostrarMenu() {
        int opcion;
        do {
            System.out.println("\nMENÚ PRINCIPAL: ");
            System.out.println("1. Agregar producto");
            System.out.println("2. Eliminar producto");
            System.out.println("3. Buscar producto por nombre");
            System.out.println("4. Listar productos");
            System.out.println("5. Generar informe");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");

            
            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                scanner.nextLine();
            } else {
                System.out.println("\nEntrada inválida. Debe ingresar un número de opción.");
                scanner.next();
                opcion = -1;
                continue;
            }

            switch(opcion) {
                case 1:
                    agregarProductoMenu();
                    break;
                case 2:
                    eliminarProductoMenu();
                    break;
                case 3:
                    buscarProductoMenu();
                    break;
                case 4:
                    listarProductosMenu();
                    break;
                case 5:
                    System.out.println(inventario.generarInforme());
                    break;
                case 6:
                    System.out.println("\nGracias por visitarnos. Hasta pronto.");
                    break;
                default:
                    System.out.println("\nOpción no válida.");
            }
        } while (opcion != 6);
    }

    // Métodos del menú
    private void agregarProductoMenu() {
        System.out.print("Código: ");
        String codigo = scanner.nextLine();
        
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        
        System.out.print("Descripción: ");
        String descripcion = scanner.nextLine();
        
        double precio = pedirDouble("Precio: ");
        int cantidad = pedirInt("Cantidad en stock: ");

        Producto producto = new Producto(codigo, nombre, descripcion, precio, cantidad);
        inventario.agregarProducto(producto);
        System.out.println("Producto agregado correctamente.");
    }

    private void eliminarProductoMenu() {
        System.out.print("Ingrese el código del producto a eliminar: ");
        String codigo = scanner.nextLine();
        if (inventario.eliminarProducto(codigo)) {
            System.out.println("Producto eliminado.");
        } else {
            System.out.println("Producto no encontrado.");
        }
    }

    private void buscarProductoMenu() {
        System.out.print("Ingrese el nombre del producto a buscar: ");
        String nombre = scanner.nextLine();
        var productos = inventario.buscarProductoPorNombre(nombre);
        if (productos.isEmpty()) {
            System.out.println("No se encontraron productos con ese nombre.");
        } else {
            for (Producto p : productos) {
                System.out.println(p.descripcionDetallada());
            }
        }
    }

    private void listarProductosMenu() {
        var productos = inventario.listarProductos();
        if (productos.isEmpty()) {
            System.out.println("Inventario vacío.");
        } else {
            for (Producto p : productos) {
                System.out.println(p.descripcionDetallada());
            }
        }
    }

    // Métodos de validación adicionales para evitar que el sistema se caiga por ingreso de datos erroneos en consola
    private double pedirDouble(String mensaje) {
        double valor = 0;
        boolean valido = false;
        while (!valido) {
            System.out.print(mensaje);
            if (scanner.hasNextDouble()) {
                valor = scanner.nextDouble();
                scanner.nextLine();
                valido = true;
            } else {
                System.out.println("Entrada inválida. Debe ingresar un número decimal.");
                scanner.next();
            }
        }
        return valor;
    }

    private int pedirInt(String mensaje) {
        int valor = 0;
        boolean valido = false;
        while (!valido) {
            System.out.print(mensaje);
            if (scanner.hasNextInt()) {
                valor = scanner.nextInt();
                scanner.nextLine();
                valido = true;
            } else {
                System.out.println("Entrada inválida. Debe ingresar un número entero.");
                scanner.next();
            }
        }
        return valor;
    }
}