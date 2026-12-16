package RelacionDeEjercicios.Actividad4;


import java.util.Scanner;

public class Bonoloto {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        // Estos son los números correctos.
        int[] correctos = {5, 12, 18, 23, 31, 44};
        int[] usuario = new int[6];
        int aciertos = 0;

        // Se pide al usuario que introduzca seis números.
        for (int i = 0; i < 6; i++) {
            System.out.print("Introduce un numero: ");
            usuario[i] = entrada.nextInt();
        }

        // Comparamos cada número del usuario con los correctos.
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 6; j++) {
                if (usuario[i] == correctos[j]) {
                    aciertos = aciertos + 1;
                }
            }
        }

        System.out.println("Has tenido " + aciertos + " aciertos.");
        entrada.close();
    }
}
