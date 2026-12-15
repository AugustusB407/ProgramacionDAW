
package ProyectoPareja;

public class Jugador {

    private String nombre;
    private Carta[] mano = new Carta[11];
    private int numCartas = 0;

    public Jugador(String nombre) {

        this.nombre = nombre;
    }

    public String getNombre() {

        return nombre;
    }

    public int getNumCartas() {

        return numCartas;
    }

    public void recibirCarta(Carta carta) {

        if (numCartas < 11) {

            mano[numCartas] = carta;

            numCartas++;
        }
    }

    public void vaciarMano() {

        numCartas = 0;
    }

    public int calcularPuntos() {

        int puntos = 0;
        int ases = 0;

        for (int i = 0; i < numCartas; i++) {

            puntos = puntos + mano[i].getValor();

            if (mano[i].esAs()) {

                ases++;
            }
        }

        while (puntos > 21 && ases > 0) {

            puntos = puntos - 10;

            ases--;
        }

        return puntos;
    }

    public boolean seHaPasado() {

        if (calcularPuntos() > 21) {
            return true;
        } else {
            return false;
        }
    }

    public void mostrarMano() {

        System.out.println("\nCartas de " + nombre + ":");

        for (int i = 0; i < numCartas; i++) {

            System.out.println("- " + mano[i]);
        }

        System.out.println("Puntos totales: " + calcularPuntos());
    }
}
