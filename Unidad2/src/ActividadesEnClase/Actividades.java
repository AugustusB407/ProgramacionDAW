import java.lang.runtime.SwitchBootstraps;
import java.security.PublicKey;
import java.text.ListFormat.Style;
import javax.swing.plaf.basic.BasicInternalFrameTitlePane.SystemMenuBar;
import java.util.Scanner;

public class Actividades {


    // METODOS

    public static void imprimir(String cadena, int variable) {
        System.out.println(cadena + variable);
    }

    public static int sumar(int a, int b) {
        return a + b;
    }

    public static int suma(int a, int b, int c) {
        return a + b + c;
    }

    public static double suma(double a, double b) {
        return a + b;
    }

    public static int maximo(int valor1, int valor2) {
        if (valor1 >= valor2) {
            return valor1;
        }
        return valor2;
    }

    //Actividad 13
    /*  Crea un procedimiento para calcular el área y volumen de un cilindro (2*PI*(altura+radio), PI*radio2*altura) PI será una constante global*/
    public static double calcularAreaCilindro(double radio, double altura) {
        return 2 * PI * radio * (radio + altura);
    }
    public static double calcularVolumenCilindro(double radio, double altura) {
        return PI * radio * radio * altura;
    }

     //Variables globales
    static int valorJ=3;
    final static double PI=3.14159;

    //Actividad 14
    /*Crear las funciones esPar, esDivisible2y3 y un procedimiento para imprimir los números pares divisibles por 2 y 3 que hay entre 1 y 20 */
    public static boolean esPar(int numero){
        boolean algo;
        if(numero%2==0) algo= true;
        else{ algo= false;}
        return algo;
    }
    public static boolean esDivisible2y3(int numero){
        if(numero%2==0 && numero%3==0){
            return true;
        }
        else{ return false;}
    }
    public static void imprimirNUmeros(int inicio,int fin){
        for(int i=inicio;i<=fin;i++){
            if(esPar(i) && esDivisible2y3(i)){
                System.out.print(i+", ");
            }
        }
        System.out.println();
    }

    //Actividad 15
    /*Función que devuelve la cantidad de dígitos de un número entero positivo. Ej: 37 tiene 2 dígitos */
    public static int digitos(int n) {
    // Caso base: tiene un solo dígito
    if (n < 10) { 
        return 1;
    }
    // Dividimos entre 10 si tiene mas de un digito
    return 1 + digitos(n / 10);
}

     //Actividad 16
    /*Función que devuelve la suma de los números naturales desde 1 hasta N. Compara el código con el que se obtendría iterativo.*/
    public static int suma(int n) {
    // Caso base
    if (n == 1) {
        return 1;
    }
    // Llamada recursiva
    return n + suma(n - 1);
}
    //Actividad 17 
    /* Función que calcula ab usando recursividad. Recordad que a^b=a*a^b-1*/
    public static int potencia(int a, int b) {
    // Caso base
    if ( b == 0) {
        return 1;
    }
    // Llamada recursiva
    return a*potencia(a, b - 1);
}

