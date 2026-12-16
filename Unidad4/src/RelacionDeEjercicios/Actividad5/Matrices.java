package RelacionDeEjercicios.Actividad5;


import java.util.Scanner;
import java.util.Random;

public class Matrices {

    // Calcula los resultados a partir de las dos matrices.
    public static int[][] calcular(int[][] matriz1, int[][] matriz2, int filas) {
        int[][] resultado = new int[filas][3];

        // Cada columna usa una operación distinta.
        for (int i = 0; i < filas; i++) {
            resultado[i][0] = matriz1[i][0] + matriz2[i][0];
            resultado[i][1] = matriz1[i][1] * matriz2[i][1];
            resultado[i][2] = (matriz1[i][2] + matriz2[i][2]) / 2;
        }
        return resultado;
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Random random = new Random();
        System.out.print("Introduce el numero de filas: ");
        int filas = entrada.nextInt();
        int[][] matriz1 = new int[filas][3];
        int[][] matriz2 = new int[filas][3];

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < 3; j++) {
                matriz1[i][j] = random.nextInt(10) + 1;
                matriz2[i][j] = random.nextInt(10) + 1;
            }
        }

        int[][] resultado = calcular(matriz1, matriz2, filas);
        System.out.println("\nResultado:");

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(resultado[i][j] + " ");
            }
            System.out.println();
        }
        entrada.close();
    }
}
