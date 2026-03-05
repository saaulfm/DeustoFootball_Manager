package gui;

import javax.swing.*;
import javax.swing.text.DefaultCaret;
import java.awt.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import java.util.Random;
import java.util.Scanner;

import domain.*; // Importar todas las clases del dominio

public class PestañaSimularPartido extends JPanel {

	private static final long serialVersionUID = 1L;

	// --- Constantes ---
	private static final String FCB_NAME = "FC Barcelona";
	private static final String RMA_NAME = "Real Madrid";
	private static final String FCB_PLANTILLA_PATH = "PlantillaFCB.csv";
	private static final String RMA_PLANTILLA_PATH = "PlantillaRMA.csv";
	// Cambiar el nombre en caso de querer cambiar la alineación
	private static final String FCB_ALINEACION_PATH = "alineacion_4-2-3-1.txt";
	// Cambiar el nombre en caso de querer cambiar la alineación
	private static final String RMA_ALINEACION_PATH = "alineacion_RMA_433.txt";
	private static final long SIMULATION_DURATION_MS = 30000; // 30 segundos para la simulación visual
	private static final int MAX_MINUTES = 90;
	private final Color barcaBlue = new Color(0, 51, 153);
	private final Color barcaRed = new Color(204, 0, 51);
	private final Color barcaYellow = new Color(255, 204, 0);
	private final Color realMadridWhite = Color.WHITE;
	// --- Almacenar plantillas completas ---
	private Map<String, Jugador> fullPlantillaLocal;
	private Map<String, Jugador> fullPlantillaVisitante;

	// --- Componentes GUI ---
	private JPanel panelSuperior;
	private JPanel panelCentral;
	private JPanel panelMarcador;
	private JLabel lblVs;
	private JLabel lblEquipoLocal;
	private JLabel lblEquipoVisitante;
	private JLabel lblScoreLocal;
	private JLabel lblScoreVisitante;
	private JButton btnIniciarSimulacion;
	private JButton btnReiniciar;
	private JTextArea logArea;
	private JScrollPane scrollPaneLog;
	private JProgressBar progressBar;

	// --- Datos y Lógica ---
	private Equipo equipoLocal;
	private Equipo equipoVisitante;
	private Partido partidoActual;
	private SimulationWorker currentWorker;
	private Random random = new Random(); // Para la lógica simple de simulación

	public PestañaSimularPartido() {
		setLayout(new BorderLayout(10, 10));
		setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		setBackground(Color.LIGHT_GRAY);

		initComponents();
		setupLayout();
		setupActions();

		// Carga inicial de datos
		loadInitialData();
	}

