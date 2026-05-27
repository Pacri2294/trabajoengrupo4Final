package SistemaInventario.Negocio;

import SistemaInventario.Modelo.Producto;
import java.util.ArrayList;

public class Inventario {

    private ArrayList<Producto> productos;

    public Inventario() {
        productos = new ArrayList<>();
    }

    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }

    public void listarProductos() {
        if (productos.isEmpty()) {
            System.out.println("No hay productos registrados.");
        } else {
            for (Producto producto : productos) {
                producto.mostrarInformacion();
                System.out.println("--------------------------");
            }
        }
    }

    public Producto buscarProducto(String codigo) {
        for (Producto producto : productos) {
            if (producto.getCodigo().equalsIgnoreCase(codigo)) {
                return producto;
            }
        }
        return null;
    }

    public double calcularValorTotal() {
        double total = 0;

        for (Producto producto : productos) {
            total = total + producto.calcularSubtotal();
        }

        return total;
    }

    public boolean venderProducto(String codigo, int cantidadVendida) {
        Producto producto = buscarProducto(codigo);

        if (producto == null) {
            System.out.println("Producto no encontrado.");
            return false;
        }

        if (cantidadVendida <= 0) {
            System.out.println("La cantidad vendida debe ser mayor a cero.");
            return false;
        }

        if (cantidadVendida > producto.getCantidad()) {
            System.out.println("No hay stock suficiente para realizar la venta.");
            return false;
        }

        int nuevaCantidad = producto.getCantidad() - cantidadVendida;
        producto.setCantidad(nuevaCantidad);

        System.out.println("Venta realizada correctamente.");
        System.out.println("Stock actual: " + nuevaCantidad);

        return true;
    }

    public boolean eliminarProducto(String codigo) {
        Producto producto = buscarProducto(codigo);

        if (producto == null) {
            System.out.println("Producto no encontrado.");
            return false;
        }

        productos.remove(producto);
        System.out.println("Producto eliminado correctamente.");
        return true;
    }
}