package domain;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Partido {
	private Equipo local;
    private Equipo visitante;
    private int golesLocal;
    private int golesVisitante;
    private List<EventoPartido> eventos;
    private Set<Jugador> jugadoresConAmarilla;
    private Set<Jugador> jugadoresExpulsados; 
    private int cambiosRealizadosLocal; 
    private int cambiosRealizadosVisitante; 

    public Partido(Equipo local, Equipo visitante) {
        this.local = local;
        this.visitante = visitante;
        this.eventos = new ArrayList<>();
        this.jugadoresConAmarilla = new HashSet<>();
        this.jugadoresExpulsados = new HashSet<>();
        this.cambiosRealizadosLocal = 0;
        this.cambiosRealizadosVisitante = 0;
    }

	public Equipo getLocal() {
		return local;
	}

	public void setLocal(Equipo local) {
		this.local = local;
	}

	public Equipo getVisitante() {
		return visitante;
	}

	public void setVisitante(Equipo visitante) {
		this.visitante = visitante;
	}

	public int getGolesLocal() {
		return golesLocal;
	}

	public void setGolesLocal(int golesLocal) {
		this.golesLocal = golesLocal;
	}

	public int getGolesVisitante() {
		return golesVisitante;
	}

	public void setGolesVisitante(int golesVisitante) {
		this.golesVisitante = golesVisitante;
	}

	public List<EventoPartido> getEventos() {
		return eventos;
	}

	public void setEventos(List<EventoPartido> eventos) {
		this.eventos = eventos;
	}
    
	// Método para agregar evento del partido
	public void agregarEvento(EventoPartido evento) {
        eventos.add(evento);
    }

	// Método para actualizar el marcador del partido
    public void actualizarMarcador(String equipo, int goles) {
        if (equipo.equals(local.getNombre())) {
            golesLocal += goles;
        } else if (equipo.equals(visitante.getNombre())) {
            golesVisitante += goles;
        }
    }
    
    // Métodos para manejar los cambios
    public int getCambiosRealizadosLocal() {
        return cambiosRealizadosLocal;
    }

    public int getCambiosRealizadosVisitante() {
        return cambiosRealizadosVisitante;
    }

    public void registrarCambio(Equipo equipo) {
        if (equipo == local) {
            cambiosRealizadosLocal++;
        } else if (equipo == visitante) {
            cambiosRealizadosVisitante++;
        }
    }
    
    // Método para obtener el resultado final del partido
    public String getResultado() {
        return local.getNombre() + " " + golesLocal + " - " + golesVisitante + " " + visitante.getNombre();
    }
    
    @Override
    public String toString() {
        return "Partido: " + local.getNombre() + " vs " + visitante.getNombre();
    }
    
    // Nuevos métodos para manejar las amarillas
    public void addJugadorConAmarilla(Jugador jugador) {
        this.jugadoresConAmarilla.add(jugador);
    }

    public boolean tieneAmarilla(Jugador jugador) {
        return this.jugadoresConAmarilla.contains(jugador);
    }
    
    // Método para limpiar el registro de amarillas al reiniciar
    public void resetTarjetas() {
        this.jugadoresConAmarilla.clear();
    }
    
    // Nuevos métodos para manejar expulsados
    public void addJugadorExpulsado(Jugador jugador) {
        this.jugadoresExpulsados.add(jugador);
    }

    public boolean isExpulsado(Jugador jugador) {
        return this.jugadoresExpulsados.contains(jugador);
    }
    
    // Método para limpiar los registros al reiniciar
    public void resetEstadoPartido() {
        this.jugadoresConAmarilla.clear();
        this.jugadoresExpulsados.clear();
        this.golesLocal = 0;
        this.golesVisitante = 0;
        this.cambiosRealizadosLocal = 0;  
        this.cambiosRealizadosVisitante = 0; 
        this.eventos.clear();
    }
}
