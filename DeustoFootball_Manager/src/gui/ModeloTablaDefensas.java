package gui;

import javax.swing.table.AbstractTableModel;
import java.util.List;
import domain.Defensa; // Importar la clase específica

public class ModeloTablaDefensas extends AbstractTableModel {

    private static final long serialVersionUID = 1L;

    private List<Defensa> defensas;
    private final String[] columnas = {"Nombre", "Dorsal", "Edad", "Valoración", "Recuperaciones", "Entradas Exit.", "Duelos Gan.", "Tarjetas"};

    public ModeloTablaDefensas(List<Defensa> defensas) {
        this.defensas = defensas;
    }

    @Override
    public int getRowCount() {
        return defensas == null ? 0 : defensas.size();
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
        Defensa defensa = defensas.get(rowIndex);
        switch (columnIndex) {
            case 0: return defensa.getNombre();
            case 1: return defensa.getDorsal();
            case 2: return defensa.getEdad();
            case 3: return defensa.getValoracion();
            // Columnas específicas de Defensa
            case 4: return defensa.getBalonesRecuperados();
            case 5: return defensa.getEntradasExitosas();
            case 6: return defensa.getDuelosGanados();
            case 7: return defensa.getTarjetasRecibidas();
            default: return null;
        }
    }

    public void setDefensas(List<Defensa> defensas) {
        this.defensas = defensas;
        fireTableDataChanged();
    }
}
