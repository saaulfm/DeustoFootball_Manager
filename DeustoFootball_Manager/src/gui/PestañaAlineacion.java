package gui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

import domain.Jugador;
import domain.JugadorImpl;

public class PestañaAlineacion extends JPanel {

    /**
     *
     */
    private static final long serialVersionUID = 1L;

    // Definir las posiciones abreviadas para cada formación
    private static final String[][] POSICIONES_4_2_3_1 = {
            {null, "LI", null, null, null, "EI", null, null},
            {null, "DFC", null, "MCD", null, null, null, null},
            {"POR", null, null, null, null, "MCO", null, "DC"},
            {null, "DFC", null, "MCD", null, null, null, null},
            {null, "LD", null, null, null, "ED", null, null}
    };

    private static final String[][] POSICIONES_4_3_3 = {
            {null, "LI", null, null, null, null, "EI", null},
            {null, "DFC", null, null, "MC", null, null, null},
            {"POR", null, null, "MCD", null, null, "DC", null},
            {null, "DFC", null, null, "MC", null, null, null},
            {null, "LD", null, null, null, null, "ED", null}
    };

    private static final String[][] POSICIONES_5_3_2 = {
            {null, "LI", null, null, null, null, null, null},
            {null, "DFC", null, null, "MC", null, "DC", null},
            {"POR", "DFC", null, "MCD", null, null, null, null},
            {null, "DFC", null, null, "MC", null, "DC", null},
            {null, "LD", null, null, null, null, null, null}
    };

    private static final String[][] POSICIONES_4_4_2 = {
            {null, "LI", null, null, "MI", null, null, null},
            {null, "DFC", null, "MC", null, null, "DC", null},
            {"POR", null, null, null, null, null, null, null},
            {null, "DFC", null, "MC", null, null, "DC", null},
            {null, "LD", null, null, "MD", null, null, null}
    };

    private JComboBox<String> comboFormacion;
    private JPanel panelAlineacion;
    private JPanel panelLateralJugadores;
    private List<Jugador> todosJugadores;
    private Map<JLabel, String> posicionDeLabel = new HashMap<>();  
    private Map<Jugador, JLabel> etiquetasJugador = new HashMap<>();
    private Map<String, Map<JLabel, Jugador>> alineacionesGuardadas = new HashMap<>(); 
    
    // Colores del FC Barcelona
    private final Color barcaBlue = new Color(0, 51, 153);
    private final Color barcaRed = new Color(204, 0, 51);
    private final Color barcaYellow = new Color(255, 204, 0);

    public PestañaAlineacion() {
        setLayout(new BorderLayout());

        // 1. Panel Superior (ComboBox)
        JPanel panelSuperior = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelSuperior.setBackground(barcaBlue);
        comboFormacion = new JComboBox<>(new String[]{"4-2-3-1", "4-3-3", "5-3-2", "4-4-2"});
        comboFormacion.setBackground(barcaYellow);
        comboFormacion.addActionListener(e -> actualizarAlineacion());
       
        JLabel labelFormacion = new JLabel("Formación: ");
        panelSuperior.add(labelFormacion);
        labelFormacion.setForeground(Color.WHITE);
        panelSuperior.add(comboFormacion);
        add(panelSuperior, BorderLayout.NORTH);
        
        // Botón "Guardar"
        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.setBackground(barcaRed);
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.addActionListener(e -> guardarAlineacion());
        panelSuperior.add(btnGuardar); 

        add(panelSuperior, BorderLayout.NORTH);

        // 2. Panel Central (Alineación)
        panelAlineacion = new JPanel(new GridLayout(5, 8));
        add(panelAlineacion, BorderLayout.CENTER);

        // 3. Panel Lateral (Lista de Jugadores)
        panelLateralJugadores = new JPanel();
        panelLateralJugadores.setLayout(new BoxLayout(panelLateralJugadores, BoxLayout.Y_AXIS));
        panelLateralJugadores.setBorder(new EmptyBorder(10, 10, 10, 10));
        panelLateralJugadores.setBackground(barcaRed);

        cargarJugadoresDesdeCSV("PlantillaFCB.csv"); 
        JScrollPane scrollPane = new JScrollPane(panelLateralJugadores);
        scrollPane.setPreferredSize(new Dimension(150, getHeight()));  
        add(scrollPane, BorderLayout.WEST); 

        // Inicializar la alineación con la formación por defecto
        actualizarAlineacion();
    }

