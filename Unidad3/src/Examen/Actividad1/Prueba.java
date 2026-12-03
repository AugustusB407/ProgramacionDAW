package Unidad3.src.Examen.Actividad1;

public class Prueba {
    public static void main(String[] args) {
    // La sucursal se crea primero, porque el cliente la recibe
        Vehiculo v = new Vehiculo("Mazda", 1, "2746gh");
        Cliente c = new Cliente("2444444gf", 5, "Belen", "ANA", "Calle Bella", 25);
        Siniestro s = new Siniestro(5, 6, 4, 0);
        Poliza p = new Poliza( "Buena", 2, 100000);
        // Mostramos todo
        System.out.println(v);
        System.out.println(c);
        System.out.println(s);
        System.out.println(p);


        }
}
