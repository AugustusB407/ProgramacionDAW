package ActividadesEnClase;

import java.util.Scanner;

public class Actividad5 {
    public static void main(String[] args) {
    //Leer datos en un vector de notas y mostrar el resultado
        double[] notas={0,0,0,0,0,0,0,0,0,0};
        leerDatosVector(notas);
        for(int i =0;i<notas.length;i++){
            System.out.print(notas[i]);
        }
        System.out.println();
        // Calcular la media de un vector de notas
        double[] notas1={8,5,7,9.5,3,2,-3,4,1.2,7.5};
        mediaVector(notas1);
    }
    public static void leerDatosVector(double[] notas){
        Scanner sc=new Scanner(System.in);
        for(int i=0;i<notas.length;i++){
            //LEER POR TECLADO EL VALOR
            System.out.print("Introduce un valor en la posición "+i+": ");
            notas[i]=sc.nextDouble();
        }
    }

    public static void mediaVector(double[] notas){
        double maximo=0,minimo=0;
        for(int i=0;i<notas.length;i++){
            if(i==0){//Valor inicial para máximo y mínimo
                maximo=notas[i];
                minimo=notas[i];
            }
            else{
                if(notas[i]>maximo){
                    maximo=notas[i];
                }
                if(notas[i]<minimo){
                    minimo=notas[i];
                }
                
            }
        }
        //Mostrar el mínimo y máximo
        System.out.println("El máximo es: "+maximo+" y el minomo: "+minimo);
    }
}
