package domain;

public class Asistencia extends EventoPartido {
	public enum TipoAsistencia {
	    PASE_LARGO,
	    PASE_AL_HUECO,
	    CENTRO,
	    DE_CABEZA,
	    SAQUE_DE_PUERTA
	}
	
	private TipoAsistencia TipoAsistencia;

	public Asistencia(int minuto, Jugador jugadorInvolucrado, domain.Asistencia.TipoAsistencia tipoAsistencia) {
		super(minuto, jugadorInvolucrado);
		TipoAsistencia = tipoAsistencia;
	}

	public TipoAsistencia getTipoAsistencia() {
		return TipoAsistencia;
	}

	public void setTipoAsistencia(TipoAsistencia tipoAsistencia) {
		TipoAsistencia = tipoAsistencia;
	}
}
