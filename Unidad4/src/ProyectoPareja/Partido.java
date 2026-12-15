package ProyectoPareja;

import java.util.Scanner;

public class Partido {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Introduce tu nombre: ");
        String nombre = entrada.nextLine();

        Jugador jugador = new Jugador(nombre);
        Jugador crupier = new Jugador("Crupier");
        Baraja baraja = new Baraja();

        // Reparto inicial: 2 cartas para cada uno
        jugador.recibirCarta(baraja.repartirCarta());
        jugador.recibirCarta(baraja.repartirCarta());
        crupier.recibirCarta(baraja.repartirCarta());
        crupier.recibirCarta(baraja.repartirCarta());

        // Turno del jugador
        while (jugador.calcularPuntos() < 21) {
            jugador.mostrarMano();
            System.out.print("¿Quieres carta (c) o plantarte (p)?: ");
            String opcion = entrada.nextLine();

            if (opcion.equalsIgnoreCase("p")) {
                break;
            } else if (opcion.equalsIgnoreCase("c")) {
                jugador.recibirCarta(baraja.repartirCarta());
            } else {
                System.out.println("Escribe 'c' o 'p'.");
            }
        }

        // Turno del crupier (pide hasta tener al menos 17 puntos)
        while (crupier.calcularPuntos() < 17 && !jugador.seHaPasado()) {
            crupier.recibirCarta(baraja.repartirCarta());
        }

        // Mostrar resultados
        System.out.println("\n--- RESULTADO FINAL ---");
        jugador.mostrarMano();
        crupier.mostrarMano();

        System.out.println();
        if (jugador.seHaPasado()) {
            System.out.println("Te has pasado de 21. Gana el crupier.");
        } else if (crupier.seHaPasado() || jugador.calcularPuntos() > crupier.calcularPuntos()) {
            System.out.println("¡Felicidades! Gana " + jugador.getNombre() + ".");
        } else if (jugador.calcularPuntos() == crupier.calcularPuntos()) {
            System.out.println("Empate.");
        } else {
            System.out.println("Gana el crupier.");
        }

        entrada.close();
    }
}