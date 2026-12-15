import java.util.Scanner;

public class App {



     public static int digitos(int n) {
    // Caso base: tiene un solo dígito
    if (n < 10) { 
        return 1;
    }
    // Dividimos entre 10 si tiene mas de un digito
    return 1 + digitos(n / 10);
}

    public static void main(String[] args) throws Exception {
    


    }
}
