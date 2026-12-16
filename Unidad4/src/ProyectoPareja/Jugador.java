
package ProyectoPareja;

// Guarda las cartas y los puntos de un jugador.
public class Jugador {

    // Nombre que se muestra al jugador.
    private String nombre;
    // Cartas que tiene en la partida actual.
    private Carta[] mano = new Carta[11];
    // Número de cartas que hay guardadas en la mano.
    private int numCartas = 0;

    // Crea un jugador con el nombre indicado.
    public Jugador(String nombre) {
        // Guarda el nombre recibido al crear el jugador.
        this.nombre = nombre;
    }

    // Devuelve el nombre del jugador.
    public String getNombre() {
        return nombre;
    }

    // Devuelve cuántas cartas tiene.
    public int getNumCartas() {
        return numCartas;
    }

    // Añade una carta a la mano si queda espacio.
    public void recibirCarta(Carta carta) {
        if (numCartas < 11) {
            // Guarda la carta en la siguiente posición libre.
            mano[numCartas] = carta;
            numCartas = numCartas + 1;
        }
    }

    // Deja la mano vacía para empezar otra partida.
    public void vaciarMano() {
        // Al poner el contador a cero, las cartas anteriores dejan de usarse.
        numCartas = 0;
    }

    // Calcula los puntos, contando el as como 1 si hace falta.
    public int calcularPuntos() {
        int puntos = 0;
        // Guarda cuántos ases hay para poder cambiar su valor si es necesario.
        int ases = 0;

        // Suma los puntos de las cartas que tiene el jugador.
        for (int i = 0; i < numCartas; i++) {
            puntos = puntos + mano[i].getValor();
            if (mano[i].esAs()) {
                ases = ases + 1;
            }
        }

        // Si hay más de 21 puntos, cada as puede bajar de 11 a 1.
        while (puntos > 21 && ases > 0) {
            puntos = puntos - 10;
            ases = ases - 1;
        }
        return puntos;
    }

    // Indica si el jugador tiene más de 21 puntos.
    public boolean seHaPasado() {
        // Devuelve true si los puntos superan 21 y false en caso contrario.
        return calcularPuntos() > 21;
    }

    // Muestra las cartas y los puntos del jugador.
    public void mostrarMano() {
        System.out.println("\nCartas de " + nombre + ":");
        // Muestra cada carta que tiene en la mano.
        for (int i = 0; i < numCartas; i++) {
            System.out.println("- " + mano[i]);
        }
        // Al final muestra la suma de sus puntos.
        System.out.println("Puntos totales: " + calcularPuntos());
    }
}
