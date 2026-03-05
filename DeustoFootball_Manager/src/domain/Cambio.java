package domain;

public class Cambio extends EventoPartido {
	public enum MotivoCambio {
	    TACTICA,
	    LESION,
	    RENDIMIENTO,
	    TARJETA // Para evitar una expulsión
	}

	private Jugador jugadorSaliente; // Jugador que sale
	private MotivoCambio motivoCambio;

	public Cambio(int minuto, Jugador jugadorEntrante, Jugador jugadorSaliente, MotivoCambio motivoCambio) {
		super(minuto, jugadorEntrante); // El 'jugadorInvolucrado' de EventoPartido
		this.jugadorSaliente = jugadorSaliente;
        this.motivoCambio = motivoCambio;
	}

	public Jugador getJugadorSaliente() {
		return jugadorSaliente;
	}

	public void setJugadorSaliente(Jugador jugadorSaliente) {
		this.jugadorSaliente = jugadorSaliente;
	}

	public MotivoCambio getMotivoCambio() {
		return motivoCambio;
	}

	public void setMotivoCambio(MotivoCambio motivoCambio) {
		this.motivoCambio = motivoCambio;
	}
}
