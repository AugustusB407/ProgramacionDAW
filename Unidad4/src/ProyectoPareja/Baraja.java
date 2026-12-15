package ProyectoPareja;

import java.util.Random;

public class Baraja {
    private Carta[] cartas = new Carta[52];
    private int siguienteCarta = 0;

    public Baraja() {
        String[] palos = {"Corazones", "Diamantes", "Tréboles", "Picas"};
        String[] figuras = {"As", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K"};
        int[] valores = {11, 2, 3, 4, 5, 6, 7, 8, 9, 10, 10, 10, 10};

        int indice = 0;
        for (String palo : palos) {
            for (int i = 0; i < figuras.length; i++) {
                cartas[indice] = new Carta(palo, figuras[i], valores[i]);
                indice++;
            }
        }
        barajar();
    }

    public void barajar() {
        // Coloca las cartas en otro orden.
        Random rand = new Random();
        for (int i = 0; i < cartas.length; i++) {
            int j = rand.nextInt(cartas.length);
            Carta temp = cartas[i];
            cartas[i] = cartas[j];
            cartas[j] = temp;
        }
        siguienteCarta = 0;
    }

    public Carta repartirCarta() {
        Carta carta = cartas[siguienteCarta];
        siguienteCarta++;
        return carta;
    }
}
