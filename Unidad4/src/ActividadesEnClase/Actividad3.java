package ActividadesEnClase;

public class Actividad3 {
    public static void main(String[] args) {
    //ACTIVIDAD SUMAR MATRICES y mostar el resultado
        int[][] resultado=null;
        //Refuerzo visual de la forma matriz, NO HAY POR QUÉ HACERLO ASÍ, PUEDE SER SEGUIDA
        int[][] a={ {2,0,1},
                    {3,0,0},
                    {5,1,1} };
        int[][] b={{1,0,1},{1,2,1},{1,1,0} };
        resultado=sumaMatrices(a, b);
        for(int i=0;i<resultado.length;i++){
            for(int j=0;j<resultado[i].length;j++){
                System.out.print(resultado[i][j]+", ");
            }
            System.out.println();
        }
    }

    public static int[][] sumaMatrices(int[][] a, int[][] b){
        int[][]c={  {0,0,0},
                    {0,0,0},
                    {0,0,0},};
        //Realiza en c la suma de a y b
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                c[i][j]=a[i][j]+b[i][j];
            }
        }
        return c;
    }
    //Función para multiplicar por 2 cada valor en la posición del vector
    public static int[] multiplica2(int[] vector){
        int[] salida={0,0,0,0};
        for(int i=0;i<vector.length;i++){
            salida[i]=2*vector[i];
        }
        return salida;
    }
    //¡OJO! con esto si se hace sobre el vector como parámetro!!!
    public static void multiplica2bis(int[] vector){
        
        for(int i=0;i<vector.length;i++){
            vector[i]=3*vector[i];
        }
    }
    //Explicación de lo que pasa cuando se pasa un vector frente a un parámetro "normal"
    public static void mutliplica3(int valor){
        valor=3*valor;
    }

    public static int[] copiaVector(int[] vector){
        int[] copia={0,0,0,0,0};
        for(int i=0;i<vector.length;i++){
            copia[i]=vector[i];
        }
        return copia;
    }
}

