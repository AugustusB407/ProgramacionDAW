package ProyectoPareja;


public class carta {
    

    // Atributos básicos de cada carta
    private String palo;
    private String figura;
    private int valor;

    /**
     * Constructor que inicializa una carta con su palo, figura y valor inicial.
     */
    public carta(String palo, String figura, int valor) {
        this.palo = palo;
        this.figura = figura;
        this.valor = valor;
    }

    public String getPalo() {
        return palo;
    }

    public String getFigura() {
        return figura;
    }

    public int getValor() {
        return valor;
    }

    /**
     * Devuelve la carta en formato legible para mostrarla por pantalla.
     */
    @Override
    public String toString() {
        return figura + " de " + palo;
    }
}

