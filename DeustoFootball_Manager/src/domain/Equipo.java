package domain;

import java.util.ArrayList;
import java.util.List;

public class Equipo {
	private String nombre;
    private Entrenador entrenador;
    private List<Jugador> jugadores;

    public Equipo(String nombre, Entrenador entrenador) {
        this.nombre = nombre;
        this.entrenador = entrenador;
        this.jugadores = new ArrayList<>();
    }

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Entrenador getEntrenador() {
		return entrenador;
	}

	public void setEntrenador(Entrenador entrenador) {
		this.entrenador = entrenador;
	}

	public List<Jugador> getJugadores() {
		return jugadores;
	}

	public void setJugadores(List<Jugador> jugadores) {
		this.jugadores = jugadores;
	}
	
	public void agregarJugador(Jugador jugador) {
        if (jugadores.size() < 25) { // Máximo de 25 jugadores
            jugadores.add(jugador);
        }
    }

    public void eliminarJugador(Jugador jugador) {
        jugadores.remove(jugador);
    }
    
    @Override
    public String toString() {
        return "Equipo: " + nombre + " | Entrenador: " + entrenador.getNombre();
    }
}
