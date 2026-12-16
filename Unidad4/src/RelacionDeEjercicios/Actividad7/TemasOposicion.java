package RelacionDeEjercicios.Actividad7;


import java.util.Scanner;
import java.util.Random;

public class TemasOposicion {

    // Genera cinco temas distintos entre 1 y 65.
    public static int[] generar() {
        Random random = new Random();
        int[] temas = new int[5];

        // Genera un tema y evita que se repita.
        for (int i = 0; i < 5; i++) {
            int numero = random.nextInt(65) + 1;
            boolean repetido = false;
            for (int j = 0; j < i; j++) {
                if (temas[j] == numero) {
                    repetido = true;
                }
            }
            if (repetido == true) {
                i = i - 1;
            } else {
                temas[i] = numero;
            }
        }
        return temas;
    }

    // Busca qué temas generados están entre los estudiados.
    public static int[] comprobar(int[] temas, int[] estudiados) {
        int[] resultado = new int[5];
        int total = 0;
        // Compara cada tema generado con la lista de temas estudiados.
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < estudiados.length; j++) {
                if (temas[i] == estudiados[j]) {
                    resultado[total] = temas[i];
                    total = total + 1;
                }
            }
        }

        // Ordenamos los temas coincidentes.
        for (int i = 0; i < total; i++) {
            for (int j = i + 1; j < total; j++) {
                if (resultado[i] > resultado[j]) {
                    int auxiliar = resultado[i];
                    resultado[i] = resultado[j];
                    resultado[j] = auxiliar;
                }
            }
        }
        return resultado;
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int[] estudiados = {4, 11, 23, 34, 35, 36, 39, 50, 60, 65};
        int[] temas = new int[5];
        boolean generado = false;
        int opcion = 0;
        while (opcion != 3) {

            System.out.println("--- MENU ---");
            System.out.println("1. Generar temas");
            System.out.println("2. Comprobar temas");
            System.out.println("3. Salir");
            System.out.print("Elige una opcion: ");

            opcion = entrada.nextInt();

            if (opcion == 1) {
                temas = generar();
                generado = true;
                System.out.println("Temas generados:");
                for (int i = 0; i < 5; i++) {
                    System.out.print(temas[i] + " ");
                }
                System.out.println();
            } else if (opcion == 2) {
                if (generado == true) {
                    int[] resultado = comprobar(temas, estudiados);
                    boolean hayCoincidencias = false;
                    System.out.print("Temas coincidentes: ");
                    for (int i = 0; i < 5; i++) {
                        if (resultado[i] != 0) {
                            System.out.print(resultado[i] + " ");
                            hayCoincidencias = true;
                        }
                    }
                    if (hayCoincidencias == true) {
                        System.out.println("Enhorabuena.");
                    } else {
                        System.out.println("Lo sentimos, no hay coincidencias.");
                    }
                } else {
                    System.out.println("Primero tienes que generar los temas.");
                }
            } else if (opcion != 3) {
                System.out.println("Opcion incorrecta.");
            }
        }
        System.out.println("Fin del programa.");

        entrada.close();
    }
}
