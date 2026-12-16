
package ProyectoPareja;

import java.util.Scanner;

// Controla el desarrollo de las partidas.
public class Partido {

    // Baraja que se usa para repartir durante el juego.
    private Baraja baraja;

    // Crea una baraja para el juego.
    public Partido() {
        baraja = new Baraja();
    }

    // Pide los datos y dirige el juego hasta que se termine.
    public static void main(String[] args) {

        // Prepara la entrada de texto y crea la partida.
        Scanner entrada = new Scanner(System.in);
        Partido partida = new Partido();

        // Pregunta el nombre y crea al jugador y al crupier.
        System.out.print("Introduce tu nombre: ");
        String nombre = entrada.nextLine();
        Jugador jugador = new Jugador(nombre);
        Jugador crupier = new Jugador("Crupier");

        // El jugador empieza con 100 euros y puede elegir si continuar.
        int dinero = 100;
        String seguir = "s";

        // Repite las partidas mientras quede dinero y el jugador quiera seguir.
        while (dinero > 0 && seguir.equalsIgnoreCase("s")) {
            System.out.println("--- NUEVA PARTIDA ---");
            System.out.println("Dinero: " + dinero + "€");

            // Quita las cartas de la partida anterior.
            jugador.vaciarMano();
            crupier.vaciarMano();

            // Mezcla de nuevo las cartas antes de empezar.
            partida.baraja.barajar();
            int apuesta = 0;
            // Pide una apuesta válida dentro del dinero disponible.
            while (apuesta <= 0 || apuesta > dinero) {
                System.out.print("¿Cuánto apuestas?: ");
                apuesta = Integer.parseInt(entrada.nextLine());
            }

            // Repartimos dos cartas a cada uno.
            jugador.recibirCarta(partida.baraja.repartirCarta());
            jugador.recibirCarta(partida.baraja.repartirCarta());

            crupier.recibirCarta(partida.baraja.repartirCarta());
            crupier.recibirCarta(partida.baraja.repartirCarta());

            // Turno del jugador.
            // Puede pedir cartas hasta plantarse o llegar a 21 puntos.
            while (jugador.calcularPuntos() < 21) {
                jugador.mostrarMano();
                System.out.print("¿Quieres carta (c) o plantarte (p)?: ");
                String opcion = entrada.nextLine();

                // Si elige plantarse, termina su turno.
                if (opcion.equalsIgnoreCase("p")) {
                    break;
                }

                // Si pide carta, recibe la siguiente de la baraja.
                if (opcion.equalsIgnoreCase("c")) {
                    jugador.recibirCarta(partida.baraja.repartirCarta());
                }
            }

            // Turno del crupier.
            // El crupier pide hasta llegar a 17, salvo que el jugador se haya pasado.
            while (crupier.calcularPuntos() < 17 && jugador.seHaPasado() == false) {

                crupier.recibirCarta(partida.baraja.repartirCarta());
            }

            // Mostramos el resultado.
            System.out.println("--- RESULTADO ---");

            jugador.mostrarMano();
            crupier.mostrarMano();

            // Guarda los puntos para comparar las manos.
            int puntosJugador = jugador.calcularPuntos();
            int puntosCrupier = crupier.calcularPuntos();

            // Comprobamos quién gana.

            // Si el jugador supera 21, pierde la apuesta.
            if (jugador.seHaPasado()) {
                System.out.println("Te has pasado de 21. Gana el crupier.");
                dinero = dinero - apuesta;
            // Si el crupier se pasa o el jugador tiene más puntos, gana el jugador.
            } else if (crupier.seHaPasado() || puntosJugador > puntosCrupier) {
                System.out.println("¡Gana " + jugador.getNombre() + "!");
                dinero = dinero + apuesta;
            // Si tienen los mismos puntos, gana quien tenga menos cartas.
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

            // Preguntamos si quiere volver a jugar.
            if (dinero > 0) {
                System.out.print("¿Quieres jugar otra vez? (s/n): ");
                seguir = entrada.nextLine();
            } else {
                // La partida termina si ya no le queda dinero.
                System.out.println("Te has quedado sin dinero.");
            }
        }

        System.out.println("Fin del juego.");
        // Cierra la entrada cuando termina el programa.
        entrada.close();
    }
}
