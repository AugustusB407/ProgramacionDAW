
package ProyectoPareja;

import java.util.Random;

public class Baraja {

    private Carta[] cartas = new Carta[52];
    private int siguienteCarta = 0;

    public Baraja() {

        String[] palos = {"Corazones", "Diamantes", "Tréboles", "Picas"};

        String[] figuras = {"As", "2", "3", "4", "5", "6", "7",
                            "8", "9", "10", "J", "Q", "K"};

        int[] valores = {11, 2, 3, 4, 5, 6, 7, 8, 9, 10, 10, 10, 10};

        int posicion = 0;

        for (int i = 0; i < palos.length; i++) {

            for (int j = 0; j < figuras.length; j++) {

                cartas[posicion] = new Carta(palos[i], figuras[j], valores[j]);

                posicion++;
            }
        }

        barajar();
    }

    public void barajar() {

        Random random = new Random();

        for (int i = 0; i < 52; i++) {

            int numero = random.nextInt(52);

            Carta auxiliar = cartas[i];

            cartas[i] = cartas[numero];

            cartas[numero] = auxiliar;
        }

        siguienteCarta = 0;
    }

    public Carta repartirCarta() {

        Carta carta = cartas[siguienteCarta];

        siguienteCarta++;

        return carta;
    }
}
