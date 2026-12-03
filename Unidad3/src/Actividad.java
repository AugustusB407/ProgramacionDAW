package Unidad3.src;

public class Actividad {
    package Unidad3.src.Relaciondeejercicio.Actividad8;
import java.io.File;
import java.util.Scanner;
public class LeerPersonas {
public static void main(String[] args) {
Persona p = new Persona();
try {
Scanner leer = new Scanner(new File("./personas.csv"));
// Indicamos que el separador sea ;
leer.useDelimiter(";|\\n");
while (leer.hasNext()) {
p.setNombre(leer.next());
p.setEdad(Integer.parseInt(leer.next()));
p.setTelefono(leer.next());
p.setPoblacion(leer.next().trim());
p.mostrar();
}
leer.close();
} catch (Exception e) {
System.out.println("Error: " + e.getMessage());
}
}
}
}
