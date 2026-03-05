package domain;

// Clase JugadorImpl para poder instanciarla en otras ventanas (ya que Jugador es una clase abstracta)
public class JugadorImpl extends Jugador {

	public JugadorImpl(String nombre, int dorsal, String posicion, int edad, double valoracion) {
		super(nombre, dorsal, posicion, edad, valoracion);
	}

}
