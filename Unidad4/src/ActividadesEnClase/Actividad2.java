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
        {       "Lunes",              "Martes",             "Miercoles",            "Jueves",                  "Viernes"},
        {"ENTORNO DE DESARROLLO", "SISTEMAS INFROMATICOS",  "PROGRAMACION",     "LENGUAJE DE MARCAS",     "SISTEMAS INFORMATICOS"   },
        {"LENUAJE DE MARCAS",     "DIGITALIZACION",         "PROGRAMACION",     "LENGUAJE DE MARCAS",     "SISTEMAS INFORMATICOS"   },
        {"BASE DE DATOS",         "IPE",                    "IPPE",             "BASE DE DATOS",          "BASE DE DATOS"           },
        {"RECREO",                "RECREO",                 "RECREO",           "RECREO",                 "RECREO"                  },
        {"SISTEMAS INFROMATICOS", "SOSTENIBILIDAD",         "BASE DE DATOS",    "BASE DE DATOS",          "ENTORNO DE DESARROLLO"   },
        {"SISTEMAS INFROMATICOS", "PROGRAMACION",           "BASE DE DATOS",    "PROGRAMACION",           "ENTORNO DE DESARROLLO"   },    
        {"PROGRAMACION",          "PROGRAMACION",           "PROGRAMACION",     "PROGRAMACION",           "IPPE"                    },
    };
    imprimeHorario(horario1);
    }

}
    