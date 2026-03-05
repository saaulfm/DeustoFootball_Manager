package gui;

import javax.swing.*;
import javax.swing.table.AbstractTableModel;

import java.awt.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Importar todas las clases de dominio necesarias
import domain.Jugador;
import domain.Portero;
import domain.Defensa;
import domain.Centrocampista;
import domain.Delantero;

public class PestañaEstadisticas extends JPanel {

    private static final long serialVersionUID = 1L;

    private JTabbedPane tabbedPane;
    private JTable tablaPorteros, tablaDefensas, tablaCentrocampistas, tablaDelanteros;
    private ModeloTablaPorteros modeloPorteros;
    private ModeloTablaDefensas modeloDefensas;
    private ModeloTablaCentrocampistas modeloCentrocampistas;
    private ModeloTablaDelanteros modeloDelanteros;

    // Listas para almacenar los jugadores cargados por posición
    private List<Portero> listaPorteros = new ArrayList<>();
    private List<Defensa> listaDefensas = new ArrayList<>();
    private List<Centrocampista> listaCentrocampistas = new ArrayList<>();
    private List<Delantero> listaDelanteros = new ArrayList<>();

    public PestañaEstadisticas() {
        setLayout(new BorderLayout());

        // Cargar los datos de los archivos CSV
        cargarDatosJugadores();

        // Crear el JTabbedPane interno
        tabbedPane = new JTabbedPane();

        // Crear y añadir la pestaña de Porteros
        JPanel panelPorteros = crearPanelTabla("StatsPorteros.csv", listaPorteros);
        tabbedPane.addTab("Porteros", panelPorteros);

        // Crear y añadir la pestaña de Defensas
        JPanel panelDefensas = crearPanelTabla("StatsDefensas.csv", listaDefensas);
        tabbedPane.addTab("Defensas", panelDefensas);

        // Crear y añadir la pestaña de Centrocampistas
        JPanel panelCentrocampistas = crearPanelTabla("StatsCentrocampistas.csv", listaCentrocampistas);
        tabbedPane.addTab("Centrocampistas", panelCentrocampistas);

        // Crear y añadir la pestaña de Delanteros
        JPanel panelDelanteros = crearPanelTabla("StatsDelanteros.csv", listaDelanteros);
        tabbedPane.addTab("Delanteros", panelDelanteros);

        // Añadir el JTabbedPane al panel principal
        add(tabbedPane, BorderLayout.CENTER);
    }

    // Método genérico para crear un panel con su tabla
    @SuppressWarnings("unchecked")
	private JPanel crearPanelTabla(String archivoCSV, List<? extends Jugador> listaJugadores) {
        JPanel panel = new JPanel(new BorderLayout());
        JTable tabla = null;
        AbstractTableModel model = null;

        // Determinar qué modelo y tabla crear basado en la lista
        if (!listaJugadores.isEmpty()) {
            Jugador primerJugador = listaJugadores.get(0);
            if (primerJugador instanceof Portero) {
                modeloPorteros = new ModeloTablaPorteros((List<Portero>) listaJugadores);
                model = modeloPorteros;
                tablaPorteros = new JTable(model);
                tabla = tablaPorteros;
            } else if (primerJugador instanceof Defensa) {
                modeloDefensas = new ModeloTablaDefensas((List<Defensa>) listaJugadores);
                model = modeloDefensas;
                tablaDefensas = new JTable(model);
                tabla = tablaDefensas;
            } else if (primerJugador instanceof Centrocampista) {
                modeloCentrocampistas = new ModeloTablaCentrocampistas((List<Centrocampista>) listaJugadores);
                model = modeloCentrocampistas;
                tablaCentrocampistas = new JTable(model);
                tabla = tablaCentrocampistas;
            } else if (primerJugador instanceof Delantero) {
                modeloDelanteros = new ModeloTablaDelanteros((List<Delantero>) listaJugadores);
                model = modeloDelanteros;
                tablaDelanteros = new JTable(model);
                tabla = tablaDelanteros;
            }
        } else {
             // Si la lista está vacía, crear un modelo vacío apropiado para evitar NullPointerException
             if (archivoCSV.contains("Porteros")) {
                 modeloPorteros = new ModeloTablaPorteros(new ArrayList<>()); model = modeloPorteros;
             } else if (archivoCSV.contains("Defensas")) {
                 modeloDefensas = new ModeloTablaDefensas(new ArrayList<>()); model = modeloDefensas;
             } else if (archivoCSV.contains("Centrocampistas")) {
                 modeloCentrocampistas = new ModeloTablaCentrocampistas(new ArrayList<>()); model = modeloCentrocampistas;
             } else if (archivoCSV.contains("Delanteros")) {
                 modeloDelanteros = new ModeloTablaDelanteros(new ArrayList<>()); model = modeloDelanteros;
             }
             if (model != null) {
                 tabla = new JTable(model); // Crear tabla aunque esté vacía
             } else {
                 tabla = new JTable();
                 panel.add(new JLabel("No se pudieron cargar datos o no hay jugadores."), BorderLayout.NORTH);
             }
        }


        if (tabla != null) {
            tabla.getTableHeader().setReorderingAllowed(false);
            JScrollPane scrollPane = new JScrollPane(tabla);
            panel.add(scrollPane, BorderLayout.CENTER);
        }

        return panel;
    }


