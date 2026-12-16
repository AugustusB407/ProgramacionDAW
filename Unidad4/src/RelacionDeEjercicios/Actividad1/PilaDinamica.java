package RelacionDeEjercicios.Actividad1;


import java.util.Arrays;

public class PilaDinamica {

    // Guarda los elementos de la pila.
    private int[] vector = new int[0];
    // Indica cuántos elementos hay en la pila.
    private int total = 0;

    // Añade un número al final de la pila.
    public int[] push(int numero) {
        vector = Arrays.copyOf(vector, vector.length + 1);
        vector[vector.length - 1] = numero;
        total = vector.length;
        return vector;
    }

    // Quita y devuelve el último número añadido.
    public int pop() {
        if (total > 0) {
            int numero = vector[total - 1];
            vector = Arrays.copyOf(vector, vector.length - 1);
            total = vector.length;
            return numero;
        } else {
            System.out.println("La pila esta vacia");
            return -1;
        }
    }

    public static void main(String[] args) {
        PilaDinamica pila = new PilaDinamica();
        pila.push(10);
        pila.push(20);
        pila.push(30);
        System.out.println(pila.pop());
        System.out.println(pila.pop());
    }
}

