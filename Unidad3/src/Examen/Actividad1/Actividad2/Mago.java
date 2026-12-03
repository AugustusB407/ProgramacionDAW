package Unidad3.src.Examen.Actividad1.Actividad2;

public class Mago {
    private String nombre;
    private int vida;
    private Hechizo hechizo;

    //Constructor vacío
    public Mago() {
        this.nombre = "Sin nombre";
        this.vida = 100;
        this.hechizo = new Hechizo("Básico", 5, 10);
    }

    //Constructor con parámetros
    public Mago(String nombre, Hechizo hechizo) {
        this.nombre = nombre;
        this.vida = 100;
        this.hechizo = hechizo;
    }

    //Constructor de copia
    public Mago(Mago otro) {
        this.nombre = otro.nombre;
        this.vida = otro.vida;
        this.hechizo = otro.hechizo;
    }

    public void recibirDaño(int daño) {
        this.vida = daño;
        if (this.vida < 0) {
            this.vida = 0;
        }
    }
    //Generando los getters y setters
    public String getNombre() { 
        return nombre; }
    public void setNombre(String nombre) { 
        this.nombre = nombre; }

    public int getVida() { 
        return vida; }
    public void setVida(int vida) { 
        this.vida = vida; }

    public Hechizo getHechizo() { 
        return hechizo; }
    public void setHechizo(Hechizo hechizo) { 
        this.hechizo = hechizo; }

    public void imprimirDatos() {
        System.out.println("Mago: " + nombre + " | Vida: " + vida + " | Hechizo: " + hechizo.getNombre());
    }
}