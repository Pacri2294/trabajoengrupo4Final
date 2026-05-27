package SistemaInventario.Negocio;

public class Validador {

    public boolean validarTexto(String texto) {
        return texto != null && !texto.trim().isEmpty();
    }

    public boolean validarCantidad(int cantidad) {
        return cantidad > 0;
    }

    public boolean validarPrecio(double precio) {
        return precio > 0;
    }
}