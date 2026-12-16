package RelacionDeEjercicios.Actividad2;


import java.util.Scanner;

public class OrdenarNumeros {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Cuantos numeros quieres introducir: ");
        int cantidad = entrada.nextInt();
        int[] numeros = new int[cantidad];

        // Se pide al usuario cada número.
        for (int i = 0; i < cantidad; i++) {
            System.out.print("Introduce un numero: ");
            numeros[i] = entrada.nextInt();
        }

        // Se muestran los números antes de ordenarlos.
        System.out.println("Vector original:");
        for (int i = 0; i < cantidad; i++) {
            System.out.print(numeros[i] + " ");
        }

        // Comparamos los números y los ordenamos de mayor a menor.
        for (int i = 0; i < cantidad; i++) {
            for (int j = i + 1; j < cantidad; j++) {
                if (numeros[i] < numeros[j]) {
                    int auxiliar = numeros[i];
                    numeros[i] = numeros[j];
                    numeros[j] = auxiliar;
                }
            }
        }

        System.out.println("\nVector ordenado:");
        for (int i = 0; i < cantidad; i++) {
            System.out.print(numeros[i] + " ");
        }
        entrada.close();
    }
}
