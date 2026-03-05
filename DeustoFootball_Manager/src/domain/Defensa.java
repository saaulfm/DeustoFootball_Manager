package domain;

public class Defensa extends Jugador {
    private int balonesRecuperados;
    private int entradasExitosas;
    private int duelosGanados;
    private int tarjetasRecibidas;

    public Defensa(String nombre, int dorsal, String posicion, int edad, double valoracion, int balonesRecuperados, int entradasExitosas, int duelosGanados, int tarjetasRecibidas) {
        super(nombre, dorsal, posicion, edad, valoracion);
        this.balonesRecuperados = balonesRecuperados;
        this.entradasExitosas = entradasExitosas;
        this.duelosGanados = duelosGanados;
        this.tarjetasRecibidas = tarjetasRecibidas;
    }

    // Getters y setters para las nuevas estadísticas
    public int getBalonesRecuperados() {
        return balonesRecuperados;
    }

    public int getEntradasExitosas() {
        return entradasExitosas;
    }

    public int getDuelosGanados() {
        return duelosGanados;
    }

    public int getTarjetasRecibidas() {
        return tarjetasRecibidas;
    }

    @Override
    public String getPosicionEspecifica() {
        return "Defensa";
    }
}