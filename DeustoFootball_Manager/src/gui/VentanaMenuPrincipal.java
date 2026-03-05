package gui;

// Asegúrate de tener todas las importaciones necesarias
import javax.swing.*; // Importación general de Swing
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.Timer;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class VentanaMenuPrincipal extends JFrame {

    private static final long serialVersionUID = 1L;

    // Colores del FC Barcelona
    private final Color barcaBlue = new Color(0, 51, 153);
    @SuppressWarnings("unused")
	private final Color barcaRed = new Color(204, 0, 51);
    private final Color barcaYellow = new Color(255, 204, 0);

    // Paneles
    private JPanel panelSuperior;
    private JPanel panelCentral;
    private JPanel panelInferior;

    // Componentes del panel superior
    private JLabel lblTitulo;
    private JLabel lblLogoSuperior;

    // Components del panel inferior
    private JLabel lblPlanificacion;
    private JLabel lblFechaHora;
    private JLabel lblHansiFlick;

    // JTabbedPane para las pestañas
    private JTabbedPane tabbedPane;

    public VentanaMenuPrincipal() {
        setTitle("DeustoFootball Manager");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Inicializar paneles
        panelSuperior = new JPanel(new BorderLayout());
        panelInferior = new JPanel(new BorderLayout());
        panelCentral = new JPanel(); // Panel central como lo tenías

        // Configurar panel superior
        panelSuperior.setBackground(barcaBlue);
        lblTitulo = new JLabel("DeustoFootball Manager", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 24));
        lblTitulo.setForeground(Color.WHITE);
        panelSuperior.add(lblTitulo, BorderLayout.CENTER);

        // Cargar Logo (con manejo de errores como lo tenías)
        try {
            ImageIcon iconoOriginal = new ImageIcon("img/barca_logo.jpg");
            if (iconoOriginal.getImageLoadStatus() == MediaTracker.COMPLETE) {
                Image image = iconoOriginal.getImage();
                Image iconoRedimensionado = image.getScaledInstance(50, 50, Image.SCALE_SMOOTH);
                lblLogoSuperior = new JLabel(new ImageIcon(iconoRedimensionado));
            } else {
                 System.err.println("Error al cargar img/barca_logo.jpg - Estado: " + iconoOriginal.getImageLoadStatus());
                 lblLogoSuperior = new JLabel(" Logo "); // Texto alternativo
            }
        } catch (Exception e) {
            System.err.println("Excepción al cargar img/barca_logo.jpg: " + e.getMessage());
            lblLogoSuperior = new JLabel(" Logo ");
        }
        lblLogoSuperior.setHorizontalAlignment(SwingConstants.LEFT);
        panelSuperior.add(lblLogoSuperior, BorderLayout.WEST);


        // Configurar panel central
        panelCentral.setBackground(Color.WHITE);

        // Inicializar el JTabbedPane
        tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Arial", Font.PLAIN, 14)); // Estilo para pestañas

        // Crear las pestañas (paneles)
        JLabel lblVistaInicial = new JLabel("Bienvenido a DeustoFootball Manager!", SwingConstants.CENTER);
        lblVistaInicial.setFont(new Font("Arial", Font.ITALIC, 18));
        lblVistaInicial.setOpaque(true);
        lblVistaInicial.setBackground(Color.WHITE);

        JPanel panelPlantilla = crearPanelPlantilla(); // Crear la pestaña "Plantilla"
        JPanel panelAlineacion = crearPanelAlineacion(); // Crear la pestaña "Alineacion"
        // --- INICIO DE LA MODIFICACIÓN ---
        PestañaEstadisticas panelEstadisticas = new PestañaEstadisticas(); // Crear la pestaña "Estadísticas"
        PestañaSimularPartido panelSimulacion = new PestañaSimularPartido(); // Crear la pestaña "Simular Partido"
        // --- FIN DE LA MODIFICACIÓN ---


        // Añadir las pestañas al JTabbedPane
        tabbedPane.addTab("Inicio", lblVistaInicial);
        tabbedPane.addTab("Plantilla", panelPlantilla);
        tabbedPane.addTab("Alineacion", panelAlineacion); // Mantengo "Alineacion" sin tilde como en tu código
        // --- INICIO DE LA MODIFICACIÓN ---
        tabbedPane.addTab("Estadísticas", panelEstadisticas);
        tabbedPane.addTab("Simular Partido", panelSimulacion);
        // --- FIN DE LA MODIFICACIÓN ---


        // Añadir el JTabbedPane al panel central
        panelCentral.setLayout(new BorderLayout());
        panelCentral.add(tabbedPane, BorderLayout.CENTER);

        // Configurar panel inferior (exactamente como lo proporcionaste)
        panelInferior.setBackground(barcaYellow);
        // panelInferior.setPreferredSize(new Dimension(getWidth(), 70)); // Puedes descomentar si lo necesitas

        // Panel para imagen + texto
        JPanel panelHansiFlick = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 5));
        panelHansiFlick.setOpaque(false); // TRANSPARENTE

        // Cargar logo Hansi Flick (con manejo de errores como lo tenías)
        try {
            ImageIcon iconoHansiFlickOriginal = new ImageIcon("img/hansi_flick.jpg");
            if (iconoHansiFlickOriginal.getImageLoadStatus() == MediaTracker.COMPLETE) {
                Image imageHansi = iconoHansiFlickOriginal.getImage();
                Image iconoHansiRedimensionado = imageHansi.getScaledInstance(50, 50, Image.SCALE_SMOOTH);
                lblHansiFlick = new JLabel(new ImageIcon(iconoHansiRedimensionado));
            } else {
                 System.err.println("Error al cargar img/hansi_flick.jpg - Estado: " + iconoHansiFlickOriginal.getImageLoadStatus());
                 lblHansiFlick = new JLabel(" HF "); // Texto alternativo
            }
        } catch (Exception e) {
             System.err.println("Excepción al cargar img/hansi_flick.jpg: " + e.getMessage());
             lblHansiFlick = new JLabel(" HF ");
        }

        lblPlanificacion = new JLabel("Hansi Flick 2024/25", SwingConstants.LEFT);
        lblPlanificacion.setFont(new Font("Arial", Font.BOLD, 14)); // Fuente ajustada
        lblPlanificacion.setForeground(barcaBlue); // Color ajustado

        panelHansiFlick.add(lblHansiFlick);
        panelHansiFlick.add(lblPlanificacion);

        panelInferior.add(panelHansiFlick, BorderLayout.WEST);

        // Creamos label y texto de la fecha y hora (exactamente como lo proporcionaste)
        JPanel panelFechaHora = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 20));
        panelFechaHora.setOpaque(false);

        lblFechaHora = new JLabel();
        lblFechaHora.setHorizontalAlignment(SwingConstants.RIGHT);
        lblFechaHora.setVerticalAlignment(SwingConstants.CENTER); // Centrado vertical
        lblFechaHora.setFont(new Font("Arial", Font.PLAIN, 14)); // Fuente ajustada
        lblFechaHora.setForeground(barcaBlue); // Color ajustado
        panelFechaHora.add(lblFechaHora);

        panelInferior.add(panelFechaHora, BorderLayout.EAST);


        // Formato para la fecha y hora
        SimpleDateFormat formatoFechaHora = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        lblFechaHora.setText(formatoFechaHora.format(new Date())); // Poner hora inicial

        // Hilo para actualizar la fecha y hora cada segundo
        Timer timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                lblFechaHora.setText(formatoFechaHora.format(new Date()));
            }
        });
        timer.start();

        // Añadir paneles al JFrame
        add(panelSuperior, BorderLayout.NORTH);
        add(panelCentral, BorderLayout.CENTER);
        add(panelInferior, BorderLayout.SOUTH);

        setVisible(true);
    }

    // *PANEL PLANTILLA* //
    private JPanel crearPanelPlantilla() {
    	PestañaPlantilla panelPlantilla = new PestañaPlantilla(); // Crear una instancia de PestañaPlantilla
        return panelPlantilla; // Devolver el panel
    }

    // *PANEL ALINEACIÓN* //
    private JPanel crearPanelAlineacion() {
        PestañaAlineacion panelAlineacionPosiciones = new PestañaAlineacion(); // Crear una instancia de PestañaAlineacion
        return panelAlineacionPosiciones; // Devolver el panel
    }

    // *PANEL ESTADÍSTICAS* //
    // Ya no se necesita un método crearPanelEstadisticas, se instancia directamente


    // Método main
    public static void main(String[] args) {
        // Es buena práctica asegurar que la GUI se crea en el Event Dispatch Thread
        SwingUtilities.invokeLater(() -> new VentanaMenuPrincipal());
    }
}