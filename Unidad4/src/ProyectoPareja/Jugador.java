package ProyectoPareja;

public class Jugador {
    private String nombre;
    private carta[] mano;
    private int numCartas;

    public Jugador(String nombre) {
        this.nombre = nombre;
        this.mano = new carta[11]; // Límite estricto de 11 cartas máximo
        this.numCartas = 0;
    }

    // Añade una carta si no ha llegado al límite de 11 y no se ha pasado de 21
    public boolean recibirCarta(carta nuevaCarta) {
        if (numCartas < 11 && calcularPuntos() < 21) {
            mano[numCartas] = nuevaCarta;
            numCartas++;
            return true; // Carta aceptada
        }
        return false; // No puede recibir más cartas
    }

    // Suma los puntos ajustando el valor del As (11 o 1) para no pasarse de 21
    public int calcularPuntos() {
        int total = 0;
        int ases = 0;

        for (int i = 0; i < numCartas; i++) {
            total += mano[i].getValor();
            if (mano[i].getFigura().equals("As")) {
                ases++;
            }
        }

        // Si se pasa de 21 y tiene Ases, los convierte de 11 a 1 restando 10
        while (total > 21 && ases > 0) {
            total -= 10;
            ases--;
        }

        return total;
    }

    public boolean seHaPasado() {
        return calcularPuntos() > 21;
    }

    public void mostrarMano() {
        System.out.println("Cartas de " + nombre + ":");
        for (int i = 0; i < numCartas; i++) {
            System.out.println("- " + mano[i].toString());
        }
        System.out.println("Puntuación total: " + calcularPuntos());
    }
}