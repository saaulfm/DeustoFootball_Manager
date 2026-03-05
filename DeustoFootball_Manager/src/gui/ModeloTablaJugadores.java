package gui;

import javax.swing.table.AbstractTableModel;
import java.util.List;
import domain.Jugador;

public class ModeloTablaJugadores extends AbstractTableModel {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private List<Jugador> jugadores;
    private String[] columnas = {"Nombre", "Dorsal", "Posición", "Edad", "Valoración"};

    public ModeloTablaJugadores(List<Jugador> jugadores) {
        this.jugadores = jugadores;
    }

    public int getRowCount() {
    	if (jugadores == null) {
    	    return 0;
    	} else {
    	    return jugadores.size();
    	}
    }

    public int getColumnCount() {
        return columnas.length;
    }

    @Override
    public String getColumnName(int column) {
        return columnas[column];
    }

    public Object getValueAt(int rowIndex, int columnIndex) {
        Jugador jugador = jugadores.get(rowIndex);
        switch (columnIndex) {
            case 0: return jugador.getNombre();
            case 1: return jugador.getDorsal();
            case 2: return jugador.getPosicion();
            case 3: return jugador.getEdad();
            case 4: return jugador.getValoracion();
            default: return null;
        }
    }

    public void setJugadores(List<Jugador> jugadores) {
        this.jugadores = jugadores;
        fireTableDataChanged();
    }
}