package domain;

public abstract class Jugador {
	private String nombre;
    private int dorsal;
    private String posicion;
    private int edad;
    private double valoracion;
    
    public Jugador(String nombre, int dorsal, String posicion, int edad, double valoracion) {
        this.nombre = nombre;
        this.dorsal = dorsal;
        this.posicion = posicion;
        this.edad = edad;
        this.valoracion = valoracion;
    }
    
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getDorsal() {
		return dorsal;
	}

	public void setDorsal(int dorsal) {
		this.dorsal = dorsal;
	}

	public String getPosicion() {
		return posicion;
	}

	public void setPosicion(String posicion) {
		this.posicion = posicion;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public double getValoracion() {
		return valoracion;
	}

	public void setValoracion(double valoracion) {
		if (valoracion >= 0 && valoracion <= 10) {
            this.valoracion = valoracion;
        }	
	}

	@Override
	public String toString() {
		return nombre + " (#" + dorsal + ") - " + posicion + " - Valoración: " + valoracion;
	}

	public String getPosicionEspecifica() {
		return null;
	}
}
