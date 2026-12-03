import java.util.Scanner;

public class MatrizEstaticaYDinamico {
    public static void main(String[] args) {
        //matriz estatico
        int[][] matriz = { 
        {2, 4, 1, 2, 2}, 
        {1, 1, 3, 4, 1}, 
        {5, 2, 1, 1, 1},
        {3, 1, 2, 4, 1},
        {5, 2, 3, 5, 4}
    };

    for (int i = 0; i < matriz.length; i++) {
    for (int j = 0; j < matriz[0].length; j++){
        System.out.print(matriz[i][j] + " ");
    }
    System.out.println();
}

    //Matriz dinamico
    int[][] matriz2 = new int[5][5];
    
    Scanner sc = new Scanner(System.in);

    for (int i = 0; i < matriz2.length; i++) {
        for (int j = 0; j < matriz2[j].length; j++){
        matriz2[i][j] = sc.nextInt();
    }
}
}
}