    // Método principal para coordinar la carga de datos
    private void cargarDatosJugadores() {
        cargarPorteros("StatsPorteros.csv");
        cargarDefensas("StatsDefensas.csv");
        cargarCentrocampistas("StatsCentrocampistas.csv");
        cargarDelanteros("StatsDelanteros.csv");
    }

    // Método para cargar Porteros
    private void cargarPorteros(String csvFichero) {
        try (Scanner sc = new Scanner(new File(csvFichero))) {
            if (sc.hasNextLine()) sc.nextLine();

            while (sc.hasNextLine()) {
                String linea = sc.nextLine();
                String[] campos = linea.split(";");
                if (campos.length == 9) { // Nombre, Dorsal, Posicion, Edad, Valoracion, NumParadas, GolesRecibidos, PasesComp, PasesTot
                    try {
                        String nombre = campos[0];
                        int dorsal = Integer.parseInt(campos[1]);
                        String posicion = campos[2];
                        int edad = Integer.parseInt(campos[3]);
                        double valoracion = Double.parseDouble(campos[4]);
                        int numParadas = Integer.parseInt(campos[5]);
                        int golesRecibidos = Integer.parseInt(campos[6]);
                        int pasesCompletados = Integer.parseInt(campos[7]);
                        int pasesTotales = Integer.parseInt(campos[8]);

                        Portero p = new Portero(nombre, dorsal, posicion, edad, valoracion, numParadas, golesRecibidos, pasesCompletados, pasesTotales);
                        listaPorteros.add(p);
                    } catch (NumberFormatException e) {
                        System.err.println("Error de formato numérico en línea (Porteros): " + linea + " - " + e.getMessage());
                    }
                } else {
                    System.err.println("Línea inválida (Porteros) - Nº campos incorrecto: " + linea);
                }
            }
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(this, "Archivo no encontrado: " + csvFichero, "Error de Carga", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Método para cargar Defensas
    private void cargarDefensas(String csvFichero) {
         try (Scanner sc = new Scanner(new File(csvFichero))) {
            if (sc.hasNextLine()) sc.nextLine();

            while (sc.hasNextLine()) {
                String linea = sc.nextLine();
                String[] campos = linea.split(";");
                 // Nombre;Dorsal;Posicion;Edad;Valoracion;BalonesRecuperados;EntradasExitosas;DuelosGanados;TarjetasRecibidas
                if (campos.length == 9) {
                    try {
                        String nombre = campos[0];
                        int dorsal = Integer.parseInt(campos[1]);
                        String posicion = campos[2];
                        int edad = Integer.parseInt(campos[3]);
                        double valoracion = Double.parseDouble(campos[4]);
                        int balonesRecuperados = Integer.parseInt(campos[5]);
                        int entradasExitosas = Integer.parseInt(campos[6]);
                        int duelosGanados = Integer.parseInt(campos[7]);
                        int tarjetasRecibidas = Integer.parseInt(campos[8]);

                        Defensa d = new Defensa(nombre, dorsal, posicion, edad, valoracion, balonesRecuperados, entradasExitosas, duelosGanados, tarjetasRecibidas);
                        listaDefensas.add(d);
                    } catch (NumberFormatException e) {
                        System.err.println("Error de formato numérico en línea (Defensas): " + linea + " - " + e.getMessage());
                    }
                } else {
                     System.err.println("Línea inválida (Defensas) - Nº campos incorrecto: " + linea);
                }
            }
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(this, "Archivo no encontrado: " + csvFichero, "Error de Carga", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Método para cargar Centrocampistas
    private void cargarCentrocampistas(String csvFichero) {
         try (Scanner sc = new Scanner(new File(csvFichero))) {
            if (sc.hasNextLine()) sc.nextLine();

            while (sc.hasNextLine()) {
                String linea = sc.nextLine();
                String[] campos = linea.split(";");
                 // Nombre;Dorsal;Posicion;Edad;Valoracion;AsistenciasRealizadas;PasesCompletados;PasesTotales;DistanciaRecorrida
                if (campos.length == 9) {
                    try {
                        String nombre = campos[0];
                        int dorsal = Integer.parseInt(campos[1]);
                        String posicion = campos[2];
                        int edad = Integer.parseInt(campos[3]);
                        double valoracion = Double.parseDouble(campos[4]);
                        int asistencias = Integer.parseInt(campos[5]);
                        int pasesCompletados = Integer.parseInt(campos[6]);
                        int pasesTotales = Integer.parseInt(campos[7]);
                        double distancia = Double.parseDouble(campos[8]);

                        Centrocampista c = new Centrocampista(nombre, dorsal, posicion, edad, valoracion, asistencias, pasesCompletados, pasesTotales, distancia);
                        listaCentrocampistas.add(c);
                    } catch (NumberFormatException e) {
                        System.err.println("Error de formato numérico en línea (Centrocampistas): " + linea + " - " + e.getMessage());
                    }
                } else {
                     System.err.println("Línea inválida (Centrocampistas) - Nº campos incorrecto: " + linea);
                }
            }
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(this, "Archivo no encontrado: " + csvFichero, "Error de Carga", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Método para cargar Delanteros
    private void cargarDelanteros(String csvFichero) {
        try (Scanner sc = new Scanner(new File(csvFichero))) {
            if (sc.hasNextLine()) sc.nextLine();

            while (sc.hasNextLine()) {
                String linea = sc.nextLine();
                String[] campos = linea.split(";");
                 // Nombre;Dorsal;Posicion;Edad;Valoracion;GolesAnotados;NumAsistencias;TirosPuerta;OcasionesCreadas
                if (campos.length == 9) {
                    try {
                        String nombre = campos[0];
                        int dorsal = Integer.parseInt(campos[1]);
                        String posicion = campos[2];
                        int edad = Integer.parseInt(campos[3]);
                        double valoracion = Double.parseDouble(campos[4]);
                        int goles = Integer.parseInt(campos[5]);
                        int asistencias = Integer.parseInt(campos[6]);
                        int tiros = Integer.parseInt(campos[7]);
                        int ocasiones = Integer.parseInt(campos[8]);

                        Delantero del = new Delantero(nombre, dorsal, posicion, edad, valoracion, goles, asistencias, tiros, ocasiones);
                        listaDelanteros.add(del);
                    } catch (NumberFormatException e) {
                        System.err.println("Error de formato numérico en línea (Delanteros): " + linea + " - " + e.getMessage());
                    }
                } else {
                     System.err.println("Línea inválida (Delanteros) - Nº campos incorrecto: " + linea);
                }
            }
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(this, "Archivo no encontrado: " + csvFichero, "Error de Carga", JOptionPane.ERROR_MESSAGE);
        }
    }
}
