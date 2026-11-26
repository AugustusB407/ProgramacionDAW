package Unidad3.src.Relaciondeejercicio.Actividad1;

public class Pais {

    /*1. Crea una clase llamada País que tenga los parámetros (nombre, población, PIB), con los
        constructores, los correspondientes getter y setters y un método que devuelva el PIB per cápita,
        calculado como el PIB*100000 dividido por la población. En main haz uso de estas funciones.*/

    // Atributos
    private String nombre;
    private double poblacion;
    private double PIB;

    // Constructor con parámetros
    public Pais(String nombre, double poblacion, double PIB) {
        this.nombre = nombre;
        this.poblacion = poblacion;
        this.PIB = PIB;
    }

    // Getters y setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPoblacion() {
        return poblacion;
    }

    public void setPoblacion(double poblacion) {
        this.poblacion = poblacion;
    }

    public double getPIB() {
        return PIB;
    }

    public void setPIB(double PIB) {
        this.PIB = PIB;
    }

    // Método para calcular el PIB per cápita
    public double calcularPIBPerCapita() {
        return (PIB * 100000) / poblacion;
    }
}


