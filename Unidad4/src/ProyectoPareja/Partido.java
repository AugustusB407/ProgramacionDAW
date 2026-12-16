package ProyectoPareja;

import java.util.Scanner;

// Controla el desarrollo de las partidas.
public class Partido {

    // Reparte una carta al jugador y permite elegir el valor de cada As.
    public static void repartirCartaAlJugador(Jugador jugador, Baraja baraja, Scanner entrada) {
        Carta carta = baraja.repartirCarta();

        if (carta.esAs()) {
            // Repite la pregunta hasta que el jugador escriba 1 u 11.
            while (true) {
                System.out.print("Has recibido un As. ¿Quieres que valga 1 u 11?: ");
                String respuesta = entrada.nextLine();

                if (respuesta.equals("1")) {
                    carta.setValor(1);
                    break;
                } else if (respuesta.equals("11")) {
                    carta.setValor(11);
                    break;
                } else {
                    System.out.println("Respuesta no válida. Escribe 1 o 11.");
                }
            }
        }

        jugador.recibirCarta(carta);
    }

    // Pide los datos y dirige el juego hasta que se termine.
    public static void main(String[] args) {

        // Prepara la entrada de texto y crea la baraja.
        Scanner entrada = new Scanner(System.in);
        Baraja baraja = new Baraja();

        // Pregunta el nombre y crea al jugador y al crupier.
        System.out.print("Introduce tu nombre: ");
        Jugador jugador = new Jugador(entrada.nextLine());
        Jugador crupier = new Jugador("Crupier");

        // El jugador empieza con 100 euros y puede elegir si continuar.
        int dinero = 100;
        String seguir = "s";

        // Repite las partidas mientras quede dinero y el jugador quiera seguir.
        while (dinero > 0 && (seguir.equals("s") || seguir.equals("S"))) {
            System.out.println("--- NUEVA PARTIDA ---");
            System.out.println("Dinero: " + dinero + "€");

            // Quita las cartas de la partida anterior y mezcla de nuevo.
            jugador.vaciarMano();
            crupier.vaciarMano();
            baraja.barajar();

            int apuesta = 0;
            // Pide una apuesta válida dentro del dinero disponible.
            while (apuesta <= 0 || apuesta > dinero) {
                System.out.print("¿Cuánto apuestas?: ");
                apuesta = Integer.parseInt(entrada.nextLine());
            }

            // Repartimos dos cartas a cada uno.
            repartirCartaAlJugador(jugador, baraja, entrada);
            repartirCartaAlJugador(jugador, baraja, entrada);
            crupier.recibirCarta(baraja.repartirCarta());
            crupier.recibirCarta(baraja.repartirCarta());

            // Turno del jugador.
            // Puede pedir cartas hasta plantarse o llegar a 21 puntos.
            while (jugador.calcularPuntos() < 21) {
                jugador.mostrarMano();
                System.out.print("¿Quieres carta (c) o plantarte (p)?: ");
                String opcion = entrada.nextLine();

                if (opcion.equals("c") || opcion.equals("C")) {
                    repartirCartaAlJugador(jugador, baraja, entrada);
                } else if (opcion.equals("p") || opcion.equals("P")) {
                    break;
                } else {
                    System.out.println("Opción no válida. Escribe 'c' o 'p'.");
                }
            }

            // Turno del crupier.
            // El crupier pide hasta llegar a 17, salvo que el jugador se haya pasado.
            while (crupier.calcularPuntos() < 17 && !jugador.seHaPasado()) {
                crupier.recibirCarta(baraja.repartirCarta());
            }

            // Mostramos el resultado.
            System.out.println("--- RESULTADO ---");
            jugador.mostrarMano();
            crupier.mostrarMano();

            // Guarda los puntos para comparar las manos.
            int puntosJugador = jugador.calcularPuntos();
            int puntosCrupier = crupier.calcularPuntos();

            // Comprobamos quién gana.
            if (jugador.seHaPasado()) {
                System.out.println("Te has pasado de 21. Gana el crupier.");
                dinero = dinero - apuesta;
            } else if (crupier.seHaPasado() || puntosJugador > puntosCrupier) {
                System.out.println("¡Gana " + jugador.getNombre() + "!");
                dinero = dinero + apuesta;
            } else if (puntosJugador == puntosCrupier && jugador.getNumCartas() < crupier.getNumCartas()) {
                System.out.println("Ganas tú por tener menos cartas.");
                dinero = dinero + apuesta;
            } else {
                System.out.println("Gana el crupier.");
                dinero = dinero - apuesta;
            }

            // Preguntamos si quiere volver a jugar.
            if (dinero > 0) {
                System.out.println("¿Quieres jugar otra vez? (s/n): ");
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
