package RelacionDeEjercicios.Actividad1;

public class PilaEstatico {

    // Guarda hasta diez elementos en la pila.
    private int[] vector = new int[10];
    // Indica el número de elementos que hay.
    private int total = 0;

    // Añade un número si todavía hay espacio.
    public int[] push(int numero) {

        if (total < vector.length) {
            vector[total] = numero;
            total = total + 1;
        } else {
            System.out.println("La pila esta llena");
        }

        return vector;
    }

    // Quita y devuelve el último número añadido.
    public int pop() {
        if (total > 0) {
            total = total - 1;
            return vector[total];
        } else {
            System.out.println("La pila esta vacia");
            return -1;
        }
    }

    public static void main(String[] args) {
        PilaEstatico pila = new PilaEstatico();
        pila.push(10);
        pila.push(20);
        pila.push(30);
        System.out.println(pila.pop());
        System.out.println(pila.pop());
    }
}
