package Unidad3.src.Examen.Actividad1.Avtividad3;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;

public class Mezclador {
public static void main(String[] args) throws Exception {
        Scanner teclado = new Scanner(System.in);

        // Pedimos las tres rutas por teclado
        System.out.println("Ruta del primer fichero:");
        String ruta1 = teclado.nextLine();
        System.out.println("Ruta del segundo fichero:");
        String ruta2 = teclado.nextLine();
        System.out.println("Ruta del directorio de destino:");
        String destino = teclado.nextLine();
        teclado.close();

        // Sacamos el nombre de cada fichero sin la extensión (A.txt -> A)
        String nombre1 = new File(ruta1).getName().replace(".txt", "");
        String nombre2 = new File(ruta2).getName().replace(".txt", "");

        // Creamos el fichero nuevo en el destino con el nombre A_B.txt
        BufferedWriter bw = new BufferedWriter(new FileWriter(new File(destino, nombre1 + "_" + nombre2 + ".txt")));

        // Copiamos el primer fichero, línea a línea
        Scanner leer1 = new Scanner(new File(ruta1));
        while (leer1.hasNextLine()) {
            bw.write(leer1.nextLine());
            bw.newLine();
        }
        leer1.close();

        // Copiamos el segundo fichero a continuación, en el mismo fichero de salida
        Scanner leer2 = new Scanner(new File(ruta2));
        while (leer2.hasNextLine()) {
            bw.write(leer2.nextLine());
            bw.newLine();
        }
        leer2.close();

        // Cerramos el fichero de salida para que se guarde todo
        bw.close();
}
}

