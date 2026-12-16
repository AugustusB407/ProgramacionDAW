package RelacionDeEjercicios.Actividad6;


import java.util.Scanner;

public class Palindromo {

    // Elimina los espacios de una frase.
    public static String quitarEspacios(String frase) {

        return frase.replace(" ", "");
    }

    // Comprueba si la frase se lee igual de izquierda a derecha.
    public static boolean comprobar(String frase) {

        // Convierte las letras a minúsculas.
        frase = frase.toLowerCase();

        // Cambia las vocales con tilde por vocales sin tilde.
        frase = frase.replace("á", "a");
        frase = frase.replace("é", "e");
        frase = frase.replace("í", "i");
        frase = frase.replace("ó", "o");
        frase = frase.replace("ú", "u");

        frase = quitarEspacios(frase);

        // Compara las letras desde los extremos hacia el centro.
        for (int i = 0; i < frase.length() / 2; i++) {

            if (frase.charAt(i) != frase.charAt(frase.length() - 1 - i)) {

                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("Introduce una frase: ");

        String frase = entrada.nextLine();

        if (comprobar(frase)) {

            System.out.println("La frase es palindroma.");

        } else {

            System.out.println("La frase no es palindroma.");
        }

        entrada.close();
    }
}
