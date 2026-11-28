package consola;
import dominio.BandaSonora;
import dominio.Juego;
import dominio.Software;
import gestion.Tienda;
import gestion.Usuario;

/**Punto de entrada: crea el launcher EzTeam con datos de prueba y lanza el menú.*/
public class Main {
    public static void main(String[] args) {
        Tienda ezTeam = new Tienda();
        cargarDatosDePrueba(ezTeam);
        new Consola(ezTeam).iniciar();
    }

    private static void cargarDatosDePrueba(Tienda ezTeam) {
        ezTeam.agregarContenido(new Juego("Hollow Knight", "Team Cherry", 9000, "Metroidvania", 7500));
        ezTeam.agregarContenido(new Juego("Counter Strike 2", "Valve", 35000, "Shooter"));
        ezTeam.agregarContenido(new Software("Photoshop", "Adobe", 4200, 25000, "Edicion de imagen"));
        ezTeam.agregarContenido(new Software("Wallpaper Engine", "Wallpaper Engine Team", 500, 3000, "Personalizacion"));
        ezTeam.agregarContenido(new BandaSonora("Hollow Knight OST", "Christopher Larkin", 300, 2000, 27));

        ezTeam.registrarUsuario(new Usuario("teo", 50000));
        ezTeam.registrarUsuario(new Usuario("invitado"));
    }
}
