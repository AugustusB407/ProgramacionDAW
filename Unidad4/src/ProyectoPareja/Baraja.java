package ProyectoPareja;

import java.util.Random;

public class Baraja {

    // Array con las 52 cartas del mazo
    private carta[] cartas;
    // Posición de la siguiente carta que se va a repartir
    private int siguienteCarta;

    // Constructor por defecto: crea las 52 cartas y las baraja
    public Baraja() {// Inicializa el array de cartas y la posición de la siguiente carta
        cartas = new carta[52];
        siguienteCarta = 0;

        String[] palos = {"Corazones", "Diamantes", "Tréboles", "Picas"};
        String[] figuras = {"As", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K"};
        int[] valores = {11, 2, 3, 4, 5, 6, 7, 8, 9, 10, 10, 10, 10};

        int indice = 0;
        for (int i = 0; i < palos.length; i++) {
            for (int j = 0; j < figuras.length; j++) {
                cartas[indice] = new carta (palos[i], figuras[j], valores[j]);
                indice++;
            }
        }

        barajar();
    }

    // Intercambia dos posiciones al azar varias veces para mezclar
    private final Random rand = new Random();
// Método para barajar las cartas
public void barajar() {
    for (int i = cartas.length - 1; i > 0; i--) {
        int j = rand.nextInt(i + 1);

        carta temporal = cartas[i];
        cartas[i] = cartas[j];
        cartas[j] = temporal;
    }

    siguienteCarta = 0;
}

    // Devuelve la siguiente carta disponible del mazo
    public carta repartirCarta() {
        if (siguienteCarta < cartas.length) {
            carta c = cartas[siguienteCarta];
            siguienteCarta++;
            return c;
        }
        return null;
    }
}
