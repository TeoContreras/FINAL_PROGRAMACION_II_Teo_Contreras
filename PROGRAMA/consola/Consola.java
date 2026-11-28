package consola;
import dominio.BandaSonora;
import dominio.Contenido;
import dominio.Juego;
import dominio.Software;
import gestion.Tienda;
import gestion.Usuario;
import java.util.ArrayList;
import java.util.Scanner;

/**Interfaz de consola: muestra el menú, lee los datos del teclado y muestra los resultados.
 * Es la única clase que usa Scanner y System.out.*/
public class Consola {
    private Tienda ezTeam;
    private Scanner teclado;

    /**Crea la consola que trabaja sobre la tienda del launcher EzTeam.
     * @param ezTeam la tienda del launcher a administrar*/
    public Consola(Tienda ezTeam) {
        this.ezTeam = ezTeam;
        this.teclado = new Scanner(System.in);
    }
    /** Muestra el menú y ejecuta opciones hasta que el usuario elige salir. */
    public void iniciar() {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Elegi una opcion: ", 0, 11);
            ejecutarOpcion(opcion);
        } while (opcion != 0);
        System.out.println("Gracias por usar EzTeam. Hasta luego.");
    }

    private void mostrarMenu() {
        System.out.println("\n===== EZTEAM =====");
        System.out.println("1. Listar catalogo");
        System.out.println("2. Buscar contenido");
        System.out.println("3. Agregar juego");
        System.out.println("4. Agregar software");
        System.out.println("5. Agregar banda sonora");
        System.out.println("6. Registrar usuario");
        System.out.println("7. Listar / buscar usuarios");
        System.out.println("8. Cargar saldo");
        System.out.println("9. Comprar contenido");
        System.out.println("10. Ver biblioteca de un usuario");
        System.out.println("11. Reporte de precios");
        System.out.println("0. Salir");
    }

    private void ejecutarOpcion(int opcion) {
        switch (opcion) {
            case 1 -> System.out.println(ezTeam.listarCatalogo());
            case 2 -> buscarContenido();
            case 3 -> agregarJuego();
            case 4 -> agregarSoftware();
            case 5 -> agregarBandaSonora();
            case 6 -> registrarUsuario();
            case 7 -> buscarUsuarios();
            case 8 -> cargarSaldo();
            case 9 -> comprar();
            case 10 -> verBiblioteca();
            case 11 -> System.out.println(ezTeam.generarReportePrecios());
            default -> { } // 0: salir, lo resuelve el bucle de iniciar()
        }
    }

    /** Opciones del menú*/

    private void buscarContenido() {
        String texto = leerTexto("Texto a buscar (nombre o proveedor): ");
        ArrayList<Contenido> resultado = ezTeam.buscarContenidosPorTexto(texto);
        if (resultado.isEmpty()) {
            System.out.println("No se encontraron contenidos.");
            return;
        }
        for (Contenido contenido : resultado) {
            System.out.println(contenido + "\n");
        }
    }

    private void agregarJuego() {
        String nombre = leerTexto("Nombre: ");
        String proveedor = leerTexto("Proveedor: ");
        double peso = leerDecimal("Peso en MB: ");
        String genero = leerTexto("Genero: ");
        Juego juego;
        if (leerSiNo("Es gratuito? (s/n): ")) {
            juego = new Juego(nombre, proveedor, peso, genero);
        } else {
            juego = new Juego(nombre, proveedor, peso, genero, leerDecimal("Precio: "));
        }
        informarAlta(ezTeam.agregarContenido(juego));
    }

    private void agregarSoftware() {
        String nombre = leerTexto("Nombre: ");
        String proveedor = leerTexto("Proveedor: ");
        double peso = leerDecimal("Peso en MB: ");
        double precio = leerDecimal("Precio: ");
        String categoria = leerTexto("Categoria: ");
        informarAlta(ezTeam.agregarContenido(new Software(nombre, proveedor, peso, precio, categoria)));
    }

    private void agregarBandaSonora() {
        String nombre = leerTexto("Nombre: ");
        String proveedor = leerTexto("Proveedor: ");
        double peso = leerDecimal("Peso en MB: ");
        double precio = leerDecimal("Precio: ");
        int canciones = leerEntero("Cantidad de canciones: ", 1, Integer.MAX_VALUE);
        informarAlta(ezTeam.agregarContenido(new BandaSonora(nombre, proveedor, peso, precio, canciones)));
    }

    private void registrarUsuario() {
        String nombre = leerTexto("Nombre de usuario: ");
        double saldo = leerDecimal("Saldo inicial: ");
        if (ezTeam.registrarUsuario(new Usuario(nombre, saldo))) {
            System.out.println("Usuario registrado.");
        } else {
            System.out.println("Ya existe un usuario con ese nombre.");
        }
    }

    private void buscarUsuarios() {
        System.out.println(ezTeam.listarUsuarios());
        if (!leerSiNo("Buscar un usuario? (s/n): ")) {
            return;
        }
        ArrayList<Usuario> resultado = ezTeam.buscarUsuariosPorTexto(leerTexto("Texto a buscar: "));
        if (resultado.isEmpty()) {
            System.out.println("No se encontraron usuarios.");
        }
        for (Usuario usuario : resultado) {
            System.out.println(usuario);
        }
    }

    private void cargarSaldo() {
        Usuario usuario = pedirUsuario();
        if (usuario == null) {
            return;
        }
        double monto = leerDecimal("Monto a cargar: ");
        if (usuario.cargarSaldo(monto)) {
            System.out.println("Saldo actual: " + usuario);
        } else {
            System.out.println("El monto tiene que ser mayor a 0.");
        }
    }

    private void comprar() {
        String nombreUsuario = leerTexto("Usuario: ");
        String nombreContenido = leerTexto("Contenido a comprar: ");
        System.out.println(ezTeam.comprar(nombreUsuario, nombreContenido));
    }

    private void verBiblioteca() {
        Usuario usuario = pedirUsuario();
        if (usuario != null) {
            System.out.println(usuario.verBiblioteca());
        }
    }

    /** Auxiliares */

    private Usuario pedirUsuario() {
        String nombre = leerTexto("Usuario: ");
        Usuario usuario = ezTeam.buscarUsuario(nombre);
        if (usuario == null) {
            System.out.println("No existe el usuario " + nombre + ".");
        }
        return usuario;
    }

    private void informarAlta(boolean agregado) {
        if (agregado) {
            System.out.println("Contenido agregado al catalogo.");
        } else {
            System.out.println("Ya existe un contenido con ese nombre.");
        }
    }
    /**+ Lectura de datos (validan y vuelven a pedir) */

    private String leerTexto(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = teclado.nextLine().trim();
            if (!texto.isEmpty()) {
                return texto;
            }
            System.out.println("El dato no puede quedar vacio.");
        }
    }

    private int leerEntero(String mensaje, int minimo, int maximo) {
        while (true) {
            try {
                int numero = Integer.parseInt(leerTexto(mensaje));
                if (numero >= minimo && numero <= maximo) {
                    return numero;
                }
                System.out.println("El numero tiene que estar entre " + minimo + " y " + maximo + ".");
            } catch (NumberFormatException e) {
                System.out.println("Tenes que ingresar un numero entero.");
            }
        }
    }

    private double leerDecimal(String mensaje) {
        while (true) {
            try {
                double numero = Double.parseDouble(leerTexto(mensaje).replace(',', '.'));
                if (numero >= 0) {
                    return numero;
                }
                System.out.println("El numero no puede ser negativo.");
            } catch (NumberFormatException e) {
                System.out.println("Tenes que ingresar un numero.");
            }
        }
    }

    private boolean leerSiNo(String mensaje) {
        while (true) {
            String respuesta = leerTexto(mensaje).toLowerCase();
            if (respuesta.equals("s")) {
                return true;
            }
            if (respuesta.equals("n")) {
                return false;
            }
            System.out.println("Responde s o n.");
        }}}