	private void initComponents() {
		// Panel Superior
		panelSuperior = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
		panelSuperior.setBackground(barcaBlue);

		lblVs = new JLabel("Partido: " + FCB_NAME + " vs " + RMA_NAME);
		lblVs.setFont(new Font("Arial", Font.BOLD, 16));
		lblVs.setForeground(Color.WHITE);

		btnIniciarSimulacion = new JButton("Iniciar Simulación");
		styleButton(btnIniciarSimulacion, barcaRed, Color.WHITE);

		btnReiniciar = new JButton("Reiniciar");
		styleButton(btnReiniciar, barcaYellow, Color.BLACK);
		btnReiniciar.setEnabled(false); // Inicialmente desactivado

		// Panel Central y Marcador
		panelCentral = new JPanel(new BorderLayout(5, 5));
		panelCentral.setBackground(Color.LIGHT_GRAY);

		panelMarcador = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5)); // Más espacio horizontal
		panelMarcador.setBackground(Color.DARK_GRAY); // Fondo oscuro para el marcador

		lblEquipoLocal = new JLabel(FCB_NAME);
		lblEquipoLocal.setFont(new Font("Arial", Font.BOLD, 20));
		lblEquipoLocal.setForeground(barcaYellow); // Color Barça

		lblScoreLocal = new JLabel("0");
		lblScoreLocal.setFont(new Font("Arial", Font.BOLD, 24));
		lblScoreLocal.setForeground(Color.WHITE);

		JLabel lblSeparadorMarcador = new JLabel("-");
		lblSeparadorMarcador.setFont(new Font("Arial", Font.BOLD, 24));
		lblSeparadorMarcador.setForeground(Color.WHITE);

		lblScoreVisitante = new JLabel("0");
		lblScoreVisitante.setFont(new Font("Arial", Font.BOLD, 24));
		lblScoreVisitante.setForeground(Color.WHITE);

		lblEquipoVisitante = new JLabel(RMA_NAME);
		lblEquipoVisitante.setFont(new Font("Arial", Font.BOLD, 20));
		lblEquipoVisitante.setForeground(realMadridWhite); // Color Blanco Madrid

		// Log de Eventos
		logArea = new JTextArea(15, 50);
		logArea.setEditable(false);
		logArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
		logArea.setLineWrap(true);
		logArea.setWrapStyleWord(true);
		logArea.setBorder(BorderFactory.createEmptyBorder(5, 8, 5, 5));
		// Hacer que el scroll siga automáticamente el texto añadido
		DefaultCaret caret = (DefaultCaret) logArea.getCaret();
		caret.setUpdatePolicy(DefaultCaret.ALWAYS_UPDATE);
		scrollPaneLog = new JScrollPane(logArea);
		scrollPaneLog.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
		scrollPaneLog.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

		// Barra de Progreso
		progressBar = new JProgressBar(0, MAX_MINUTES);
		progressBar.setStringPainted(true);
		progressBar.setFont(new Font("Arial", Font.PLAIN, 12));
		progressBar.setForeground(barcaRed);
		progressBar.setBackground(Color.WHITE);
		progressBar.setPreferredSize(new Dimension(progressBar.getPreferredSize().width, 25));
	}

	private void styleButton(JButton button, Color background, Color foreground) {
		button.setBackground(background);
		button.setForeground(foreground);
		button.setFont(new Font("Arial", Font.BOLD, 12));
		button.setFocusPainted(false);
		button.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(foreground, 1),
				BorderFactory.createEmptyBorder(5, 15, 5, 15)));
	}

	private void setupLayout() {
		// Añadir componentes al panel superior
		panelSuperior.add(lblVs);
		panelSuperior.add(btnIniciarSimulacion);
		panelSuperior.add(btnReiniciar);

		// Añadir componentes al panel marcador
		panelMarcador.add(lblEquipoLocal);
		panelMarcador.add(lblScoreLocal);
		panelMarcador.add(new JLabel(" - ") {
			/**
			 * 
			 */
			private static final long serialVersionUID = 1L;

			{
				setFont(new Font("Arial", Font.BOLD, 24));
				setForeground(Color.WHITE);
			}
		});
		panelMarcador.add(lblScoreVisitante);
		panelMarcador.add(lblEquipoVisitante);

		// Añadir componentes al panel central
		panelCentral.add(panelMarcador, BorderLayout.NORTH);
		panelCentral.add(scrollPaneLog, BorderLayout.CENTER);
		panelCentral.add(progressBar, BorderLayout.SOUTH);

		// Añadir paneles principales al panel de la pestaña
		add(panelSuperior, BorderLayout.NORTH);
		add(panelCentral, BorderLayout.CENTER);
	}

	private void setupActions() {
		btnIniciarSimulacion.addActionListener(e -> startSimulation());
		btnReiniciar.addActionListener(e -> resetSimulation());
	}

	private void loadInitialData() {
		try {
			// Cargar plantillas completas y guardarlas
			fullPlantillaLocal = loadPlantilla(FCB_PLANTILLA_PATH); // Carga y guarda
			equipoLocal = loadEquipo(FCB_NAME, "Hansi Flick", Entrenador.Estrategia.OFENSIVA, fullPlantillaLocal,
					FCB_ALINEACION_PATH); // Pasa la plantilla completa

			fullPlantillaVisitante = loadPlantilla(RMA_PLANTILLA_PATH); // Carga y guarda
			equipoVisitante = loadEquipo(RMA_NAME, "Carlo Ancelotti", Entrenador.Estrategia.EQUILIBRADA,
					fullPlantillaVisitante, RMA_ALINEACION_PATH); // Pasa la plantilla completa

			if (equipoLocal != null && equipoVisitante != null && !fullPlantillaLocal.isEmpty()
					&& !fullPlantillaVisitante.isEmpty()) {
				partidoActual = new Partido(equipoLocal, equipoVisitante);
				resetSimulationDisplay();
				logArea.setText("Equipos cargados. Listo para simular.\n");
				btnIniciarSimulacion.setEnabled(true);
			} else {
				logArea.setText(
						"Error: No se pudieron cargar los equipos o plantillas completas. Revisa los archivos CSV/TXT.\n");
				btnIniciarSimulacion.setEnabled(false);
			}

		} catch (FileNotFoundException fnfe) {
			logArea.setText("Error crítico: Archivo no encontrado - " + fnfe.getMessage()
					+ "\nVerifica las rutas de los archivos.");
			JOptionPane.showMessageDialog(this, "Error al cargar archivo: " + fnfe.getMessage(), "Error de Carga",
					JOptionPane.ERROR_MESSAGE);
			btnIniciarSimulacion.setEnabled(false);
		} catch (Exception ex) {
			logArea.setText("Error inesperado al cargar datos: " + ex.getMessage());
			JOptionPane.showMessageDialog(this, "Error inesperado: " + ex.getMessage(), "Error",
					JOptionPane.ERROR_MESSAGE);
			ex.printStackTrace();
			btnIniciarSimulacion.setEnabled(false);
		}
	}

	// --- Métodos de Carga ---

	private Map<String, Jugador> loadPlantilla(String csvPath) throws FileNotFoundException {
		Map<String, Jugador> plantilla = new HashMap<>();
		try (Scanner sc = new Scanner(new File(csvPath))) {
			if (sc.hasNextLine())
				sc.nextLine();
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
						// Usamos JugadorImpl porque Jugador es abstracta
						Jugador j = new JugadorImpl(nombre, dorsal, posicion, edad, valoracion);
						plantilla.put(nombre, j);
					} catch (NumberFormatException e) {
						System.err.println("Error formato numérico en plantilla (" + csvPath + "): " + linea);
					}
				} else {
					System.err.println("Línea inválida en plantilla (" + csvPath + "): " + linea);
				}
			}
		}
		return plantilla;
	}

	private Equipo loadEquipo(String nombreEquipo, String nombreEntrenador, Entrenador.Estrategia estrategia,
			Map<String, Jugador> plantillaCompleta, String alineacionPath) throws FileNotFoundException {

		Entrenador entrenador = new Entrenador(nombreEntrenador, estrategia);
		Equipo equipo = new Equipo(nombreEquipo, entrenador);
		List<Jugador> jugadoresAlineacion = new ArrayList<>(); // Lista TEMPORAL para los titulares

		// Leer alineación TXT
		try (Scanner sc = new Scanner(new File(alineacionPath))) {
			while (sc.hasNextLine()) {
				String linea = sc.nextLine().trim();
				if (linea.isEmpty() || linea.startsWith("---") || linea.startsWith("Formación:")) {
					continue;
				}
				if (linea.contains(":")) {
					String[] partes = linea.split(":", 2);
					if (partes.length == 2) {
						String nombreJugador = partes[1].trim();
						Jugador jugador = plantillaCompleta.get(nombreJugador);
						if (jugador != null) {
							// Añadir a la lista temporal de titulares
							jugadoresAlineacion.add(jugador);
						} else {
							System.err.println("Jugador '" + nombreJugador + "' de la alineación (" + alineacionPath
									+ ") no encontrado en la plantilla " + nombreEquipo);
						}
					} else {
						System.err.println("Línea inválida en alineación (" + alineacionPath + "): " + linea);
					}
				} else {
					System.err.println("Línea ignorada en alineación (" + alineacionPath + "): " + linea);
				}
			}
		} catch (FileNotFoundException e) {
			System.err.println("Error: No se encontró el archivo de alineación: " + alineacionPath);
			throw e;
		}

		if (jugadoresAlineacion.size() != 11) { // Ser más estricto con 11
			System.err.println("Advertencia/Error: La alineación para " + nombreEquipo
					+ " NO tiene exactamente 11 jugadores encontrados (" + jugadoresAlineacion.size()
					+ "). La simulación puede ser incorrecta.");
		}

		equipo.setJugadores(jugadoresAlineacion); // Asignar la lista de titulares al equipo

		System.out.println(
				"Equipo " + nombreEquipo + " cargado con " + equipo.getJugadores().size() + " jugadores titulares.");
		return equipo;
	}

	// --- Control de Simulación ---

	private void startSimulation() {
		if (equipoLocal == null || equipoVisitante == null) {
			JOptionPane.showMessageDialog(this, "Los equipos no están cargados correctamente.", "Error",
					JOptionPane.ERROR_MESSAGE);
			return;
		}

		// Reinicia el estado del partido y la pantalla
		resetSimulationDisplay();
		partidoActual = new Partido(equipoLocal, equipoVisitante); // Crea un nuevo objeto Partido
		logArea.setText("Iniciando simulación: " + FCB_NAME + " vs " + RMA_NAME + "\n---\n");

		btnIniciarSimulacion.setEnabled(false);
		btnReiniciar.setEnabled(true);

		// Inicia el SwingWorker
		currentWorker = new SimulationWorker();
		currentWorker.execute();
	}

	private void resetSimulationDisplay() {
		lblScoreLocal.setText("0");
		lblScoreVisitante.setText("0");
		progressBar.setValue(0);
		logArea.setText(""); // Limpiar log
		if (partidoActual != null) {
			partidoActual.resetEstadoPartido();
		}
	}

	private void resetSimulation() {
		if (currentWorker != null && !currentWorker.isDone()) {
			currentWorker.cancel(true);
		}
		resetSimulationDisplay();
		logArea.setText("Simulación reiniciada. Listo para simular de nuevo.\n");
		if (partidoActual == null && equipoLocal != null && equipoVisitante != null) {
			partidoActual = new Partido(equipoLocal, equipoVisitante);
		} else if (partidoActual != null) {
			partidoActual.resetEstadoPartido(); // Asegurar reset si no se recarga
		} else {
			loadInitialData(); // Recargar si hubo problemas iniciales
		}
	}

	// --- SwingWorker para Simulación Asíncrona ---
	private class SimulationWorker extends SwingWorker<Void, Object> {

		private final long delayPerMinute = SIMULATION_DURATION_MS / MAX_MINUTES;

		@Override
		protected Void doInBackground() throws Exception {
			for (int minuto = 1; minuto <= MAX_MINUTES && !isCancelled(); minuto++) {
				// 1. Simular eventos para este minuto (devuelve una Lista)
				List<EventoPartido> eventos = simulateMinuteEvents(minuto);

				// 2. Si hubo eventos, publicarlos UNO POR UNO
				if (!eventos.isEmpty()) {
					for (EventoPartido ev : eventos) {
						publish(ev); // Publicar cada evento individualmente
					}
				}

				// 3. Publicar el progreso (minuto actual)
				publish(minuto);

				// 4. Pausa controlada
				try {
					Thread.sleep(delayPerMinute);
				} catch (InterruptedException e) {
					if (isCancelled()) {
						break;
					}
					Thread.currentThread().interrupt();
				}
			}
			return null;
		}

		@Override
		protected void process(List<Object> chunks) {
			// Este método se ejecuta en el único hilo seguro para modificar componentes de
			// la GUI en Swing
			// Recorrer la lista de 'chunks' (pedazos) de datos recibidos
			for (Object chunk : chunks) {
				if (chunk instanceof Integer) {
					// Actualizar barra de progreso
					progressBar.setValue((Integer) chunk);
					progressBar.setString(String.format("Minuto %d / %d", (Integer) chunk, MAX_MINUTES));
				} else if (chunk instanceof EventoPartido) {
					// Procesar y mostrar evento
					EventoPartido evento = (EventoPartido) chunk;
					partidoActual.agregarEvento(evento); // Añadir al registro del partido
					String logEntry = formatEvent(evento);
					logArea.append(logEntry + "\n");

					// Actualizar marcador si es un gol
					if (evento instanceof Gol) {
						Gol gol = (Gol) evento;
						Equipo equipoAnotador = findTeamOfPlayer(gol.getJugadorInvolucrado());

						if (gol.isEnPropiaPuerta()) {
							// Gol en propia, suma al equipo contrario
							if (equipoAnotador == equipoLocal) {
								partidoActual.actualizarMarcador(RMA_NAME, 1);
							} else {
								partidoActual.actualizarMarcador(FCB_NAME, 1);
							}
						} else {
							// Gol normal, suma al equipo del jugador
							if (equipoAnotador == equipoLocal) {
								partidoActual.actualizarMarcador(FCB_NAME, 1);
							} else {
								partidoActual.actualizarMarcador(RMA_NAME, 1);
							}
						}
						lblScoreLocal.setText(String.valueOf(partidoActual.getGolesLocal()));
						lblScoreVisitante.setText(String.valueOf(partidoActual.getGolesVisitante()));
					}
				}
			}
			// Asegura que el texto nuevo sea visible si el log crece
			logArea.setCaretPosition(logArea.getDocument().getLength());
		}

		@Override
		protected void done() {
			// Se ejecuta en el hilo cuando doInBackground termina o es cancelado
			try {
				if (isCancelled()) {
					logArea.append("---\nSimulación Cancelada.\n");
					progressBar.setValue(0); // O mantener el valor donde se canceló
					progressBar.setString("Cancelado");
				} else {
					get(); // Llama a get para capturar cualquier excepción de doInBackground
					logArea.append("---\nFinal del Partido\n");
					progressBar.setValue(MAX_MINUTES);
					progressBar.setString("Finalizado");
					// Mostrar el resultado final
					String resultadoFinal = String.format("Resultado Final: %s %d - %d %s", FCB_NAME,
							partidoActual.getGolesLocal(), partidoActual.getGolesVisitante(), RMA_NAME);
					logArea.append(resultadoFinal + "\n");

				}
			} catch (Exception e) {
				logArea.append("---\nError durante la simulación: " + e.getMessage() + "\n");
				e.printStackTrace(); 
			} finally {
				btnIniciarSimulacion.setEnabled(true); // Permitir simular de nuevo
				btnReiniciar.setEnabled(true); // Mantener reiniciar activo
				currentWorker = null; // Limpiar referencia al worker terminado
			}
			// Asegura que el último mensaje sea visible
			logArea.setCaretPosition(logArea.getDocument().getLength());
		}
	}

	// --- Lógica de Simulación ---
	private List<EventoPartido> simulateMinuteEvents(int minuto) {
		List<EventoPartido> eventosDelMinuto = new ArrayList<>();
		double chanceOfEvent = 0.16; // 16% de probabilidad de que "algo" suceda en ese minuto

		if (random.nextDouble() < chanceOfEvent) {
			// Si el número aleatorio es menor que 0.16 (esto ocurre el 16% de las veces), ocurrirá un evento
			// Se genera un número aleatorio entre 0.0 y 1.0 para dividir la probabilidad entre los diferentes eventos
			double eventTypeRoll = random.nextDouble();

			if (eventTypeRoll < 0.55) { // 55% -> Intento de Gol (entre 0.0 y 0.5499...)
				Gol gol = simulateGolAttempt(minuto);
				if (gol != null) {
					// Si se marcó gol normal, intentar generar y 'asociar' asistencia
					if (!gol.isEnPropiaPuerta()) {
						Asistencia asistencia = simulateAsistencia(minuto, gol);
						if (asistencia != null) {
							gol.setAsistencia(asistencia); // <-- Asociar al Gol
						}
					}
					// Añadir el Gol a la lista de eventos
					eventosDelMinuto.add(gol);
				}
			} else if (eventTypeRoll < 0.85) { // 30% -> Tarjeta (entre 0.55 y 0.8499...)
				Tarjeta tarjeta = simulateTarjeta(minuto);
				if (tarjeta != null) {
					eventosDelMinuto.add(tarjeta);
				}
			} else { // 15% -> Cambio (entre 0.85 y 0.999...)
				Cambio cambio = simulateCambio(minuto);
				if (cambio != null) {
					eventosDelMinuto.add(cambio);
				}
			}
		}
		return eventosDelMinuto;
	}
	
	// ---------- RESUMEN DE LÓGICA DE SIMULACIÓN ----------
	// Gol (Intento): 0.16 * 0.55 = 0.088 (8.8% por minuto)
	// Tarjeta: 0.16 * 0.30 = 0.048 (4.8% por minuto)
	// Cambio: 0.16 * 0.15 = 0.024 (2.4% por minuto)
	// Ningún Evento: 1.00 - 0.16 = 0.84 (84% por minuto)

	
	// Método de intento de generar gol
	private Gol simulateGolAttempt(int minuto) {
		// Decidir qué equipo marca
		Equipo attackingTeam;
		Equipo defendingTeam;
		double localChance = calculateTeamAttackStrength(equipoLocal)
				/ (calculateTeamAttackStrength(equipoLocal) + calculateTeamAttackStrength(equipoVisitante));

		if (random.nextDouble() < localChance) {
			attackingTeam = equipoLocal;
			defendingTeam = equipoVisitante;
		} else {
			attackingTeam = equipoVisitante;
			defendingTeam = equipoLocal;
		}

		// ¿Gol en propia?
		double ownGoalChance = 0.02; // 2% de probabilidad
		if (random.nextDouble() < ownGoalChance) {
			Jugador unfortunateDefender = getRandomPlayer(defendingTeam);
			if (unfortunateDefender != null) {
				return new Gol(minuto, unfortunateDefender, true);
			}
		} else {
			// Gol normal
			Jugador scorer = getRandomAttackingPlayer(attackingTeam);
			if (scorer != null) {
				// Verificar si la posición del jugador NO es "Portero"
				if (!"Portero".equalsIgnoreCase(scorer.getPosicion())) {
					// Solo si NO es portero, se crea el evento de gol normal
					return new Gol(minuto, scorer, false);
				} else {
					return null; // Anular el gol
				}
			}
		}
		// Si no se cumplió ninguna condición de gol
		return null;
	}

	private Asistencia simulateAsistencia(int minuto, Gol gol) {
		// 1. Validaciones iniciales:
		// Solo hay asistencia si hay un gol válido y NO es en propia puerta.
		if (gol == null || gol.isEnPropiaPuerta()) {
			return null;
		}

		// 2. Probabilidad base de que un gol normal tenga asistencia:
		double chanceOfAssist = 0.75; // 75% probabilidad
		if (random.nextDouble() < chanceOfAssist) {

			// 3. Identificar el equipo que marcó:
			Equipo attackingTeam = findTeamOfPlayer(gol.getJugadorInvolucrado());
			if (attackingTeam == null) {
				// Esto no debería ocurrir si el goleador es válido, pero por seguridad:
				System.err.println("Error en simulateAsistencia: No se pudo encontrar el equipo del goleador "
						+ gol.getJugadorInvolucrado().getNombre());
				return null;
			}

			// 4. Buscar un posible asistente:
			Jugador assister = null;
			int attempts = 0;
			final int MAX_ASSIST_ATTEMPTS = 15; // Intentar encontrar un asistente válido varias veces

			while (assister == null && attempts < MAX_ASSIST_ATTEMPTS) {
				// Obtener un jugador aleatorio del equipo atacante (que no esté expulsado)
				Jugador potentialAssister = getRandomPlayer(attackingTeam);

				// Verificar si es válido: no nulo, diferente al goleador
				if (potentialAssister != null && !potentialAssister.equals(gol.getJugadorInvolucrado())) {
					// Considerar si NO es un portero
					if (!"Portero".equalsIgnoreCase(potentialAssister.getPosicion())) {
						assister = potentialAssister; // Encontrado un asistente válido (no portero)
						break; // Salir del bucle while
					}
					// Si es portero, se ignora y se sigue buscando (el bucle while continúa)
				}
				attempts++;
			} 

			// 5. Si se encontró un asistente válido (y no portero):
			if (assister != null) {
				// Elegir un tipo de asistencia al azar
				Asistencia.TipoAsistencia[] tipos = Asistencia.TipoAsistencia.values();
				Asistencia.TipoAsistencia tipoElegido = tipos[random.nextInt(tipos.length)];

				// Crear y devolver el objeto Asistencia
				return new Asistencia(gol.getMinuto(), assister, tipoElegido);
			}
		}

		// 6. Si no se cumplió la probabilidad inicial (chanceOfAssist) o no se encontró asistente válido:
		return null;
	}

	private Cambio simulateCambio(int minuto) {
		// --- Probabilidad y Límite de Cambios (sin cambios respecto a la versión anterior) ---
		if (minuto < 46 && random.nextDouble() > 0.15) {
			return null;
		}

		Equipo teamMakingChange = (random.nextBoolean()) ? equipoLocal : equipoVisitante;
		boolean esLocal = (teamMakingChange == equipoLocal);
		int cambiosHechos = esLocal ? partidoActual.getCambiosRealizadosLocal(): partidoActual.getCambiosRealizadosVisitante();
		final int MAX_CAMBIOS = 5;
		if (cambiosHechos >= MAX_CAMBIOS) {
			return null;
		}

		// --- Elegir jugador a salir (sin cambios) ---
		List<Jugador> jugadoresActivos = teamMakingChange.getJugadores();
		Jugador jugadorSaliente = null;
		List<Jugador> potentialOutgoing = new ArrayList<>();
		for (Jugador j : jugadoresActivos) {
			if (!partidoActual.isExpulsado(j)) {
				potentialOutgoing.add(j);
			}
		}
		if (potentialOutgoing.isEmpty())
			return null;
		jugadorSaliente = potentialOutgoing.get(random.nextInt(potentialOutgoing.size()));

		// --- INICIO: Lógica de Restricción de Porteros ---

		// 1. Determinar si el saliente es portero (usando el String de posición)
		boolean salienteEsPortero = "Portero".equalsIgnoreCase(jugadorSaliente.getPosicion());

		// 2. Elegir jugador a entrar filtrando por posición
		Map<String, Jugador> plantillaCompletaEquipo = esLocal ? fullPlantillaLocal : fullPlantillaVisitante;
		if (plantillaCompletaEquipo == null || plantillaCompletaEquipo.isEmpty()) {
			System.err
					.println("Error: Plantilla completa no disponible para cambio en " + teamMakingChange.getNombre());
			return null;
		}

		Jugador jugadorEntrante = null;
		List<Jugador> potentialIncoming = new ArrayList<>(); // Lista de candidatos VÁLIDOS

		for (Jugador jPlantilla : plantillaCompletaEquipo.values()) {
			// Comprobar si está activo
			boolean estaActivo = false;
			for (Jugador jActivo : jugadoresActivos) {
				if (jActivo.getNombre().equals(jPlantilla.getNombre())) {
					estaActivo = true;
					break;
				}
			}

			// Si NO está activo y NO está expulsado, comprobar la regla del portero
			if (!estaActivo && !partidoActual.isExpulsado(jPlantilla)) {
				boolean entranteEsPortero = "Portero".equalsIgnoreCase(jPlantilla.getPosicion());

				// Aplicar la regla:
				// - Si el saliente es Portero, el entrante TAMBIÉN debe ser Portero.
				// - Si el saliente NO es Portero, el entrante TAMPOCO debe ser Portero.
				// En resumen: sus estados de esPortero deben ser iguales
				if (salienteEsPortero == entranteEsPortero) {
					potentialIncoming.add(jPlantilla); // Añadir a la lista de candidatos válidos
				}
			}
		}

		// Si no hay suplentes válidos según la regla, no hay cambio
		if (potentialIncoming.isEmpty()) {
			return null;
		}
		jugadorEntrante = potentialIncoming.get(random.nextInt(potentialIncoming.size()));

		// --- Realizar el cambio LÓGICO (Actualizar lista activos) ---
		int indexSaliente = -1;
		for (int i = 0; i < jugadoresActivos.size(); i++) {
			if (jugadoresActivos.get(i).getNombre().equals(jugadorSaliente.getNombre())) {
				indexSaliente = i;
				break;
			}
		}
		if (indexSaliente != -1) {
			jugadoresActivos.set(indexSaliente, jugadorEntrante);
		} else {
			System.err.println(
					"Error CRÍTICO: No se encontró al saliente " + jugadorSaliente.getNombre() + " en activos.");
			return null;
		}

		// --- Resto del método ---
		partidoActual.addJugadorExpulsado(jugadorSaliente); // "Expulsar" simbólicamente
		partidoActual.registrarCambio(teamMakingChange); // Incrementar contador
		Cambio.MotivoCambio[] motivos = Cambio.MotivoCambio.values(); // Elegir motivo
		Cambio.MotivoCambio motivoElegido = motivos[random.nextInt(motivos.length)];

		return new Cambio(minuto, jugadorEntrante, jugadorSaliente, motivoElegido); // Crear evento
	}

	private Tarjeta simulateTarjeta(int minuto) {
		// Decidir qué equipo comete la falta
		Equipo foulingTeam;
		double localFoulChance = calculateTeamDefenseAggression(equipoLocal)
				/ (calculateTeamDefenseAggression(equipoLocal) + calculateTeamDefenseAggression(equipoVisitante));

		if (random.nextDouble() < localFoulChance) {
			foulingTeam = equipoLocal;
		} else {
			foulingTeam = equipoVisitante;
		}

		Jugador playerFouling = getRandomDefensivePlayer(foulingTeam); // Filtrar expulsados
		if (playerFouling == null)
			playerFouling = getRandomPlayer(equipoVisitante); // Fallback, también filtra

		if (playerFouling != null) {
			// >>> ¡IMPORTANTE! VERIFICAR SI YA ESTÁ EXPULSADO <<<
			if (partidoActual.isExpulsado(playerFouling)) {
				return null; // No puede recibir más tarjetas si ya está fuera
			}

			String tipoTarjeta;
			boolean esSegundaAmarilla = partidoActual.tieneAmarilla(playerFouling);

			if (esSegundaAmarilla) {
				tipoTarjeta = "Roja (2ª Amarilla)";
				// >>> ¡IMPORTANTE! REGISTRAR EXPULSIÓN <<<
				partidoActual.addJugadorExpulsado(playerFouling);
			} else {
				// Es la primera amarilla o roja directa
				if (random.nextDouble() < 0.10) { // 10% Roja directa
					tipoTarjeta = "Roja";
					// >>> ¡IMPORTANTE! REGISTRAR EXPULSIÓN <<<
					partidoActual.addJugadorExpulsado(playerFouling);
				} else {
					tipoTarjeta = "Amarilla";
					// Registrar que este jugador ahora tiene una amarilla
					partidoActual.addJugadorConAmarilla(playerFouling);
				}
			}
			return new Tarjeta(minuto, playerFouling, tipoTarjeta);
		}
		return null;
	}

	// --- Helpers para Lógica de Simulación ---

	private double calculateTeamAttackStrength(Equipo e) {
		if (e == null || e.getJugadores() == null || e.getJugadores().isEmpty())
			return 1.0; // Valor base mínimo
		double totalRating = 0;
		int count = 0;
		for (Jugador j : e.getJugadores()) {
			// Dar más peso a delanteros y centrocampistas ofensivos
			double weight = 1.0;
			if (j instanceof Delantero)
				weight = 1.5;
			else if (j instanceof Centrocampista)
				weight = 1.2; 
			totalRating += j.getValoracion() * weight;
			count++;
		}
		double avgRating = (count > 0) ? totalRating / count : 5.0; // Rating medio ponderado
		// Ajustar por estrategia
		if (e.getEntrenador().getEstrategia() == Entrenador.Estrategia.OFENSIVA)
			avgRating *= 1.15;
		if (e.getEntrenador().getEstrategia() == Entrenador.Estrategia.DEFENSIVA)
			avgRating *= 0.9;
		return Math.max(1.0, avgRating); // Asegurar mínimo
	}

	private double calculateTeamDefenseAggression(Equipo e) {
		if (e == null || e.getJugadores() == null || e.getJugadores().isEmpty())
			return 1.0;
		double totalRating = 0;
		int count = 0;
		for (Jugador j : e.getJugadores()) {
			// Dar más peso a defensas y centrocampistas defensivos
			double weight = 1.0;
			if (j instanceof Defensa)
				weight = 1.4;
			else if (j instanceof Centrocampista)
				weight = 1.1;
			// La valoración aquí podría interpretarse como 'calidad defensiva'
			totalRating += j.getValoracion() * weight;
			count++;
		}
		double avgRating = (count > 0) ? totalRating / count : 5.0;
		// Ajustar por estrategia
		if (e.getEntrenador().getEstrategia() == Entrenador.Estrategia.DEFENSIVA)
			avgRating *= 1.1;
		if (e.getEntrenador().getEstrategia() == Entrenador.Estrategia.OFENSIVA)
			avgRating *= 0.95;
		return Math.max(1.0, avgRating);
	}

	// Este método obtiene un jugador ALEATORIO de la lista de jugadores ACTUALMENTE
	// ACTIVOS (los 11 en campo, modificados por cambios)
	private Jugador getRandomPlayer(Equipo equipo) {
		if (equipo == null || equipo.getJugadores() == null || equipo.getJugadores().isEmpty()) {
			System.err.println("Error en getRandomPlayer: Equipo o lista de jugadores vacía/null para "
					+ (equipo != null ? equipo.getNombre() : "equipo null"));
			return null;
		}
		// --- Usar la lista de jugadores ACTIVOS del equipo ---
		List<Jugador> jugadoresActivos = equipo.getJugadores();
		// ---------------------------------------------------
		if (jugadoresActivos.isEmpty()) {
			System.err.println("Error en getRandomPlayer: Lista de jugadores activos vacía para " + equipo.getNombre());
			return null;
		}

		// Crear una lista temporal de jugadores elegibles (no expulsados)
		List<Jugador> elegibles = new ArrayList<>();
		for (Jugador j : jugadoresActivos) {
			if (!partidoActual.isExpulsado(j)) {
				elegibles.add(j);
			}
		}

		// Si no quedan jugadores elegibles
		if (elegibles.isEmpty()) {
			return null;
		}

		// Elegir uno al azar de los elegibles
		return elegibles.get(random.nextInt(elegibles.size()));
	}

	// Obtiene un DEFENSOR (Defensa o Medio) de la lista de jugadores ACTIVOS
	private Jugador getRandomDefensivePlayer(Equipo equipo) {
		if (equipo == null || equipo.getJugadores() == null || equipo.getJugadores().isEmpty())
			return null;

		// --- Usar la lista de jugadores ACTIVOS del equipo ---
		List<Jugador> jugadoresActivos = equipo.getJugadores();
		// ---------------------------------------------------
		if (jugadoresActivos.isEmpty())
			return null;

		List<Jugador> potentialDefenders = new ArrayList<>();
		for (Jugador j : jugadoresActivos) { // Iterar sobre ACTIVOS
			// Filtrar activos, no expulsados Y que sean defensas/medios
			if (!partidoActual.isExpulsado(j) && (j instanceof Defensa || j instanceof Centrocampista
					|| "Defensa".equalsIgnoreCase(j.getPosicion())
					|| "Centrocampista".equalsIgnoreCase(j.getPosicion()))) {
				potentialDefenders.add(j);
			}
		}

		if (!potentialDefenders.isEmpty()) {
			return potentialDefenders.get(random.nextInt(potentialDefenders.size()));
		}

		// Fallback: si no quedan defensores elegibles, intenta con CUALQUIER jugador activo elegible
		return getRandomPlayer(equipo);
	}

	private Jugador getRandomAttackingPlayer(Equipo equipo) {
		if (equipo == null || equipo.getJugadores() == null || equipo.getJugadores().isEmpty())
			return null;

		List<Jugador> potentialAttackers = new ArrayList<>();
		for (Jugador j : equipo.getJugadores()) {
			// >>> ¡IMPORTANTE! FILTRAR EXPULSADOS <<<
			if (!partidoActual.isExpulsado(j) && (j instanceof Delantero || j instanceof Centrocampista)) {
				potentialAttackers.add(j);
			}
		}

		if (!potentialAttackers.isEmpty()) {
			return potentialAttackers.get(random.nextInt(potentialAttackers.size()));
		}
		// Fallback a cualquier jugador NO expulsado
		return getRandomPlayer(equipo);
	}

	// --- Helpers Varios ---
	private Equipo findTeamOfPlayer(Jugador jugador) {
		if (equipoLocal != null && equipoLocal.getJugadores().contains(jugador)) {
			return equipoLocal;
		}
		if (equipoVisitante != null && equipoVisitante.getJugadores().contains(jugador)) {
			return equipoVisitante;
		}
		return null; // Jugador no encontrado en los equipos cargados
	}

	private String formatEvent(EventoPartido evento) {
		// --- 1. Determinar el equipo principal y su nombre formateado ---
		String teamName = "";
		Equipo equipoPrincipal = null;

		if (evento instanceof Cambio) {
			// Para cambio, el equipo relevante es el que realiza la acción
			Cambio cambio = (Cambio) evento;
			equipoPrincipal = findTeamOfPlayer(cambio.getJugadorSaliente());
			if (equipoPrincipal == null)
				equipoPrincipal = findTeamOfPlayer(cambio.getJugadorInvolucrado());
		} else {
			// Para otros eventos, es el equipo del jugador involucrado
			equipoPrincipal = findTeamOfPlayer(evento.getJugadorInvolucrado());
		}

		if (equipoPrincipal != null) {
			teamName = " (" + equipoPrincipal.getNombre() + ")"; // Formato "(Nombre Equipo)"
		}

		// --- 2. Construir el String según el tipo de evento ---
		int minuto = evento.getMinuto();
		String prefix = String.format("Min %d: ", minuto); 

		if (evento instanceof Gol) {
			Gol gol = (Gol) evento;
			String jugadorGol = gol.getJugadorInvolucrado().getNombre();
			String tipoGol = gol.isEnPropiaPuerta() ? " (Propia Puerta)" : "";
			String baseGol = String.format("¡GOL! - %s%s%s", jugadorGol, teamName, tipoGol);

			// Comprobar si hay asistencia asociada
			Asistencia asistencia = gol.getAsistencia();
			if (asistencia != null) {
				String jugadorAsist = asistencia.getJugadorInvolucrado().getNombre();
				Equipo equipoAsist = findTeamOfPlayer(asistencia.getJugadorInvolucrado());
				String teamNameAsist = (equipoAsist != null) ? " (" + equipoAsist.getNombre() + ")" : "";
				String tipoAsist = "[" + asistencia.getTipoAsistencia() + "]";
				// Añadir la parte de la asistencia
				baseGol += String.format(" -> ASISTENCIA - %s%s %s", jugadorAsist, teamNameAsist, tipoAsist);
			}
			return prefix + baseGol; // Devolver Min X: ¡GOL!...

		} else if (evento instanceof Tarjeta) {
			Tarjeta tarjeta = (Tarjeta) evento;
			String jugador = tarjeta.getJugadorInvolucrado().getNombre();
			String tipoTarjeta = tarjeta.getTipoTarjeta();
			String tipoFormatted = tipoTarjeta.toUpperCase();
			if (tipoTarjeta.contains("2ª Amarilla")) {
				tipoFormatted = "ROJA (2ª Amarilla)";
			}
			return prefix + String.format("Tarjeta %s - %s%s", tipoFormatted, jugador, teamName); // Devolver Min X:
																									// Tarjeta...

		} else if (evento instanceof Cambio) {
			Cambio cambio = (Cambio) evento;
			String entrante = cambio.getJugadorInvolucrado().getNombre();
			String saliente = cambio.getJugadorSaliente().getNombre();
			String motivo = "[" + cambio.getMotivoCambio() + "]";
			return prefix + String.format("CAMBIO%s - %s -> %s %s", teamName, saliente, entrante, motivo); // Devolver
																											// Min X:
																											// CAMBIO...

		}

		else {
			// Fallback para eventos no reconocidos explícitamente
			String jugador = evento.getJugadorInvolucrado().getNombre();
			return prefix + String.format("Evento Desconocido - %s%s", jugador, teamName);
		}
	}
}
