package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import domain.Jugador;
import domain.JugadorImpl;

public class PestañaPlantilla extends JPanel {

    private static final long serialVersionUID = 1L;

    public PestañaPlantilla() {
        setLayout(new BorderLayout());

        // Instanciar componentes de la JTable
        ModeloTablaJugadores modeloTabla = new ModeloTablaJugadores(null);
        JTable tabla = new JTable(modeloTabla);
        JScrollPane scrollTabla = new JScrollPane(tabla);

        // Deshabilitar cambiar de posición las columnas
        tabla.getTableHeader().setReorderingAllowed(false);

        // Cargar la tabla con jugadores
        cargarTabla(modeloTabla, tabla);

        // Añadir listeners a la tabla
        tabla.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            /**
             *
             */
            private static final long serialVersionUID = 1L;

            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus,
                                                             int row, int column) {
                Component c = null;

                if (column == 0) {
                    JLabel label = new JLabel(value.toString());
                    label.setHorizontalAlignment(JLabel.LEFT);
                    c = label;
                } else if (column == 1) {
                    JLabel label = new JLabel(value.toString());
                    label.setHorizontalAlignment(JLabel.CENTER);
                    c = label;
                } else if (column == 4) {
                    Double valoracion = (Double) value; // Castear a Double
                    JProgressBar progressBar = new JProgressBar(JProgressBar.HORIZONTAL, 0, 10);
                    progressBar.setValue(valoracion.intValue()); // Usar el valor entero para la barra
                    progressBar.setStringPainted(true);
                    progressBar.setForeground(new Color(0, 0, 139));
                    progressBar.setBackground(Color.RED);
                    progressBar.setToolTipText("La valoración es: " + valoracion);
                    c = progressBar;
                } else {
                    JLabel label = new JLabel(value.toString()); // Para el resto de columnas
                    label.setHorizontalAlignment(JLabel.CENTER);
                    c = label;
                }

                return c;
            }
        });

        add(scrollTabla, BorderLayout.CENTER);
    }

    private void cargarTabla(ModeloTablaJugadores modeloTabla, JTable tabla) {
        String csvFichero = "PlantillaFCB.csv";
        List<Jugador> jugadores = new ArrayList<>();
        try (Scanner sc = new Scanner(new File(csvFichero))) {
            // Saltar la línea de encabezado
            if (sc.hasNextLine()) {
                sc.nextLine();
            }
            while (sc.hasNextLine()) {
                String linea = sc.nextLine();
                String[] campos = linea.split(";");
                // Asegurar que tengo el número correcto de campos
                if (campos.length == 5) {
                    try {
                        String nombre = campos[0];
                        int dorsal = Integer.parseInt(campos[1]);
                        String posicion = campos[2];
                        int edad = Integer.parseInt(campos[3]);
                        double valoracion = Double.parseDouble(campos[4]);

                        Jugador jugador = new JugadorImpl(nombre, dorsal, posicion, edad, valoracion);
                        jugadores.add(jugador);

                    } catch (NumberFormatException e) {
                        JOptionPane.showMessageDialog(this, "Error al convertir un valor numérico en la línea: " + linea, "Error", JOptionPane.ERROR_MESSAGE);
                        e.printStackTrace();
                        // Si hay un error de conversión, no se procesa la línea actual y se continua con la siguiente
                    }
                } else {
                    JOptionPane.showMessageDialog(this, "Línea inválida en el archivo CSV: " + linea, "Error", JOptionPane.ERROR_MESSAGE);
                    // Si la línea no tiene el número correcto de campos, no se procesa y se continua con la siguiente
                }
            }

        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(this, "Archivo CSV no encontrado: " + csvFichero, "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
            return;
        }
        // La lista la añado al modelo
        modeloTabla.setJugadores(jugadores); // Usar el setter
        // Le volvemos a asignar el modelo a la tabla
        tabla.setModel(modeloTabla);
    }
}
