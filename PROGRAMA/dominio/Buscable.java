package dominio;

/**Contrato para los objetos que se pueden encontrar con una búsqueda por texto.
 * Lo implementan dominio.Contenido y gestion.Usuario, que no pertenecen a la misma jerarquía.*/
public interface Buscable {

    /**Devuelve el nombre con el que se identifica el objeto.
     * @return el nombre*/
    String getNombre();

    /**Indica si el objeto coincide con un texto de búsqueda (sin distinguir mayúsculas).
     * @param texto el texto buscado
     * @return true si coincide*/
    boolean coincideCon(String texto);
}
