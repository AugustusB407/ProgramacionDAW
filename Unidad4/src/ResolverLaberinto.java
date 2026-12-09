public class ResolverLaberinto {
    public static void main(String[] args) {
        char[][] laberinto = {
            {'0', '0', '#', '0'},
            {'#', '0', '#', '0'},
            {'#', '0', '0', '0'},
            {'#', '#', '0', '0'}
            };
        int N = laberinto.length;
        int M = laberinto[0].length;

        int inicioFila = 0;
        int incioColumna = 0;

        int finFila = N - 1;
        int finColumna = N - 1;
    
        int [][] solucion = new int [N][M];

        int x = 0;
        int y = 0;

        if ( resolverDesde (0, 0, laberinto, solucion)){
            imprimir(solucion);
        }

        else{
            System.out.println("No existe camino");
        }
    }

    public static boolean resolverDesde (int x, int y, char[][] laberinto, int[][] solucion){
        
        if
        
        
        
        return false;
    }

    private static void imprimir(int[][] solucion) {
    
    }
}

