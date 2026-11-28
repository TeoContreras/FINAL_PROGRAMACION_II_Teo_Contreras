package gestion;
import dominio.Contenido;
import java.util.ArrayList;

/** Representa la biblioteca de un usuario: los contenidos que ya compró.*/
public class Biblioteca {
    private ArrayList<Contenido> contenidos;

    /** Crea una biblioteca vacía.*/
    public Biblioteca() {
        this.contenidos = new ArrayList<>();
    }
    /** Agrega un contenido si no es nulo y no estaba ya en la biblioteca.
     * @param contenido el contenido a agregar
     * @return true si se agregó */
    public boolean agregar(Contenido contenido) {
        if (contenido == null || contiene(contenido)) {
            return false;
        }
        contenidos.add(contenido);
        return true;
    }

    /**
     * Indica si el contenido ya está en la biblioteca.
     * @param contenido el contenido a revisar
     * @return true si ya está */
    public boolean contiene(Contenido contenido) {
        return contenidos.contains(contenido);
    }
    /** @return true si la biblioteca no tiene contenidos */
    public boolean estaVacia() {
        return contenidos.isEmpty();
    }

    @Override
    public String toString() {
        String texto = "";
        for (Contenido c : contenidos) {
            texto += "- " + c.getNombre() + "\n";
        }
        return texto;
    }
}
