public class Main {
    public static void main(String[] args) {

        Racional x = new Racional();
        Racional y = new Racional();

        x.asignaNumerador(1);
        x.asignaDenominador(2);

        y.asignaNumerador(3);
        y.asignaDenominador(4);

        System.out.print("X = ");
        x.imprimirRacional();

        System.out.print("Y = ");
        y.imprimirRacional();

        Racional resultado;

        resultado = x.suma(y);
        System.out.print("Suma = ");
        resultado.imprimirRacional();

        resultado = x.resta(y);
        System.out.print("Resta = ");
        resultado.imprimirRacional();

        resultado = x.producto(y);
        System.out.print("Producto = ");
        resultado.imprimirRacional();

        resultado = x.division(y);
        System.out.print("Division = ");

        if (resultado != null) {
            resultado.imprimirRacional();
        }

        System.out.println("¿Son iguales? " + x.esIgual(y));
    }
}
