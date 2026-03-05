package gui;

import javax.swing.table.AbstractTableModel;
import java.util.List;
import domain.Delantero; // Importar la clase específica

public class ModeloTablaDelanteros extends AbstractTableModel {

    private static final long serialVersionUID = 1L;

    private List<Delantero> delanteros;
    private final String[] columnas = {"Nombre", "Dorsal", "Edad", "Valoración", "Goles", "Asistencias", "Tiros Puerta", "Ocasiones Creadas"};

    public ModeloTablaDelanteros(List<Delantero> delanteros) {
        this.delanteros = delanteros;
    }

    @Override
    public int getRowCount() {
        return delanteros == null ? 0 : delanteros.size();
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
        Delantero delantero = delanteros.get(rowIndex);
        switch (columnIndex) {
            case 0: return delantero.getNombre();
            case 1: return delantero.getDorsal();
            case 2: return delantero.getEdad();
            case 3: return delantero.getValoracion();
            // Columnas específicas de Delantero
            case 4: return delantero.getGolesAnotados();
            case 5: return delantero.getNumAsistencias();
            case 6: return delantero.getTirosPuerta();
            case 7: return delantero.getOcasionesCreadas();
            default: return null;
        }
    }

    public void setDelanteros(List<Delantero> delanteros) {
        this.delanteros = delanteros;
        fireTableDataChanged();
    }
}