
package ProyectoPareja;

import java.util.Scanner;

public class Partido {

    private Baraja baraja;
    public Partido() {
        baraja = new Baraja();
    }

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        Partido partida = new Partido();
        System.out.print("Introduce tu nombre: ");
        String nombre = entrada.nextLine();
        Jugador jugador = new Jugador(nombre);
        Jugador crupier = new Jugador("Crupier");
        int dinero = 100;
        String seguir = "s";
        while (dinero > 0 && seguir.equalsIgnoreCase("s")) {

            System.out.println("\n--- NUEVA PARTIDA (Dinero: " + dinero + "€) ---");
            jugador.vaciarMano();
            crupier.vaciarMano();
            partida.baraja.barajar();
            int apuesta = 0;

            while (apuesta <= 0 || apuesta > dinero) {
                System.out.print("¿Cuánto apuestas?: ");
                apuesta = Integer.parseInt(entrada.nextLine());
            }

            // Repartimos las cartas.
            jugador.recibirCarta(partida.baraja.repartirCarta());
            jugador.recibirCarta(partida.baraja.repartirCarta());
            crupier.recibirCarta(partida.baraja.repartirCarta());
            crupier.recibirCarta(partida.baraja.repartirCarta());

            // Turno del jugador.
            while (jugador.calcularPuntos() < 21) {
                jugador.mostrarMano();
                System.out.print("¿Quieres carta (c) o plantarte (p)?: ");
                String opcion = entrada.nextLine();
                if (opcion.equalsIgnoreCase("p")) {
                    break;
                } else {
                    if (opcion.equalsIgnoreCase("c")) {
                        jugador.recibirCarta(partida.baraja.repartirCarta());
                    }
                }
            }

            // Turno del crupier.

            while (crupier.calcularPuntos() < 17 && jugador.seHaPasado() == false) {
                crupier.recibirCarta(partida.baraja.repartirCarta());
            }

            // Mostramos las cartas.
            System.out.println("\n--- RESULTADO ---");
            jugador.mostrarMano();
            crupier.mostrarMano();
            int puntosJugador = jugador.calcularPuntos();
            int puntosCrupier = crupier.calcularPuntos();

            // Comprobamos quién gana.
            if (jugador.seHaPasado()) {
                System.out.println("Te has pasado de 21. Gana el crupier.");
                dinero = dinero - apuesta;
            } else if (crupier.seHaPasado() || puntosJugador > puntosCrupier) {
                System.out.println("¡Gana " + jugador.getNombre() + "!");
                dinero = dinero + apuesta;
            } else if (puntosJugador == puntosCrupier) {
                if (jugador.getNumCartas() < crupier.getNumCartas()) {
                    System.out.println("Ganas tú por tener menos cartas.");
                    dinero = dinero + apuesta;
                } else {
                    System.out.println("Empate a puntos, gana el crupier.");
                    dinero = dinero - apuesta;
                }

            } else {
                System.out.println("Gana el crupier.");
                dinero = dinero - apuesta;
            }

            // Preguntamos si quiere continuar.

            if (dinero > 0) {
                System.out.print("\n¿Jugar otra vez? (s/n): ");
                seguir = entrada.nextLine();
            } else {
                System.out.println("Te has quedado sin dinero.");
            }
        }

        System.out.println("Fin del juego.");
        entrada.close();
    }
}
