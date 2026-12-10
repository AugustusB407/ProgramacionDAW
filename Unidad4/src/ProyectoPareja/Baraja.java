package ProyectoPareja;

public class Baraja {
    int AS;
    int Reina = 10;
    int Jota = 10;
    int Rey = 10;
    int[] Numericas = {2, 3, 4, 5, 6, 7, 8, 9, 10};

    //constructor
    public Baraja() {}

    //constructor con parametros
    public Baraja(int AS, int Reina, int Jota, int Rey, int[] Numericas) {
        this.AS = AS;
        this.Reina = Reina;
        this.Jota = Jota;
        this.Rey = Rey;
        this.Numericas = Numericas;
    }

    public int getAS() {
        return AS;
    }

    public void setAS(int aS) {
        AS = aS;
    }

    public int getReina() {
        return Reina;
    }

    public void setReina(int reina) {
        Reina = reina;
    }

    public int getJota() {
        return Jota;
    }

    public void setJota(int jota) {
        Jota = jota;
    }

    public int getRey() {
        return Rey;
    }

    public void setRey(int rey) {
        Rey = rey;
    }

    public int[] getNumericas() {
        return Numericas;
    }

    public void setNumericas(int[] numericas) {
        Numericas = numericas;
    }




    
}
