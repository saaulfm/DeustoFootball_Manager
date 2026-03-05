package domain;

public class EventoPartido {
	private int minuto;
    private Jugador jugadorInvolucrado;

    public EventoPartido(int minuto, Jugador jugadorInvolucrado) {
        this.minuto = minuto;
        this.jugadorInvolucrado = jugadorInvolucrado;
    }

	public int getMinuto() {
		return minuto;
	}

	public void setMinuto(int minuto) {
		this.minuto = minuto;
	}

	public Jugador getJugadorInvolucrado() {
		return jugadorInvolucrado;
	}

	public void setJugadorInvolucrado(Jugador jugadorInvolucrado) {
		this.jugadorInvolucrado = jugadorInvolucrado;
	}
    
	@Override
    public String toString() {
        return "Minuto " + minuto + ": " + jugadorInvolucrado.getNombre();
    }
}
