package gui;

import javax.swing.table.AbstractTableModel;
import java.util.List;
import domain.Portero; // Importar la clase específica

public class ModeloTablaPorteros extends AbstractTableModel {

    private static final long serialVersionUID = 1L; 

    private List<Portero> porteros;
    private final String[] columnas = {"Nombre", "Dorsal", "Edad", "Valoración", "Nº Paradas", "Goles Rec.", "Pases Comp.", "Pases Tot."};

    public ModeloTablaPorteros(List<Portero> porteros) {
        this.porteros = porteros;
    }

    @Override
    public int getRowCount() {
        return porteros == null ? 0 : porteros.size();
    }

    @Override
    public int getColumnCount() {
        return columnas.length;
    }

    @Override
    public String getColumnName(int column) {
        return columnas[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Portero portero = porteros.get(rowIndex);
        switch (columnIndex) {
            case 0: return portero.getNombre();
            case 1: return portero.getDorsal();
            case 2: return portero.getEdad();
            case 3: return portero.getValoracion();
            // Columnas específicas de Portero
            case 4: return portero.getNumParadas();
            case 5: return portero.getGolesRecibidos();
            case 6: return portero.getPasesCompletados();
            case 7: return portero.getPasesTotales();
            default: return null;
        }
    }

    // Método opcional para actualizar los datos si es necesario
    public void setPorteros(List<Portero> porteros) {
        this.porteros = porteros;
        fireTableDataChanged(); // Notifica a la tabla que los datos cambiaron
    }
}
