package domain;

public class Gol extends EventoPartido {
	private boolean enPropiaPuerta;
	private Asistencia asistencia;

	public Gol(int minuto, Jugador jugadorInvolucrado, boolean enPropiaPuerta) {
		super(minuto, jugadorInvolucrado);
		this.enPropiaPuerta = enPropiaPuerta;
		this.asistencia = null;
	}

	public boolean isEnPropiaPuerta() {
		return enPropiaPuerta;
	}

	public void setEnPropiaPuerta(boolean enPropiaPuerta) {
		this.enPropiaPuerta = enPropiaPuerta;
	}
	
	public Asistencia getAsistencia() {
		return asistencia;
	}

	public void setAsistencia(Asistencia asistencia) {
        // Solo asociar si el gol NO es en propia puerta y los minutos coinciden
		if (!this.enPropiaPuerta && asistencia != null && asistencia.getMinuto() == this.getMinuto()) {
			this.asistencia = asistencia;
		} else {
            // Si el gol es en propia o la asistencia no es válida, asegurarse de que sea null
            this.asistencia = null;
        }
	}
}
