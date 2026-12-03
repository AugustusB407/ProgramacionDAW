package Unidad3.src.Examen.Actividad1.Actividad2;

public class Hechizo {
    private String nombre;
    private int potencia;

    public Hechizo(String nombre, int min, int max) {
        this.nombre = nombre;
        this.potencia = (int) (Math.random() * (max - min + 1)) + min;
    }

    public String getNombre() { 
        return nombre; }
    public void setNombre(String nombre) { 
        this.nombre = nombre; }

    public int getPotencia() { 
        return potencia; }
    public void setPotencia(int potencia) { 
        this.potencia = potencia; }

    public void imprimirDatos() {
        System.out.println("Hechizo: " + nombre + " (Potencia: " + potencia + ")");
    }
}


