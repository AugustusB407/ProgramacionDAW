
package ProyectoPareja;

// Guarda el nombre del crupier.
public class Crupier {

    // Nombre que identifica al crupier.
    private String nombre;

    // Crea el crupier con el nombre indicado.
    public Crupier(String nombre) {
        // Guarda el nombre para poder consultarlo después.
        this.nombre = nombre;
    }

    // Devuelve el nombre del crupier.
    public String getNombre() {

        return nombre;
    }
}
