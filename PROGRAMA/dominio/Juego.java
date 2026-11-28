package dominio;

/**Representa un juego. Su precio final incluye IVA.*/
public class Juego extends Contenido {
    private static final double IVA = 0.21;
    private String genero;

    /**Crea un juego pago.
     * @param nombre    nombre del juego
     * @param proveedor empresa que lo publica
     * @param pesoMb    tamaño en MB
     * @param genero    género del juego
     * @param precio    precio base*/
    public Juego(String nombre, String proveedor, double pesoMb, String genero, double precio) {
        super(nombre, proveedor, pesoMb, precio);
        this.genero = validarTexto(genero, "Sin genero");
    }

    /**Crea un juego gratuito (precio 0).
     * @param nombre    nombre del juego
     * @param proveedor empresa que lo publica
     * @param pesoMb    tamaño en MB
     * @param genero    género del juego*/
    public Juego(String nombre, String proveedor, double pesoMb, String genero) {
        this(nombre, proveedor, pesoMb, genero, 0);
    }
    /** @return el precio base más el IVA */
    @Override
    public double calcularPrecioFinal() {
        return getPrecio() * (1 + IVA);
    }
    @Override
    public String toString() {
        return "[Juego]\n" + super.toString() + "\nGenero: " + genero;
    }
}
