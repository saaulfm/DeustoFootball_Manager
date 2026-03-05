package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JProgressBar;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class VentanaLogin extends JFrame {

    private static final long serialVersionUID = 1L;

    // Declarar los componentes de la ventana
    private JButton btnIniciarSesion, btnCerrarSesion;
    private JPanel pNorte, pSur, pCentro, pIzquierda, pDerecha;
    private JLabel lblTitulo, lblUsuario, lblContrasenia, lblLogo;
    private JTextField txtUsuario;
    private JPasswordField txtContrasenia;

    // Colores del FC Barcelona (de la imagen)
    private final Color barcaBlue = new Color(0, 51, 153); // Azul oscuro
    private final Color barcaRed = new Color(204, 0, 51); // Rojo medio
    private final Color barcaYellow = new Color(255, 204, 0); // Amarillo dorado

    public VentanaLogin() {
        // Configuración inicial de la ventana
        setSize(500, 400); // Aumenta el tamaño para una mejor disposición
        setLocationRelativeTo(null);
        setTitle("FC Barcelona - Inicio de Sesión");
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);

        // Inicializar los paneles
        pNorte = new JPanel();
        pSur = new JPanel();
        pCentro = new JPanel(new GridLayout(1, 2));

        // Panel Izquierdo (Logo)
        pIzquierda = new JPanel(new BorderLayout()); // Usar BorderLayout para centrar
        lblLogo = new JLabel();
        lblLogo.setHorizontalAlignment(SwingConstants.CENTER); // Centrar horizontalmente
        lblLogo.setVerticalAlignment(SwingConstants.CENTER); // Centrar verticalmente

        // Ajustar el logo
        ImageIcon iconoOriginal = new ImageIcon("img/barca_logo.jpg");
        Image image = iconoOriginal.getImage();
        Image iconoRedimensionado = image.getScaledInstance(150, 150, Image.SCALE_SMOOTH);
        lblLogo.setIcon(new ImageIcon(iconoRedimensionado));

        pIzquierda.add(lblLogo, BorderLayout.CENTER); // Añadir el logo al centro del panel

        // Panel Derecho (Campos de Inicio de Sesión)
        pDerecha = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10)); // El espaciado vertical no importa
        pDerecha.setBackground(barcaRed);

        // Crear un espacio vertical "invisible" (antes del contenido)
        JLabel espacioSuperior = new JLabel(" ");
        espacioSuperior.setPreferredSize(new Dimension(1, 150)); // Ajusta este valor para la posición vertical
        espacioSuperior.setForeground(barcaRed);

        lblUsuario = new JLabel("Usuario:", SwingConstants.LEFT);
        lblUsuario.setForeground(Color.WHITE);
        txtUsuario = new JTextField(10);
        txtUsuario.setMaximumSize(new Dimension(100, txtUsuario.getPreferredSize().height));

        lblContrasenia = new JLabel("Contraseña:", SwingConstants.LEFT);
        lblContrasenia.setForeground(Color.WHITE);
        txtContrasenia = new JPasswordField(10);
        txtContrasenia.setMaximumSize(new Dimension(100, txtContrasenia.getPreferredSize().height));

        pDerecha.add(espacioSuperior); // Añadir el espacio vertical al principio

        pDerecha.add(lblUsuario);
        pDerecha.add(txtUsuario);
        pDerecha.add(lblContrasenia);
        pDerecha.add(txtContrasenia);

        // Botones
        btnIniciarSesion = new JButton("Iniciar Sesión");
        btnCerrarSesion = new JButton("Cerrar Sesión");

        // Estilo de los Botones
        btnIniciarSesion.setBackground(barcaRed);
        btnIniciarSesion.setForeground(Color.WHITE);
        btnIniciarSesion.setFont(new Font("Arial", Font.BOLD, 14));
        btnIniciarSesion.setFocusPainted(false); // Elimina el borde de foco
        btnIniciarSesion.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16)); // Añade relleno

        btnCerrarSesion.setBackground(barcaBlue);
        btnCerrarSesion.setForeground(Color.WHITE);
        btnCerrarSesion.setFont(new Font("Arial", Font.BOLD, 14));
        btnCerrarSesion.setFocusPainted(false);
        btnCerrarSesion.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));

        // Título
        lblTitulo = new JLabel("BIENVENIDO", SwingConstants.CENTER); // Texto centrado
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 24));
        lblTitulo.setForeground(Color.WHITE);

        // Panel Norte
        pNorte.setBackground(Color.BLACK);
        pNorte.add(lblTitulo);

        // Fondos de los Paneles
        pIzquierda.setBackground(barcaBlue);

        // Panel Sur
        pSur.setBackground(barcaYellow); // Fondo amarillo para el sur
        pSur.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 10)); // Disposición FlowLayout centrada
        pSur.add(btnCerrarSesion);
        pSur.add(btnIniciarSesion);

        // Añadir los paneles al frame principal
        getContentPane().add(pNorte, BorderLayout.NORTH);
        getContentPane().add(pSur, BorderLayout.SOUTH);
        getContentPane().add(pCentro, BorderLayout.CENTER);

        // Añadir los paneles izquierdo y derecho al centro
        pCentro.add(pIzquierda);
        pCentro.add(pDerecha);

        // Establecer el color de fondo de la ventana
        getContentPane().setBackground(barcaBlue);

        // Manejo de Eventos
        btnCerrarSesion.addActionListener((e) -> confirmExit());

        btnIniciarSesion.addActionListener((e) -> iniciarSesion());

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                confirmExit();
            }
        });

        setVisible(true);
    }

    private void iniciarSesion() {
        String usuario = txtUsuario.getText();
        String contrasenia = new String(txtContrasenia.getPassword());
        if (usuario.equals("Hansi Flick") && contrasenia.equals("2024/25")) { // Comparación de cadenas con .equals
            JOptionPane.showMessageDialog(this, "Inicio de sesión exitoso.");
            mostrarBarraProgreso();
            return;
        }
        JOptionPane.showMessageDialog(this, "Credenciales incorrectas", "Error de inicio de sesión",
                JOptionPane.ERROR_MESSAGE); // Muestra error
    }

    // Método para mostrar la barra de progreso después de un inicio de sesión exitoso
    private void mostrarBarraProgreso() {
        JDialog dialogo = new JDialog(this, "Cargando...", true);
        JProgressBar barraProgreso = new JProgressBar(0, 100);
        barraProgreso.setValue(0);
        barraProgreso.setStringPainted(true);

        // Cambiar los colores de la barra de progreso y del fondo
        barraProgreso.setForeground(barcaRed);
        barraProgreso.setBackground(Color.BLACK);

        dialogo.add(barraProgreso);
        dialogo.setSize(300, 100);
        dialogo.setLocationRelativeTo(this);

        Thread hiloCarga = new Thread(() -> {
            for (int i = 0; i <= 100; i++) {
                try {
                    Thread.sleep(50); // Simula la carga
                    barraProgreso.setValue(i);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            dialogo.dispose(); // Cierra el diálogo cuando termina
            dispose(); // Cierra la VentanaInicioSesion
            new VentanaMenuPrincipal(); // Abre la ventana principal
        });

        hiloCarga.start();
        dialogo.setVisible(true); // Bloquea la interacción hasta que el hilo termine
    }

    // Método para preguntar al usuario si quiere salir
    private void confirmExit() {
        int confirmed = JOptionPane.showConfirmDialog(null, "¿Seguro que desea salir?", "Confirmar salida",
                JOptionPane.YES_NO_OPTION);
        if (confirmed == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(VentanaLogin::new);
    }
}