package gestion;
import dominio.Buscable;
import dominio.Contenido;

import java.util.ArrayList;

/**Representa a un usuario de EzTeam, con su saldo, su biblioteca y su historial de compras.*/
public class Usuario implements Buscable {
    private final String nombre;
    private double saldo;
    private Biblioteca biblioteca;
    private ArrayList<Compra> compras;

    /**Crea un usuario con saldo inicial.
     * @param nombre nombre de usuario (no se puede cambiar)
     * @param saldo  saldo inicial (si es negativo, queda en 0)*/
    public Usuario(String nombre, double saldo) {
        this.nombre = (nombre == null || nombre.isBlank()) ? "Anonimo" : nombre;
        this.saldo = saldo < 0 ? 0 : saldo;
        this.biblioteca = new Biblioteca();
        this.compras = new ArrayList<>();
    }

    /**Crea un usuario sin saldo.
     * @param nombre nombre de usuario (no se puede cambiar)*/
    public Usuario(String nombre) {
        this(nombre, 0);
    }

    /** @return el nombre de usuario */
    @Override
    public String getNombre() {
        return nombre;
    }

    /** @return el saldo disponible */
    public double getSaldo() {
        return saldo;
    }

    /**Suma dinero al saldo si el monto es positivo.
     * @param monto dinero a cargar
     * @return true si se cargó*/
    public boolean cargarSaldo(double monto) {
        if (monto <= 0) {
            return false;
        }
        saldo += monto;
        return true;
    }

    /**Indica si el usuario ya tiene el contenido en su biblioteca.
     * @param contenido el contenido a revisar
     * @return true si ya lo tiene*/
    public boolean tieneContenido(Contenido contenido) {
        return biblioteca.contiene(contenido);
    }

    /**gestion.Compra un contenido: verifica que no lo tenga y que le alcance el saldo,
     * descuenta el precio final, lo agrega a la biblioteca y registra la compra.
     * @param contenido el contenido a comprar
     * @return true si la compra se realizó*/
    public boolean comprar(Contenido contenido) {
        if (contenido == null || tieneContenido(contenido)) {
            return false;
        }
        double precioFinal = contenido.calcularPrecioFinal();
        if (precioFinal > saldo) {
            return false;
        }
        saldo -= precioFinal;
        biblioteca.agregar(contenido);
        compras.add(new Compra(contenido, precioFinal));
        return true;
    }

    /** @return el total gastado en todas las compras */
    public double calcularTotalGastado() {
        double total = 0;
        for (Compra compra : compras) {
            total += compra.getPrecioPagado();
        }
        return total;
    }

    /** @return la biblioteca y el historial de compras como texto */
    public String verBiblioteca() {
        if (biblioteca.estaVacia()) {
            return "La biblioteca de " + nombre + " esta vacia.";
        }
        String texto = "Biblioteca de " + nombre + ":\n" + biblioteca + "Historial de compras:\n";
        for (Compra compra : compras) {
            texto += compra + "\n";
        }
        return texto + "Total gastado: $" + String.format("%.2f", calcularTotalGastado());
    }
    /**Coincide si el texto aparece en el nombre de usuario.
     * @param texto el texto buscado
     * @return true si coincide*/
    @Override
    public boolean coincideCon(String texto) {
        return nombre.toLowerCase().contains(texto.toLowerCase());
    }

    @Override
    public String toString() {
        return nombre + " (saldo: $" + String.format("%.2f", saldo) + ")";
    }
}
