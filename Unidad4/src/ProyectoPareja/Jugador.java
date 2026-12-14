package ProyectoPareja;

public class Jugador {
     private String nombre;
     private carta[] carta;

     public Jugador(String nombre) {
        this.nombre = nombre;
        this.carta = new carta[2]; // Cada jugador tiene 2 cartas

        
}
// Getters y Setters
     public String getNombre() {
         return nombre;
     }

     public void setNombre(String nombre) {
         this.nombre = nombre;
     }

     public carta[] getCarta() {
         return carta;
     }

     public void setCarta(carta[] carta) {
         this.carta = carta;
     }

     @Override // Devuelve la información del jugador y sus cartas en formato legible para mostrarla por pantalla.
        public String toString() {
            return "Jugador{" +
                    "nombre='" + nombre + '\'' +
                    ", carta=" + carta[0] + ", " + carta[1] +
                    '}';
        }
}