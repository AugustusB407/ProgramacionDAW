package Unidad3.src.Examen.Actividad1;

public class Poliza {
     //Atributos
    private String caracteristicas;
    private double precio;
    private int  codigoPoliza;        

    //Creamos los Constructor con parámetros
    public Poliza(String caracteristicas, int codigoPoliza, double precio) {
        this.caracteristicas = caracteristicas;
        this.codigoPoliza = codigoPoliza;
        this.precio = precio;
    }

    //Crear los getters y setters
    public String getCaracteristicas() {
        return caracteristicas;
    }

    public void setCaracteristicas(String caracteristicas) {
        this.caracteristicas = caracteristicas;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getCodigoPoliza() {
        return codigoPoliza;
    }

    public void setCodigoPoliza(int codigoPoliza) {
        this.codigoPoliza = codigoPoliza;
    }

    @Override
    public String toString() {
        return "Vehiculo [caracteristicas=" + caracteristicas + ", codigoPoliza=" + codigoPoliza + ", precio=" + precio + "]";
    }

}
