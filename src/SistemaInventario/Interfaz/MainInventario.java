package SistemaInventario.Interfaz;

import SistemaInventario.Modelo.Producto;
import SistemaInventario.Modelo.ProductoPerecedero;
import SistemaInventario.Modelo.ProductoNoPerecedero;
import SistemaInventario.Negocio.Inventario;
import SistemaInventario.Negocio.Validador;

import java.util.Scanner;

public class MainInventario {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Inventario inventario = new Inventario();
        Validador validador = new Validador();

        int opcion = 0;

        do {
            System.out.println("\n===== SISTEMA DE INVENTARIO =====");
            System.out.println("1. Registrar producto perecedero");
            System.out.println("2. Registrar producto no perecedero");
            System.out.println("3. Listar productos");
            System.out.println("4. Buscar producto por codigo");
            System.out.println("5. Calcular valor total del inventario");
            System.out.println("6. Vender producto");
            System.out.println("7. Eliminar producto");
            System.out.println("8. Salir");
            System.out.print("Seleccione una opcion: ");

            try {
                opcion = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Error: debe ingresar un numero.");
                opcion = 0;
            }

            switch (opcion) {

                case 1:
                    System.out.println("\n--- REGISTRO DE PRODUCTO PERECEDERO ---");

                    System.out.print("Codigo: ");
                    String codigoP = sc.nextLine();

                    System.out.print("Nombre: ");
                    String nombreP = sc.nextLine();

                    System.out.print("Cantidad: ");
                    String cantidadTextoP = sc.nextLine();

                    System.out.print("Precio: ");
                    String precioTextoP = sc.nextLine();

                    System.out.print("Fecha de vencimiento: ");
                    String fechaVencimiento = sc.nextLine();

                    if (!validador.validarTexto(codigoP) ||
                            !validador.validarTexto(nombreP) ||
                            !validador.validarTexto(cantidadTextoP) ||
                            !validador.validarTexto(precioTextoP) ||
                            !validador.validarTexto(fechaVencimiento)) {

                        System.out.println("Error: existen campos vacios.");

                    } else {
                        try {
                            int cantidadP = Integer.parseInt(cantidadTextoP);
                            double precioP = Double.parseDouble(precioTextoP);

                            if (!validador.validarCantidad(cantidadP) || !validador.validarPrecio(precioP)) {
                                System.out.println("Error: la cantidad y el precio deben ser mayores a cero.");
                            } else {
                                ProductoPerecedero productoPerecedero = new ProductoPerecedero(
                                        codigoP,
                                        nombreP,
                                        cantidadP,
                                        precioP,
                                        fechaVencimiento
                                );

                                inventario.agregarProducto(productoPerecedero);
                                System.out.println("Producto perecedero registrado correctamente.");
                            }

                        } catch (NumberFormatException e) {
                            System.out.println("Error: cantidad o precio tienen formato incorrecto.");
                        }
                    }

                    break;

                case 2:
                    System.out.println("\n--- REGISTRO DE PRODUCTO NO PERECEDERO ---");

                    System.out.print("Codigo: ");
                    String codigoNP = sc.nextLine();

                    System.out.print("Nombre: ");
                    String nombreNP = sc.nextLine();

                    System.out.print("Cantidad: ");
                    String cantidadTextoNP = sc.nextLine();

                    System.out.print("Precio: ");
                    String precioTextoNP = sc.nextLine();

                    System.out.print("Categoria: ");
                    String categoria = sc.nextLine();

                    if (!validador.validarTexto(codigoNP) ||
                            !validador.validarTexto(nombreNP) ||
                            !validador.validarTexto(cantidadTextoNP) ||
                            !validador.validarTexto(precioTextoNP) ||
                            !validador.validarTexto(categoria)) {

                        System.out.println("Error: existen campos vacios.");

                    } else {
                        try {
                            int cantidadNP = Integer.parseInt(cantidadTextoNP);
                            double precioNP = Double.parseDouble(precioTextoNP);

                            if (!validador.validarCantidad(cantidadNP) || !validador.validarPrecio(precioNP)) {
                                System.out.println("Error: la cantidad y el precio deben ser mayores a cero.");
                            } else {
                                ProductoNoPerecedero productoNoPerecedero = new ProductoNoPerecedero(
                                        codigoNP,
                                        nombreNP,
                                        cantidadNP,
                                        precioNP,
                                        categoria
                                );

                                inventario.agregarProducto(productoNoPerecedero);
                                System.out.println("Producto no perecedero registrado correctamente.");
                            }

                        } catch (NumberFormatException e) {
                            System.out.println("Error: cantidad o precio tienen formato incorrecto.");
                        }
                    }

                    break;

                case 3:
                    System.out.println("\n--- LISTA DE PRODUCTOS ---");
                    inventario.listarProductos();
                    break;

                case 4:
                    System.out.println("\n--- BUSCAR PRODUCTO ---");
                    System.out.print("Ingrese el codigo del producto: ");
                    String codigoBuscar = sc.nextLine();

                    Producto productoEncontrado = inventario.buscarProducto(codigoBuscar);

                    if (productoEncontrado != null) {
                        System.out.println("Producto encontrado:");
                        productoEncontrado.mostrarInformacion();
                    } else {
                        System.out.println("Producto no encontrado.");
                    }

                    break;

                case 5:
                    System.out.println("\n--- VALOR TOTAL DEL INVENTARIO ---");
                    System.out.println("Valor total: $" + inventario.calcularValorTotal());
                    break;

                case 6:
                    System.out.println("\n--- VENDER PRODUCTO ---");

                    System.out.print("Ingrese el codigo del producto: ");
                    String codigoVenta = sc.nextLine();

                    System.out.print("Ingrese la cantidad a vender: ");
                    String cantidadVentaTexto = sc.nextLine();

                    if (!validador.validarTexto(codigoVenta) ||
                            !validador.validarTexto(cantidadVentaTexto)) {

                        System.out.println("Error: existen campos vacios.");

                    } else {
                        try {
                            int cantidadVenta = Integer.parseInt(cantidadVentaTexto);
                            inventario.venderProducto(codigoVenta, cantidadVenta);

                        } catch (NumberFormatException e) {
                            System.out.println("Error: la cantidad debe ser un numero entero.");
                        }
                    }

                    break;

                case 7:
                    System.out.println("\n--- ELIMINAR PRODUCTO ---");

                    System.out.print("Ingrese el codigo del producto a eliminar: ");
                    String codigoEliminar = sc.nextLine();

                    if (!validador.validarTexto(codigoEliminar)) {
                        System.out.println("Error: el codigo no puede estar vacio.");
                    } else {
                        inventario.eliminarProducto(codigoEliminar);
                    }

                    break;

                case 8:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    if (opcion != 0) {
                        System.out.println("Opcion incorrecta.");
                    }
                    break;
            }

        } while (opcion != 8);

        sc.close();
    }
}