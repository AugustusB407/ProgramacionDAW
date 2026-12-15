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

    public void recibirCarta(Carta nuevaCarta) {
        if (numCartas < mano.length) {
            mano[numCartas] = nuevaCarta;
            numCartas++;
        }
    }

    public int calcularPuntos() {
        int total = 0;
        int ases = 0;

        for (int i = 0; i < numCartas; i++) {
            total += mano[i].getValor();
            if (mano[i].esAs()) {
                ases++;
            }
        }

        // Si se pasa de 21 y tiene ases, cada As pasa a valer 1 (se restan 10)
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
        System.out.println("\nCartas de " + nombre + ":");
        for (int i = 0; i < numCartas; i++) {
            System.out.println("- " + mano[i]);
        }
        System.out.println("Puntos totales: " + calcularPuntos());
    }
}
