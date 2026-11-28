package dominio;

/**Representa una banda sonora. Su precio final suma un monto por cada canción.*/
public class BandaSonora extends Contenido {
    private static final double PRECIO_POR_CANCION = 10;
    private static final int MINIMO_CANCIONES = 1;
    private int cantidadCanciones;

    /**Crea una banda sonora. Si la cantidad de canciones es menor a 1, se guarda 1.
     * @param nombre            nombre del álbum
     * @param proveedor         empresa que lo publica
     * @param pesoMb            tamaño en MB
     * @param precio            precio base
     * @param cantidadCanciones cantidad de canciones */
    public BandaSonora(String nombre, String proveedor, double pesoMb, double precio, int cantidadCanciones) {
        super(nombre, proveedor, pesoMb, precio);
        this.cantidadCanciones = Math.max(cantidadCanciones, MINIMO_CANCIONES);
    }

    /** @return el precio base más el valor de cada canción */
    @Override
    public double calcularPrecioFinal() {
        return getPrecio() + cantidadCanciones * PRECIO_POR_CANCION;
    }

    @Override
    public String toString() {
        return "[Banda sonora]\n" + super.toString() + "\nCantidad de canciones: " + cantidadCanciones;
    }
}
