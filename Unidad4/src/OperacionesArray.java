public class OperacionesArray {
    public static void imprimeVector(int[] vector[]){
        IO.print("Vector copiado: ");
        for(int i=0;i<vector.length;i++){
            System.out.print(vector[i]+ ", ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        //Vector orignial
        int [] vector =  {2,3,5,7,8,2};

        //Practica: copiar un vector ya existente
        int [] copia = new int [vector.length];
        for (int i = 0; i< copia.length; i++){
            copia[i] = vector[i];
        }

        //Mostrar la copia
        IO.print("Vector copiado: ");
        for(int i=0;i<copia.length;i++){
            System.out.print(copia[i]+ ", ");
        }
        System.out.println();
        //Insertar un nuevo elemento en el vector
        int [] vector2 = new int [vector.length];
        for (int i = 0; i< vector2.length; i++){
            vector2[i] = vector[i];
        }
        vector2[vector2.length-1] = 34;

        //Mostrar el vector con 1 mas
        imprimeVector(vector2);

        //Actividad: Quitar todas las repeticiones de un numero en el vector. Por ejemplo 2
        int contador = 0;
        int buscar = 2;
        for (int i=0;i<vector.length; i++){
            if (vector[i] ==buscar){contador++;}
        }
        //Crear el nuevo vector
        int []

    }
}
