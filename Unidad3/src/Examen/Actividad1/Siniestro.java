package Unidad3.src.Examen.Actividad1;

public class Siniestro {
    private int ColisionMultiple;
    private int AdelntamientoInebido;
    private int codigoSiniestro;
    private int ExcesoVelocidad;      

    //Creamos los Constructor con parámetros
    public Siniestro(int ColisionMultiple, int AdelntamientoInebido, int codigoSiniestro, int ExcesoVelocidad) {
        this.ColisionMultiple = ColisionMultiple;
        this.AdelntamientoInebido = AdelntamientoInebido;
        this.codigoSiniestro = codigoSiniestro;
        this.ExcesoVelocidad = ExcesoVelocidad;
    }

    //Crear los getters y setters
    public int getColisionMultiple() {
        return ColisionMultiple;
    }

    public void setColisionMultiple(int colisionMultiple) {
        ColisionMultiple = colisionMultiple;
    }

    public int getAdelntamientoInebido() {
        return AdelntamientoInebido;
    }

    public void setAdelntamientoInebido(int adelntamientoInebido) {
        AdelntamientoInebido = adelntamientoInebido;
    }

    public int getCodigoSiniestro() {
        return codigoSiniestro;
    }

    public void setCodigoSiniestro(int codigoSiniestro) {
        this.codigoSiniestro = codigoSiniestro;
    }

    public int getExcesoVelocidad() {
        return ExcesoVelocidad;
    }

    public void setExcesoVelocidad(int excesoVelocidad) {
        ExcesoVelocidad = excesoVelocidad;
    }

    @Override
    public String toString() {
        return "Siniestro [ColisionMultiple=" + ColisionMultiple + ", AdelntamientoInebido=" + AdelntamientoInebido + ", codigoSiniestro=" + codigoSiniestro + ", ExcesoVelocidad=" + ExcesoVelocidad +"]";
    }

}
