package ActividadesEnClase;

public class Actividad2 {

    public static void imprimeHorario(String[][] horario){
        //Elegir el día (Scanner o valor de 0 a 4 que se corresponde de lunes a viernes)
        int dia=3;
        //Aquí habría un switch que según el día imprime cada columna
        System.out.println("IMPRIMIR LAS ASIGNATURAS DEL DÍA "+dia);
        for(int i=0;i<6;i++){
            System.out.println(horario[i][dia]);
        }
    }
    public static void main(String[] args) {
    String [][] horario1 = {
        {"Lunes:","ENTORNO DE DESARROLLO", "LENUAJE DE MARCAS", "BASE DE DATOS", "SISTEMAS INFORMATICOS", "SISTEMAS INFORMATICOS", "PROGRAMACION"},
        {"Martes:","SISTEMAS INFORMATICOS", "DIGITALIZACION", "IPPE", "SOSTENIBILIDAD", "PROGRAMACION", "PROGRAMACION"},
        {"MIERCOLES:","PROGRAMACION", "PROGRAMACION", "IPPE", "BASE DE DATOS", "BASE DE DATOS", "PROGRAMACION"},
        {"JUEVES:", "LENUAJE DE MARCAS", "LENUAJE DE MARCAS", "BASE DE DATOS","BASE DE DATOS", "PROGRAMACION", "PROGRAMACION"},
        {"VIERNES:", "SISTEMAS INFORMATICOS", "SISTEMAS INFORMATICOS", "BASE DE DATOS", "PROGRAMACION", "PROGRAMACION", "IPPE"}
    };
    imprimeHorario(horario1);
    }

}