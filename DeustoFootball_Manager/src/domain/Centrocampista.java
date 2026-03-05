package domain;

public class Centrocampista extends Jugador {
    private int asistenciasRealizadas;
    private int pasesCompletados;
    private int pasesTotales;
    private double distanciaRecorrida;

    public Centrocampista(String nombre, int dorsal, String posicion, int edad, double valoracion,
                            int asistenciasRealizadas, int pasesCompletados, int pasesTotales, double distanciaRecorrida) {
        super(nombre, dorsal, posicion, edad, valoracion);
        this.asistenciasRealizadas = asistenciasRealizadas;
        this.pasesCompletados = pasesCompletados;
        this.pasesTotales = pasesTotales;
        this.distanciaRecorrida = distanciaRecorrida;
    }

    // Getters y setters para las nuevas estadísticas
    public int getAsistenciasRealizadas() {
        return asistenciasRealizadas;
    }

    public int getPasesCompletados() {
        return pasesCompletados;
    }

    public int getPasesTotales() {
        return pasesTotales;
    }

    public double getDistanciaRecorrida() {
        return distanciaRecorrida;
    }

    @Override
    public String getPosicionEspecifica() {
        return "Centrocampista";
    }
}
