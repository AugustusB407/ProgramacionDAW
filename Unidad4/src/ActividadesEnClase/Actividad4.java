package ActividadesEnClase;

public class Actividad4 {
        public static void main(String[] args) {

    int[][] resultado = null;
    
    int[][] a = { 
        {2, 0, 1}, 
        {3, 0, 0}, 
        {5, 1, 1} 
    };
    
    int[][] b = { 
        {1, 0, 1}, 
        {1, 2, 1}, 
        {1, 1, 0} 
    };
    
    resultado = multiplicarMatrices(a, b);
    
    for (int i = 0; i < resultado.length; i++) {
        for (int j = 0; j < resultado[i].length; j++) {
            System.out.print(resultado[i][j] + ", ");
        }
        System.out.println();
    }
}

public static int[][] multiplicarMatrices(int[][] a, int[][] b) {
    int[][] c = {
        {0, 0, 0},
        {0, 0, 0},
        {0, 0, 0}
    };
    
    // Multiplicación de matrices 3x3
    for (int i = 0; i < 3; i++) {         // Recorre filas de 'a'
        for (int j = 0; j < 3; j++) {     // Recorre columnas de 'b'
            for (int k = 0; k < 3; k++) { // Recorre elementos para multiplicar y sumar
                c[i][j] += a[i][k] * b[k][j];
            }
        }
    }
    return c;
}

    }
