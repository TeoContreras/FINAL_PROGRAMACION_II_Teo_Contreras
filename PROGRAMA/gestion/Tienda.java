package gestion;
import dominio.Buscable;
import dominio.Contenido;
import java.util.ArrayList;

/**Clase gestora del launcher EzTeam: administra el catálogo de contenidos y los usuarios registrados,
 * y coordina las operaciones del sistema. */
public class Tienda {
    private ArrayList<Contenido> catalogo;
    private ArrayList<Usuario> usuarios;

    /** Crea el launcher sin contenidos ni usuarios. */
    public Tienda() {
        this.catalogo = new ArrayList<>();
        this.usuarios = new ArrayList<>();
    }

    /**Agrega un contenido al catálogo si no hay otro con el mismo nombre.
     * @param contenido el contenido a agregar
     * @return true si se agregó*/
    public boolean agregarContenido(Contenido contenido) {
        if (contenido == null || buscarContenido(contenido.getNombre()) != null) {
            return false;
        }
        catalogo.add(contenido);
        return true;
    }

    /**Registra un usuario si no hay otro con el mismo nombre.
     * @param usuario el usuario a registrar
     * @return true si se registró*/
    public boolean registrarUsuario(Usuario usuario) {
        if (usuario == null || buscarUsuario(usuario.getNombre()) != null) {
            return false;
        }
        usuarios.add(usuario);
        return true;
    }
    /**Busca un contenido por su nombre exacto (sin distinguir mayúsculas).
     * @param nombre nombre del contenido
     * @return el contenido, o null si no existe*/
    public Contenido buscarContenido(String nombre) {
        return buscarPorNombre(catalogo, nombre);
    }

    /**Busca un usuario por su nombre exacto (sin distinguir mayúsculas).
     * @param nombre nombre del usuario
     * @return el usuario, o null si no existe*/
    public Usuario buscarUsuario(String nombre) {
        return buscarPorNombre(usuarios, nombre);
    }

    /**Devuelve los contenidos cuyo nombre o proveedor contienen el texto.
     * @param texto texto a buscar
     * @return lista de coincidencias (puede estar vacía)*/
    public ArrayList<Contenido> buscarContenidosPorTexto(String texto) {
        return filtrar(catalogo, texto);
    }

    /**Devuelve los usuarios cuyo nombre contiene el texto.
     * @param texto texto a buscar
     * @return lista de coincidencias (puede estar vacía)*/
    public ArrayList<Usuario> buscarUsuariosPorTexto(String texto) {
        return filtrar(usuarios, texto);
    }

    /**Realiza la compra de un contenido por parte de un usuario.
     * El launcher encuentra a los dos objetos y el usuario resuelve la compra.
     * @param nombreUsuario   nombre del comprador
     * @param nombreContenido nombre del contenido
     * @return un mensaje con el resultado de la operación*/
    public String comprar(String nombreUsuario, String nombreContenido) {
        Usuario usuario = buscarUsuario(nombreUsuario);
        if (usuario == null) {
            return "No existe el usuario " + nombreUsuario + ".";
        }
        Contenido contenido = buscarContenido(nombreContenido);
        if (contenido == null) {
            return "No existe el contenido " + nombreContenido + ".";
        }
        if (usuario.tieneContenido(contenido)) {
            return usuario.getNombre() + " ya tiene " + contenido.getNombre() + ".";
        }
        if (!usuario.comprar(contenido)) {
            return "Saldo insuficiente. Precio: $" + formatear(contenido.calcularPrecioFinal())
                    + " - Saldo: $" + formatear(usuario.getSaldo());
        }
        return "Compra realizada. Saldo restante: $" + formatear(usuario.getSaldo());
    }

    /** @return el catálogo completo como texto */
    public String listarCatalogo() {
        return listar(catalogo, "El catalogo esta vacio.");
    }

    /** @return los usuarios registrados como texto */
    public String listarUsuarios() {
        return listar(usuarios, "No hay usuarios registrados.");
    }

    /**Arma un reporte con el precio final de cada contenido y el total del catálogo.
     * Recorre la lista como dominio.Contenido y cada objeto calcula su propio precio (polimorfismo).
     * @return el reporte como texto*/
    public String generarReportePrecios() {
        if (catalogo.isEmpty()) {
            return "El catalogo esta vacio.";
        }
        String reporte = "REPORTE DE PRECIOS\n";
        double total = 0;
        for (Contenido contenido : catalogo) {
            double precioFinal = contenido.calcularPrecioFinal();
            total += precioFinal;
            reporte += "- " + contenido.getNombre() + ": base $" + formatear(contenido.getPrecio())
                    + " -> final $" + formatear(precioFinal) + "\n";
        }
        return reporte + "Valor total del catalogo: $" + formatear(total)
                + "\nPrecio promedio: $" + formatear(total / catalogo.size());
    }
    @Override
    public String toString() {
        return "Tienda EzTeam: " + catalogo.size() + " contenidos y " + usuarios.size() + " usuarios";
    }

    /** Métodos auxiliares: trabajan con cualquier lista de objetos dominio.Buscable,
    * así la misma lógica sirve para contenidos y para usuarios. */

    private static <T extends Buscable> T buscarPorNombre(ArrayList<T> lista, String nombre) {
        for (T elemento : lista) {
            if (elemento.getNombre().equalsIgnoreCase(nombre)) {
                return elemento;
            }
        }
        return null;
    }
    private static <T extends Buscable> ArrayList<T> filtrar(ArrayList<T> lista, String texto) {
        ArrayList<T> resultado = new ArrayList<>();
        for (T elemento : lista) {
            if (elemento.coincideCon(texto)) {
                resultado.add(elemento);
            }
        }
        return resultado;
    }
    private static String listar(ArrayList<?> lista, String mensajeVacia) {
        if (lista.isEmpty()) {
            return mensajeVacia;
        }
        String texto = "";
        for (Object elemento : lista) {
            texto += elemento + "\n\n";
        }
        return texto.trim();
    }
    private static String formatear(double numero) {
        return String.format("%.2f", numero);
    }
}
