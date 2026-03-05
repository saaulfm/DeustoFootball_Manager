package domain;

public class Tarjeta extends EventoPartido {
	private String tipoTarjeta; // Roja o amarilla

	public Tarjeta(int minuto, Jugador jugadorInvolucrado, String tipoTarjeta) {
		super(minuto, jugadorInvolucrado);
		this.tipoTarjeta = tipoTarjeta;
	}

	public String getTipoTarjeta() {
		return tipoTarjeta;
	}

	public void setTipoTarjeta(String tipoTarjeta) {
		this.tipoTarjeta = tipoTarjeta;
	}	
}
