package gui;

import javax.swing.table.AbstractTableModel;
import java.util.List;
import domain.Centrocampista; // Importar la clase específica

public class ModeloTablaCentrocampistas extends AbstractTableModel {

    private static final long serialVersionUID = 1L;

    private List<Centrocampista> centrocampistas;
    private final String[] columnas = {"Nombre", "Dorsal", "Edad", "Valoración", "Asistencias", "Pases Comp.", "Pases Tot.", "Distancia (km)"};

    public ModeloTablaCentrocampistas(List<Centrocampista> centrocampistas) {
        this.centrocampistas = centrocampistas;
    }

    @Override
    public int getRowCount() {
        return centrocampistas == null ? 0 : centrocampistas.size();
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
        Centrocampista centrocampista = centrocampistas.get(rowIndex);
        switch (columnIndex) {
            case 0: return centrocampista.getNombre();
            case 1: return centrocampista.getDorsal();
            case 2: return centrocampista.getEdad();
            case 3: return centrocampista.getValoracion();
            // Columnas específicas de Centrocampista
            case 4: return centrocampista.getAsistenciasRealizadas();
            case 5: return centrocampista.getPasesCompletados();
            case 6: return centrocampista.getPasesTotales();
            case 7: return centrocampista.getDistanciaRecorrida();
            default: return null;
        }
    }

    public void setCentrocampistas(List<Centrocampista> centrocampistas) {
        this.centrocampistas = centrocampistas;
        fireTableDataChanged();
    }
}