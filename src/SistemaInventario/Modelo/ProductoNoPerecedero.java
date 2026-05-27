package SistemaInventario.Modelo;

public class ProductoNoPerecedero extends Producto {

    private String categoria;

    public ProductoNoPerecedero(String codigo, String nombre, int cantidad, double precio, String categoria) {
        super(codigo, nombre, cantidad, precio);
        this.categoria = categoria;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Categoría: " + categoria);
        System.out.println("Tipo: Producto No Perecedero");
    }
}