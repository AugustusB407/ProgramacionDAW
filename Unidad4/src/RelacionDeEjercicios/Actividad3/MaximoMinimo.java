package RelacionDeEjercicios.Actividad3;


public class MaximoMinimo {

    // Busca el número más grande y el más pequeño del vector.
    public static int[] calcular(int[] numeros) {
        int mayor = numeros[0];
        int menor = numeros[0];

        // Comparamos cada número con el mayor y el menor actuales.
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] > mayor) {
                mayor = numeros[i];
            }
            if (numeros[i] < menor) {
                menor = numeros[i];
            }
        }
        int[] resultado = {mayor, menor};
        return resultado;
    }

    public static void main(String[] args) {
        int[] numeros = {5, 8, 2, 10, 4};
        int[] resultado = calcular(numeros);
        System.out.println("Mayor: " + resultado[0]);
        System.out.println("Menor: " + resultado[1]);
    }
}
