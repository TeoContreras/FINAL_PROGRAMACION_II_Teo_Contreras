package dominio;

/**Representa un programa. Su precio final incluye el costo fijo de la licencia.*/
public class Software extends Contenido {
    private static final double LICENCIA = 1000;
    private String categoria;

    /**
     * Crea un software.
     * @param nombre    nombre del programa
     * @param proveedor empresa que lo publica
     * @param pesoMb    tamaño en MB
     * @param precio    precio base
     * @param categoria categoría (edición, ofimática, etc.)*/
    public Software(String nombre, String proveedor, double pesoMb, double precio, String categoria) {
        super(nombre, proveedor, pesoMb, precio);
        this.categoria = validarTexto(categoria, "Sin categoria");
    }

    /** @return el precio base más la licencia */
    @Override
    public double calcularPrecioFinal() {
        return getPrecio() + LICENCIA;
    }

    @Override
    public String toString() {
        return "[Software]\n" + super.toString() + "\nCategoria: " + categoria;
    }
}
