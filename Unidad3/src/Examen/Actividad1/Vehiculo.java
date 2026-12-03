package Unidad3.src.Examen.Actividad1;

public class Vehiculo {
     //Atributos
    private String modelo;
    private String matricula;
    private int  codigoVehiculo;
    private Cliente cliente;
    private Siniestro siniestro;
    private Poliza poliza;      

    //Creamos los Constructor con parámetros
    public Vehiculo(String modelo, int codigoVehiculo, String matricula, Cliente cliente, Siniestro siniestro,  Poliza poliza) {
        this.modelo = modelo;
        this.codigoVehiculo = codigoVehiculo;
        this.matricula = matricula;
        this.cliente = cliente;
        this.siniestro= siniestro;
        this.poliza = poliza;
    }

    //Crear los getters y setters
    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public int getCodigoVehiculo() {
        return codigoVehiculo;
    }

    public void setCodigoVehiculo(int codigoVehiculo) {
        this.codigoVehiculo = codigoVehiculo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Siniestro getSiniestro() {
        return siniestro;
    }

    public void setSiniestro(Siniestro siniestro) {
        this.siniestro = siniestro;
    }

    public Poliza getPoliza() {
        return poliza;
    }

    public void setPoliza(Poliza poliza) {
        this.poliza = poliza;
    }

    @Override
    public String toString() {
        return "Vehiculo [modelo=" + modelo + ", codigoVehiculo=" + codigoVehiculo + ", matricula=" + matricula + ", Cliente=" +cliente+ ", Siniestro=" +siniestro+ ", Poliza" +poliza+ "]";
    }


}
