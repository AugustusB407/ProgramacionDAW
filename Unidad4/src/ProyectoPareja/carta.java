
package ProyectoPareja;

public class Carta {

    private String palo;
    private String figura;
    private int valor;

    public Carta(String palo, String figura, int valor) {

        this.palo = palo;
        this.figura = figura;
        this.valor = valor;
    }

    public int getValor() {

        return valor;
    }

    public boolean esAs() {

        if (figura.equals("As")) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public String toString() {

        return figura + " de " + palo;
    }
}