    //Actividad 18
    /*Explica con la pila de recursividad el método recursivo para pasar un número decimal a binario para el número 135 */
    private static String convertirABinario(int num) {    
    if (num == 0) {        
        return "";    
    } 
    else {        
        return convertirABinario(num / 2) + (num % 2);    
    } 


    /**+para pasar un numero decimal en bunario hay que dividirlo entre 2 hasta llegar a 0 
     
    (135) → resto 1
    (67)  → resto 1
    (33)  → resto 1
    (16)  → resto 0
    (8)   → resto 0
    (4)   → resto 0
    (2)   → resto 0
    (1)   → resto 1
    (0)   → termina

    La función vuelve hacia atrás, juntando los restos en orden: 10000111
    */
}


public static void Actividad1 (){
    //1. Números aleatorios, división, media, potencia y raíces
int min = 1, max = 10;

int aleatorio1 = (int) (Math.random() * (max - min + 1)) + min;
int aleatorio2 = (int) (Math.random() * (max - min + 1)) + min;

// Realizar las operaciones
double division = (double) aleatorio1 / aleatorio2;
double media = (aleatorio1 + aleatorio2) / 2.0;

System.out.println("Los números generados son: "
        + aleatorio1 + " y " + aleatorio2);

System.out.println("La división es: " + division);
System.out.println("La media es: " + media);
System.out.println("La potencia vale: "+ Math.pow(aleatorio1, aleatorio2));

System.out.println("La raíz cuadrada del primer número es: "+ Math.sqrt(aleatorio1));

System.out.println("La raíz cuadrada del segundo número es: "+ Math.sqrt(aleatorio2));
}
public static void Actividad2 (){
     /*¿Cómo sabemos si un número es
    divisible por 2 y por 3?
    */
    
  int numero = 5;

if (numero % 2 == 0 && numero % 3 == 0) {
    System.out.println("Divisible por 2 y por 3");
} else if (numero % 2 == 0) {
    System.out.println("Divisible por 2, pero no por 3");
} else if (numero % 3 == 0) {
    System.out.println("Divisible por 3, pero no por 2");
} else {
    System.out.println("No es divisible ni por 2 ni por 3");
}
}
public static void Actividad3 (){
    //Definir las variables a,b,c
Scanner sc = new Scanner(System.in);

System.out.println("Introduce a, b y c:");
int a = sc.nextInt();
int b = sc.nextInt();
int c = sc.nextInt();

double x1, x2;
int discriminante = b * b - 4 * a * c;

if (a == 0) {
    System.out.println("El coeficiente a no puede ser 0");
} else if (discriminante < 0) {
    System.out.println("No hay soluciones reales");
} else if (discriminante == 0) {
    x1 = -b / (2.0 * a);
    System.out.println("La única solución es: " + x1);
} else {
    x1 = (-b + Math.sqrt(discriminante)) / (2.0 * a);
    x2 = (-b - Math.sqrt(discriminante)) / (2.0 * a);

    System.out.println("La primera solución es: " + x1);
    System.out.println("La segunda solución es: " + x2);
}
}
public static void Actividad4 (){
     /*Haz un programa que nos pide una nota y nos indica la calificación
    (sobresaliente, notable, bien, aprobado, suspenso, nota incorrecta). 
    Haz el programa con ifelse y luego con switch
    */

    //Definir el numero

System.out.println("Introduce la nota (0 a 10):");
double nota = sc.nextDouble();

if (nota < 0 || nota > 10) {
    System.out.println("Nota incorrecta");
} else if (nota < 5) {
    System.out.println("Suspenso");
} else if (nota < 6) {
    System.out.println("Aprobado");
} else if (nota < 7) {
    System.out.println("Bien");
} else if (nota < 9) {
    System.out.println("Notable");
} else {
    System.out.println("Sobresaliente");
}
}
public static void Actividad5 (){
    /*Haz un programa que solicita el día, mes y año y comprueba si es válido. 
Para el año hay que ver si el 29 es válido por ser bisiesto. 
Un año es bisiesto si: (anio % 4 == 0 && anio % 100 != 0) || (anio % 400 == 0) */

// Scanner sc = new Scanner(System.in);
  Scanner sc =new Scanner(System.in);
        int dia, mes, anio;
        System.out.println("Introuce el dia mes año");
        dia=sc.nextInt();
        mes=sc.nextInt();
        anio=sc.nextInt(); sc.nextLine();

        if((dia>0 && dia <=31) && (mes>0 && mes <=12)){
            if(dia==29 && mes==2){//Comprobar si el año es bisiesto
                if((anio % 4 == 0 && anio % 100 != 0) || (anio % 400 == 0)){
                    System.out.println("La fecha es correcta");    
                }
                else{
                    System.out.println("La fecha es incorrecta");        
                }
            } 
            else{
                System.out.println("La fecha es correcta");
            }
        }
        else{
            System.out.println("La fecha es incorrecta");
        }
}
public static void Actividad6 (){
    // Desarrolla un programa que muestre los números entre 50 y 200 que son múltiplos de 2 y 3

for (int i = 50; i <= 200; i++) {
            if (i % 2 == 0 && i % 3 == 0) {
                System.out.println(i);
            }
        }

}
public static void Actividad7 (){
     //Desarrolla un programa que calcule el factorial del número introducido. 
    // Ej: 4!= 4*3*2*1
     Scanner sc = new Scanner(System.in);
        System.out.println("Introduce el número mayor que 0: ");
        while(!sc.hasNextInt()){
            System.out.println("Has introducido un numero incorrecto. Intena de nuevo: ");
            sc.nextLine();
        }
        int numero=sc.nextInt();
        int producto=1;
        for(int i=numero;i>=1;i--){
            producto=producto*i;
        }
        System.out.println("El factorial de "+numero+" es: "+producto);
        sc.close();

}
public static void Actividad8 (){
      /**Desarrolla un programa que muestre la edad
    máxima y mínima de un grupo de alumnos que se
    introduzca hasta escribir -1. ¿Cómo guardo el
    primer caso? Usa un contador */

    int numero;
    int maximo = 0;
    int minimo = 0;
    int contador = 0;
    int contAdultos=0;
    int suma=0;
    int total;

     //Variable para lectura de teclado
    Scanner sc=new Scanner(System.in);

     //Repetir hasta leer -1
    do{
        System.out.println("Escribe la edad: ");
        numero= sc.nextInt(); sc.nextLine();
        if (contador ==0){
            maximo=numero;
            minimo=numero;
            contador++;
       }
       if (numero>maximo){
        maximo=numero;
       }
       if(numero<minimo && numero!=-1){
        minimo=numero;
       }
       if (numero!=-1){
        suma=suma +numero;
        total++;
       }
        if (numero>=18){
            contAdultos++;
        }
    
    }while(numero!=-1);
    System.out.println("El máximo es: "+maximo);
    System.out.println("El mínimo es: "+minimo);
    System.out.println("El número de alumnos introducido es: "+total);
    System.out.println("De los cuales adultos son: "+contAdultos);
    System.out.println("La suma de las edades es: "+suma);
    System.out.println("El promedio de edad es: "+(suma/(double)total));

}
public static void Actividad9 (){
      /** Desarrolla un programa que trate de adivinar el número
    aleatorio entre 1 y 100, de manera que vaya indicando si
    has introducido un número mayor o menor al correcto y
    cuente el número de intentos.
    */

        Scanner sc = new Scanner(System.in);
        int aleatorio = (int) (Math.random() * 100) + 1;
        int intento;
        int intentos = 0;

        do {
            System.out.println("Adivina el numero entre 1 y 100:");
            intento = sc.nextInt();
            intentos++;

            if (intento < aleatorio) {
                System.out.println("El numero correcto es mayor");
            } else if (intento > aleatorio) {
                System.out.println("El numero correcto es menor");
            } else {
                System.out.println("Correcto. Sus intentos: " + intentos);
            }

        } while (intento != aleatorio);
}
public static void Actividad10 (){
        /**Desarrolla un programa que simule una calculadora
    según la opción introducida a modo de menú: (sumar,
    restar, multiplicar, dividir o -1). Si no se introduce -1 pedirá
    los operandos, mostrará el resultado */

  Scanner sc = new Scanner(System.in);

// Mostramos el menú
System.out.println("1. Sumar");
System.out.println("2. Restar");
System.out.println("3. Multiplicar");
System.out.println("4. Dividir");
System.out.println("-1. Salir");

// Pedimos la opción al usuario
System.out.print("Elige una opción: ");
int opcion = sc.nextInt();

// Si no quiere salir, pedimos los números
if (opcion != -1) {
    System.out.print("Introduce el primer número: ");
        double num1 = sc.nextDouble();

    System.out.print("Introduce el segundo número: ");
        double num2 = sc.nextDouble();

// Realizamos la operación elegida
 switch (opcion) {
    case 1:
        System.out.println("Resultado: " + (num1 + num2));
        break;

    case 2:
        System.out.println("Resultado: " + (num1 - num2));
        break;

    case 3:
        System.out.println("Resultado: " + (num1 * num2));
        break;

    case 4:
        System.out.println("Resultado: " + (num1 / num2));
        break;

    default:
        System.out.println("Opción incorrecta");
    }
}
}
public static void Actividad11 (){
    //Algoritmo MCD
    Scanner sc = new Scanner(System.in);
    System.out.println("Dime el a");
    int a=sc.nextInt();
    System.out.println("Dime el b");
    int b=sc.nextInt();
    int resto;
    

    // Introducimos a y b como valores absolutos
    a = Math.abs(a);
    b = Math.abs(b);

   // Calculamos 
    while (b != 0){
        resto= a%b;
        a=b;
        b=resto;
  }
    System.out.println("El MCD es: "+a);

     //Algoritmo MCM
    System.out.println("Dime el a");
    int a1=sc.nextInt();
    System.out.println("Dime el b");
    int b1=sc.nextInt();  
    int mayor;
    int mcm;

    //Calculamos las frormulas
    mayor=Math.max(a1 , b1);
    mcm=mayor;

    while ((mcm % a1 !=0) || (mcm % b1 !=0)) {
        mcm = mcm + mayor;
    }
    System.out.println("El mcm es: "+mcm);
}
public static void Actividad12 (){

    /*Desarrolla el programa que muestra las tablas de multiplicar del 1 al 10 */
    
    for (int i = 1; i <= 10; i++) {

        System.out.println("Tabla del " + i);

    for (int j = 1; j <= 10; j++) {
        System.out.println(i + " x " + j + " = " + (i * j));
    }
    }
}
   

public static void main(String[] args) {
    

    double radio = 3;
    double altura = 5;

    System.out.println("Area: " + calcularAreaCilindro(radio, altura));
    System.out.println("Volumen: " + calcularVolumenCilindro(radio, altura));


}
}

