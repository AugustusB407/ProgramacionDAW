
package ProyectoPareja;

import java.util.Random;

// Crea y reparte las cartas del juego.
public class Baraja {

    // Aquí se guardan las 52 cartas.
    private Carta[] cartas = new Carta[52];
    // Indica qué carta toca repartir.
    private int siguienteCarta = 0;

    // Prepara las 52 cartas y las mezcla.
    public Baraja() {
        // Los cuatro palos de la baraja.
        String[] palos = {"Corazones", "Diamantes", "Tréboles", "Picas"};
        // Las figuras que tiene cada palo.
        String[] figuras = {"As", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K"};
        // Puntos de cada figura. Las figuras J, Q y K valen 10.
        int[] valores = {11, 2, 3, 4, 5, 6, 7, 8, 9, 10, 10, 10, 10};
        int posicion = 0;

        // Recorre los palos y crea cada una de sus cartas.
        for (int i = 0; i < palos.length; i++) {
            for (int j = 0; j < figuras.length; j++) {
                cartas[posicion] = new Carta(palos[i], figuras[j], valores[j]);
                posicion = posicion + 1;
            }
        }

        barajar();
    }

    // Cambia las cartas de orden y prepara la baraja para repartir.
    public void barajar() {
        Random random = new Random();
        // Intercambia cada carta con otra posición al azar.
        for (int i = 0; i < 52; i++) {
            int numero = random.nextInt(52);
            Carta auxiliar = cartas[i];
            cartas[i] = cartas[numero];
            cartas[numero] = auxiliar;
        }

        // La siguiente carta que se reparta será la primera de la baraja.
        siguienteCarta = 0;
    }

    // Da la siguiente carta de la baraja.
    public Carta repartirCarta() {
        Carta carta = cartas[siguienteCarta];
        // Avanza para que la próxima vez se reparta otra carta.
        siguienteCarta = siguienteCarta + 1;
        return carta;
    }
}
