package SistemaInventario.Modelo;

public class ProductoPerecedero extends Producto {

    private String fechaVencimiento;

    public ProductoPerecedero(String codigo, String nombre, int cantidad, double precio, String fechaVencimiento) {
        super(codigo, nombre, cantidad, precio);
        this.fechaVencimiento = fechaVencimiento;
    }

    public String getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(String fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Fecha de vencimiento: " + fechaVencimiento);
        System.out.println("Tipo: Producto Perecedero");
    }
}