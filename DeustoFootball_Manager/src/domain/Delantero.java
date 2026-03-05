package domain;

public class Delantero extends Jugador {
    private int golesAnotados;
    private int numAsistencias;
    private int tirosPuerta;
    private int ocasionesCreadas;

    public Delantero(String nombre, int dorsal, String posicion, int edad, double valoracion, int golesAnotados, int numAsistencias, int tirosPuerta, int ocasionesCreadas) {
        super(nombre, dorsal, posicion, edad, valoracion);
        this.golesAnotados = golesAnotados;
        this.numAsistencias = numAsistencias;
        this.tirosPuerta = tirosPuerta;
        this.ocasionesCreadas = ocasionesCreadas;
    }

    // Getters y setters para las nuevas estadísticas
    public int getGolesAnotados() {
        return golesAnotados;
    }

    public int getNumAsistencias() {
        return numAsistencias;
    }

    public int getTirosPuerta() {
        return tirosPuerta;
    }

    public int getOcasionesCreadas() {
        return ocasionesCreadas;
    }

    @Override
    public String getPosicionEspecifica() {
        return "Delantero";
    }
}
