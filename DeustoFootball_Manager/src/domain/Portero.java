package domain;

public class Portero extends Jugador {
    private int numParadas;
    private int golesRecibidos;
    private int pasesCompletados;
    private int pasesTotales;

    public Portero(String nombre, int dorsal, String posicion, int edad, double valoracion, int numParadas, int golesRecibidos, int pasesCompletados, int pasesTotales) {
        super(nombre, dorsal, posicion, edad, valoracion);
        this.numParadas = numParadas;
        this.golesRecibidos = golesRecibidos;
        this.pasesCompletados = pasesCompletados;
        this.pasesTotales = pasesTotales;
    }

    // Getters y setters para las nuevas estadísticas
    public int getNumParadas() {
        return numParadas;
    }

    public int getGolesRecibidos() {
        return golesRecibidos;
    }

    public int getPasesCompletados() {
        return pasesCompletados;
    }

    public int getPasesTotales() {
        return pasesTotales;
    }

	@Override
    public String getPosicionEspecifica() {
        return "Portero";
    }
}