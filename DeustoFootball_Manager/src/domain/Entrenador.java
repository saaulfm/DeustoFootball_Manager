package domain;

public class Entrenador {
	public enum Estrategia {
	    OFENSIVA, DEFENSIVA, EQUILIBRADA
	}
	
	private String nombre;
    private Estrategia estrategia;

    public Entrenador(String nombre, Estrategia estrategia) {
        this.nombre = nombre;
        this.estrategia = estrategia;
    }

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Estrategia getEstrategia() {
		return estrategia;
	}

	public void setEstrategia(Estrategia estrategia) {
		this.estrategia = estrategia;
	}
    
	@Override
    public String toString() {
        return "Entrenador: " + nombre + " - Estrategia: " + estrategia;
    } 
}
