package gestion;
import dominio.Contenido;

/**Registra una compra: qué contenido se compró y cuánto se pagó en ese momento.*/
public class Compra {
    private static int contadorCompras = 0;
    private final int numero;
    private final Contenido contenido;
    private final double precioPagado;

    /**Crea el registro de una compra y le asigna un número correlativo.
     * @param contenido    contenido comprado
     * @param precioPagado precio final pagado*/
    public Compra(Contenido contenido, double precioPagado) {
        contadorCompras++;
        this.numero = contadorCompras;
        this.contenido = contenido;
        this.precioPagado = precioPagado;
    }

    /** @return el precio que se pagó */
    public double getPrecioPagado() {
        return precioPagado;
    }

    @Override
    public String toString() {
        return "Compra #" + numero + ": " + contenido.getNombre() + " - $" + String.format("%.2f", precioPagado);
    }
}
