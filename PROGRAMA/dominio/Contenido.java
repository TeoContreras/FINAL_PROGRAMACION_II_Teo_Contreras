package dominio;
/** Representa un contenido digital que se vende en EzTeam (juego, software o banda sonora).*/
public abstract class Contenido implements Buscable {
    private String nombre;
    private String proveedor;
    private double pesoMb;
    private double precio;
    /** Crea un contenido. Los textos vacíos y los números negativos se reemplazan por valores válidos.
     * @param nombre    nombre del contenido
     * @param proveedor empresa que lo publica
     * @param pesoMb    tamaño en MB
     * @param precio    precio base */
    public Contenido(String nombre, String proveedor, double pesoMb, double precio) {
        this.nombre = validarTexto(nombre, "Sin nombre");
        this.proveedor = validarTexto(proveedor, "Sin proveedor");
        this.pesoMb = pesoMb < 0 ? 0 : pesoMb;
        this.precio = precio < 0 ? 0 : precio;
    }

    /** @return el nombre del contenido */
    @Override
    public String getNombre() {
        return nombre;
    }

    /** @return el precio base, sin recargos */
    public double getPrecio() {
        return precio;
    }
    /** Cambia el precio base si el valor es válido.
     * @param precio nuevo precio (no puede ser negativo)
     * @return true si se cambió */
    public boolean setPrecio(double precio) {
        if (precio < 0) {
            return false;
        }
        this.precio = precio;
        return true;
    }
    /** Calcula el precio que paga el usuario, según el tipo de contenido.
     * @return el precio final */
    public abstract double calcularPrecioFinal();

    /**Coincide si el texto aparece en el nombre o en el proveedor.
     * @param texto el texto buscado
     * @return true si coincide */
    @Override
    public boolean coincideCon(String texto) {
        String buscado = texto.toLowerCase();
        return nombre.toLowerCase().contains(buscado) || proveedor.toLowerCase().contains(buscado);
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre + "\nProveedor: " + proveedor + "\nPeso en MB: " + pesoMb
                + "\nPrecio base: $" + precio;
    }

    /**Devuelve el dato si es válido, o el texto por defecto si es nulo o vacío.
     * @param dato       texto a validar
     * @param porDefecto texto que se usa si el dato no es válido
     * @return un texto válido*/
    protected static String validarTexto(String dato, String porDefecto) {
        return (dato == null || dato.isBlank()) ? porDefecto : dato;
    }
}