    private void cargarJugadoresDesdeCSV(String csvFichero) {
        todosJugadores = new ArrayList<>();
        try (Scanner sc = new Scanner(new File(csvFichero))) {
            if (sc.hasNextLine()) {
                sc.nextLine();
            }
            while (sc.hasNextLine()) {
                String linea = sc.nextLine();
                String[] campos = linea.split(";");
                if (campos.length == 5) {
                    try {
                        String nombre = campos[0];
                        int dorsal = Integer.parseInt(campos[1]);
                        String posicion = campos[2];
                        int edad = Integer.parseInt(campos[3]);
                        double valoracion = Double.parseDouble(campos[4]);

                        Jugador jugador = new JugadorImpl(nombre, dorsal, posicion, edad, valoracion);
                        todosJugadores.add(jugador);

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

        // Después de cargar los jugadores, crear los JLabel en el panel lateral
        crearLabelsJugadores();
    }

    private void crearLabelsJugadores() {
        panelLateralJugadores.removeAll(); // Limpiar antes de añadir nuevos

        for (Jugador jugador : todosJugadores) {
            JLabel labelJugador = new JLabel(jugador.getNombre());
            labelJugador.setAlignmentX(Component.CENTER_ALIGNMENT);
            labelJugador.setOpaque(true); 
            labelJugador.setBackground(Color.WHITE); 
            etiquetasJugador.put(jugador, labelJugador);  
            panelLateralJugadores.add(labelJugador);
        }
        panelLateralJugadores.revalidate();
        panelLateralJugadores.repaint();
    }

    private void actualizarAlineacion() {
        String formacionSeleccionada = (String) comboFormacion.getSelectedItem();
        String[][] posiciones;

        switch (formacionSeleccionada) {
            case "4-2-3-1":
                posiciones = POSICIONES_4_2_3_1;
                break;
            case "4-3-3":
                posiciones = POSICIONES_4_3_3;
                break;
            case "5-3-2":
                posiciones = POSICIONES_5_3_2;
                break;
            case "4-4-2":
                posiciones = POSICIONES_4_4_2;
                break;
            default:
                posiciones = POSICIONES_4_2_3_1; // Por defecto
        }

        // Limpiar el panel
        panelAlineacion.removeAll();
        panelAlineacion.setLayout(new GridLayout(posiciones.length, posiciones[0].length));
        posicionDeLabel.clear(); 

        //Establecemos la fuente
        Font fuente = new Font("Arial", Font.BOLD, 14);

        for (int fila = 0; fila < posiciones.length; fila++) {
            for (int columna = 0; columna < posiciones[fila].length; columna++) {
                String posicion = posiciones[fila][columna];
                JLabel label;
                if (posicion != null) {
                    label = new JLabel(posicion);
                } else {
                    label = new JLabel("");
                }
                label.setHorizontalAlignment(SwingConstants.CENTER);
                label.setOpaque(true);
                label.setBackground(Color.WHITE);
                label.setBorder(new LineBorder(Color.BLACK, 1));
                label.setFont(fuente);
                label.setForeground(Color.BLACK);
                label.setBorder(new EmptyBorder(5, 5, 5, 5));

                final String posicionFinal = posicion;
                label.addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseReleased(MouseEvent e) {
                        // Verificar si el clic es un clic derecho
                        if (SwingUtilities.isRightMouseButton(e) && posicionFinal != null) { // Solo mostrar popup si hay posición
                            JPopupMenu popupMenu = crearPopupMenu(posicionFinal, label); // Pasamos label
                            popupMenu.show(e.getComponent(), e.getX(), e.getY());
                        }
                    }
                });

                String valorPosicion;
                if (posicion != null) {
                    valorPosicion = posicion;
                } else {
                    valorPosicion = "";
                }
                posicionDeLabel.put(label, valorPosicion);                
                panelAlineacion.add(label);
            }
        }

        panelAlineacion.revalidate();
        panelAlineacion.repaint();
        // Resetear el color a la lista de jugadores
        for(Jugador jugador : etiquetasJugador.keySet()) {
            etiquetasJugador.get(jugador).setBackground(Color.WHITE);
        }
    }

    private JPopupMenu crearPopupMenu(String posicion, JLabel label) {
        JPopupMenu popupMenu = new JPopupMenu();
        for (Jugador jugador : todosJugadores) {
            JMenuItem menuItem = new JMenuItem(jugador.getNombre());
            menuItem.addActionListener(e -> {
                // Obtener jugador actualmente asignado a la posición (si existe)
                Jugador jugadorAnterior = null;
                for (Map.Entry<Jugador, JLabel> entry : etiquetasJugador.entrySet()) {
                    if (label.getToolTipText() != null && entry.getKey().getNombre().equals(label.getToolTipText())) {
                        jugadorAnterior = entry.getKey();
                        break;
                    }
                }

                // Restablecer el color de fondo del jugador anterior (si existe)
                if (jugadorAnterior != null) {
                    etiquetasJugador.get(jugadorAnterior).setBackground(Color.WHITE);
                }

                // Lógica para asignar el jugador a la posición
                label.setToolTipText(jugador.getNombre());
                // Set color a la linea de jugadores
                etiquetasJugador.get(jugador).setBackground(barcaYellow);

                // Actualizar la información del jugador en la posición
                System.out.println("Asignado " + jugador.getNombre() + " a la posición " + posicion);
            });
            popupMenu.add(menuItem);
        }
        return popupMenu;
    }
    
    // Método que guarda alineación en fichero .txt
    private void guardarAlineacion() {
        String formacionSeleccionada = (String) comboFormacion.getSelectedItem();
        Map<JLabel, Jugador> alineacion = new HashMap<>();

        // Recorrer todas las labels del panelAlineacion y ver si tienen un jugador asignado
        for (Component component : panelAlineacion.getComponents()) {
            if (component instanceof JLabel) {
                JLabel label = (JLabel) component;
                if (label.getToolTipText() != null) {
                    Jugador jugadorAsignado = null;
                    for (Jugador jugador : todosJugadores) {
                        if (jugador.getNombre().equals(label.getToolTipText())) {
                            jugadorAsignado = jugador;
                            break;
                        }
                    }
                    if (jugadorAsignado != null) {
                        alineacion.put(label, jugadorAsignado);
                    }
                }
            }
        }

        // Guardar la alineación en el mapa
        alineacionesGuardadas.put(formacionSeleccionada, alineacion);
        
        // Guardar la alineación en un archivo .txt
        guardarAlineacionEnArchivo(formacionSeleccionada, alineacion);

        JOptionPane.showMessageDialog(this, "Alineación con formación " + formacionSeleccionada + " guardada correctamente.");
    }
    
    // Método para guardar alineaciones en fichero .txt
    private void guardarAlineacionEnArchivo(String formacion, Map<JLabel, Jugador> alineacion) {
        try (FileWriter writer = new FileWriter("alineacion_" + formacion + ".txt")) {
            writer.write("------------------------\n");
            writer.write("Formación: " + formacion + "\n");

            // Mapa para almacenar los nombres de los jugadores por posición, manteniendo el orden
            Map<String, List<String>> nombresPorPosicion = new HashMap<>();

            // Recorrer el map para guardar la posicion con el nombre del jugador
            for (Map.Entry<JLabel, Jugador> entry : alineacion.entrySet()) {
                String posicion = posicionDeLabel.get(entry.getKey());
                String nombreJugador = entry.getValue().getNombre();

                // Si la posición no existe en el mapa, crear una nueva lista
                if (!nombresPorPosicion.containsKey(posicion)) {
                    nombresPorPosicion.put(posicion, new ArrayList<>());
                }

                // Añadir el nombre del jugador a la lista de nombres de esa posición
                nombresPorPosicion.get(posicion).add(nombreJugador);
            }

            // Escribir las posiciones y los nombres de los jugadores en el archivo
            for (String posicion : new String[]{"POR", "LI", "DFC", "LD", "MCD", "MC", "MI", "MD", "MCO", "EI", "DC", "ED"}) {
                if (nombresPorPosicion.containsKey(posicion)) {
                    List<String> nombres = nombresPorPosicion.get(posicion);
                    for (String nombre : nombres) {
                        writer.write(posicion + ": " + nombre + "\n");
                    }
                }
            }

            writer.write("------------------------\n");

        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error al guardar la alineación en el archivo: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Alineación con Posiciones");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(800, 600);
            frame.setLocationRelativeTo(null);

            PestañaAlineacion panel = new PestañaAlineacion();
            frame.add(panel);

            frame.setVisible(true);
        });
    }
}