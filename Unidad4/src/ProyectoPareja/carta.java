package ProyectoPareja;

// Guarda la información de una carta.
public class Carta {

    // El palo indica de qué tipo es la carta, por ejemplo Corazones.
    private String palo;
    // La figura puede ser un número o una letra, como As, 5 o K.
    private String figura;
    // El valor se usa para sumar los puntos de la mano.
    private int valor;

    // Crea una carta con su palo, figura y valor.
    public Carta(String palo, String figura, int valor) {
        this.palo = palo;
        this.figura = figura;
        this.valor = valor;
    }

    // Devuelve los puntos que vale la carta.
    public int getValor() {
        return valor;
    }

    // Cambia el valor de esta carta. Se usa para elegir si un As vale 1 o 11.
    public void setValor(int valor) {
        this.valor = valor;
    }

    // Indica si la carta es un as.
    public boolean esAs() {
        return figura.equals("As");
    }

    // Devuelve el palo de la carta.
    public String getPalo() {
        return palo;
    }

    // Devuelve la figura de la carta.
    public String getFigura() {
        return figura;
    }
    

    // Devuelve el nombre de la carta para mostrarlo en pantalla.
    @Override
    public String toString() {
        return figura + " de " + palo;
    }
}
