package laboratorio_evaluado.vista;

import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.DefaultComboBoxModel;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.border.AbstractBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.plaf.basic.BasicSplitPaneDivider;
import javax.swing.plaf.basic.BasicSplitPaneUI;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import laboratorio_evaluado.modelo.DronEntregaAutonoma;
import laboratorio_evaluado.modelo.ReporteDiagnostico;

public class VistaGestionDrones extends JFrame {

    // Enums requeridos por ControladorDrones
    public enum Campo {
        TRACKING, MODELO, ALGORITMO, BATERIA, KILOMETROS, PAQUETES, EFECTIVIDAD, ALTITUD, CONSUMO
    }

    public enum TipoMensaje {
        INFO, EXITO, ERROR
    }

    // Estado del tema actual (inicia en Modo Oscuro)
    private boolean modoOscuro = true;

    // Variables dinámicas de paleta (Azul, Amarillo y Verde en ambos modos)
    private Color bgCanvas;
    private Color bgSurface;
    private Color bgSubtle;
    private Color borderMain;
    private Color textPrimary;
    private Color textSecondary;
    private Color accentYellow;
    private Color accentYellowHover;
    private Color accentBlue;
    private Color accentGreen;
    private Color errorCoral;

    // Colores intactos para el porcentaje de batería de los drones
    private final Color BATT_EMERALD = new Color(16, 185, 129);  // >= 50%
    private final Color BATT_AMBER   = new Color(245, 158, 11);  // 25% - 49%
    private final Color BATT_ROSE    = new Color(244, 63, 94);   // < 25%

    // Mapeo de campos y etiquetas de validación inline
    private final Map<Campo, ModernTextField> mapaCampos = new EnumMap<>(Campo.class);
    private final Map<Campo, JLabel> mapaErrores = new EnumMap<>(Campo.class);
    private final List<JLabel> etiquetasFormulario = new ArrayList<>();

    // Contenedores principales y divisores redimensionables dinámicamente
    private JPanel rootPanel;
    private JSplitPane splitPrincipal;
    private JSplitPane splitDerecho;
    private RoundedCard cardFormulario;
    private RoundedCard cardDiagnostico;
    private RoundedCard cardTabla;
    private RoundedCard cardKpiTotal;
    private RoundedCard cardKpiCriticos;
    private RoundedCard cardKpiBateria;
    private RoundedCard statusBanner;
    private JScrollPane scrollFormulario;
    private JScrollPane scrollTabla;

    // Etiquetas de títulos para cambio de tema
    private JLabel lblBrandTitle;
    private JLabel lblBrandDivider;
    private JLabel lblBrandSubtitle;
    private JLabel lblFormTitle;
    private JLabel lblFormDesc;
    private JLabel lblDiagTitle;
    private JLabel lblTableTitle;
    private JLabel lblHint;
    private JLabel lblTelemetriaConsumo;
    private JLabel lblStatusBar;

    // Componentes de entrada
    private ModernTextField txtTracking;
    private ModernTextField txtModelo;
    private JComboBox<String> cmbAlgoritmo;
    private DefaultComboBoxModel<String> modeloAlgoritmos;
    private ModernTextField txtBateria;
    private ModernTextField txtKilometros;
    private ModernTextField txtPaquetes;
    private ModernTextField txtEfectividad;
    private ModernTextField txtAltitud;
    private ModernTextField txtConsumo;

    // Botones
    private ModernButton btnToggleTema;
    private ModernButton btnResetLayout;
    private ModernButton btnAgregarAlgoritmo;
    private ModernButton btnEvaluarGuardar;
    private ModernButton btnLimpiar;
    private ModernButton btnCargarJson;
    private ModernButton btnGuardarJson;
    private ModernButton btnEliminarFila;

    // KPIs Dinámicos Superiores
    private JLabel lblKpiTotal;
    private JLabel lblKpiCriticos;
    private JLabel lblKpiBateriaMedia;

    // Diagnóstico y Telemetría Visual
    private PillBadge lblBadgeEstado;
    private JTextArea txtAreaDiagnostico;
    private BatteryGaugePanel gaugeBateria;
    private DronEntregaAutonoma dronActualMostrado;

    // Tabla Minimalista
    private JTable tablaHistorial;
    private DefaultTableModel modeloTabla;

    public VistaGestionDrones() {
        cargarPaleta(true);
        configurarVentana();
        inicializarInterfaz();
        configurarAtajosTeclado();
    }

    private void cargarPaleta(boolean oscuro) {
        this.modoOscuro = oscuro;
        if (oscuro) {
            bgCanvas          = new Color(9, 15, 29);     // #090F1D
            bgSurface         = new Color(15, 23, 42);    // #0F172A
            bgSubtle          = new Color(23, 37, 68);    // #172544
            borderMain        = new Color(37, 58, 102);   // #253A66
            textPrimary       = new Color(241, 245, 249); // #F1F5F9
            textSecondary     = new Color(148, 163, 184); // #94A3B8
            accentYellow      = new Color(250, 204, 21);  // #FACC15
            accentYellowHover = new Color(253, 224, 71);  // #FDE047
            accentBlue        = new Color(56, 189, 248);  // #38BDF8
            accentGreen       = new Color(16, 185, 129);  // #10B981
            errorCoral        = new Color(251, 113, 133); // #FB7185
        } else {
            bgCanvas          = new Color(239, 246, 255); // #EFF6FF
            bgSurface         = new Color(255, 255, 255); // #FFFFFF
            bgSubtle          = new Color(219, 234, 254); // #DBEAFE
            borderMain        = new Color(147, 197, 253); // #93C5FD
            textPrimary       = new Color(15, 23, 42);    // #0F172A
            textSecondary     = new Color(51, 65, 85);    // #334155
            accentYellow      = new Color(234, 179, 8);   // #EAB308
            accentYellowHover = new Color(250, 204, 21);  // #FACC15
            accentBlue        = new Color(2, 132, 199);   // #0284C7
            accentGreen       = new Color(5, 150, 105);   // #059669
            errorCoral        = new Color(225, 29, 72);   // #E11D48
        }
    }

    public void alternarTema() {
        cargarPaleta(!this.modoOscuro);
        aplicarTemaEnVivo();
    }

    private void aplicarTemaEnVivo() {
        getContentPane().setBackground(bgCanvas);
        rootPanel.setBackground(bgCanvas);

        btnToggleTema.setText(modoOscuro ? "☀ Modo Claro" : "☾ Modo Oscuro");
        btnToggleTema.actualizarColores(bgSubtle, accentYellow, borderMain);
        btnResetLayout.actualizarColores(bgSubtle, textPrimary, borderMain);
        btnAgregarAlgoritmo.actualizarColores(bgSubtle, accentGreen, borderMain);

        btnCargarJson.actualizarColores(bgSubtle, accentBlue, borderMain);
        btnGuardarJson.actualizarColores(bgSubtle, accentGreen, borderMain);
        btnLimpiar.actualizarColores(bgSubtle, textPrimary, borderMain);
        btnEvaluarGuardar.actualizarColores(accentYellow, new Color(9, 15, 29), accentYellow);
        btnEliminarFila.actualizarColores(bgSubtle, errorCoral, borderMain);

        lblBrandTitle.setForeground(modoOscuro ? accentYellow : accentBlue);
        lblBrandDivider.setForeground(borderMain);
        lblBrandSubtitle.setForeground(textSecondary);

        lblFormTitle.setForeground(modoOscuro ? accentYellow : accentBlue);
        lblFormDesc.setForeground(textSecondary);
        lblDiagTitle.setForeground(accentBlue);
        lblTableTitle.setForeground(accentGreen);
        lblHint.setForeground(textSecondary);
        lblTelemetriaConsumo.setForeground(modoOscuro ? accentYellow : textPrimary);

        cardFormulario.actualizarColores(bgSurface, borderMain);
        cardDiagnostico.actualizarColores(bgSurface, borderMain);
        cardTabla.actualizarColores(bgSurface, borderMain);
        cardKpiTotal.actualizarColores(bgSurface, borderMain);
        cardKpiCriticos.actualizarColores(bgSurface, borderMain);
        cardKpiBateria.actualizarColores(bgSurface, borderMain);
        statusBanner.actualizarColores(bgSurface, borderMain);

        scrollFormulario.getViewport().setBackground(bgSurface);

        lblKpiTotal.setForeground(accentBlue);
        lblKpiCriticos.setForeground(modoOscuro ? accentYellow : new Color(180, 83, 9));
        lblKpiBateriaMedia.setForeground(accentGreen);

        for (JLabel lbl : etiquetasFormulario) {
            lbl.setForeground(textSecondary);
        }

        for (ModernTextField tf : mapaCampos.values()) {
            tf.actualizarTema();
        }
        for (JLabel err : mapaErrores.values()) {
            err.setForeground(errorCoral);
        }

        estilizarCombo(cmbAlgoritmo);

        txtAreaDiagnostico.setForeground(textPrimary);
        txtAreaDiagnostico.setBackground(bgSubtle);
        txtAreaDiagnostico.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(borderMain, 1),
            new EmptyBorder(12, 16, 12, 16)
        ));

        tablaHistorial.setForeground(textPrimary);
        tablaHistorial.setBackground(bgSurface);
        tablaHistorial.setGridColor(bgSubtle);
        tablaHistorial.setSelectionBackground(bgSubtle);
        tablaHistorial.setSelectionForeground(modoOscuro ? accentYellow : textPrimary);

        JTableHeader header = tablaHistorial.getTableHeader();
        header.setForeground(accentBlue);
        header.setBackground(bgSubtle);
        header.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, borderMain));

        scrollTabla.setBorder(BorderFactory.createLineBorder(borderMain));
        scrollTabla.getViewport().setBackground(bgSurface);

        estilizarSplitPane(splitPrincipal);
        estilizarSplitPane(splitDerecho);

        if (dronActualMostrado != null) {
            actualizarPanelDiagnostico(dronActualMostrado);
        } else {
            lblBadgeEstado.actualizar("EN ESPERA", bgSubtle, textSecondary);
            gaugeBateria.repaint();
        }

        lblStatusBar.setForeground(accentBlue);
        repaint();
    }

    private void configurarVentana() {
        setTitle("AERO·OS — Telemetría y Diagnóstico de Flota Autónoma");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1340, 880);
        setMinimumSize(new Dimension(1120, 740));
        setLocationRelativeTo(null);
        getContentPane().setBackground(bgCanvas);
        setLayout(new BorderLayout());
    }

    private void configurarAtajosTeclado() {
        getRootPane().setDefaultButton(btnEvaluarGuardar);
    }

    private void inicializarInterfaz() {
        rootPanel = new JPanel(new BorderLayout(0, 16));
        rootPanel.setBackground(bgCanvas);
        rootPanel.setBorder(new EmptyBorder(18, 24, 18, 24));

        rootPanel.add(construirTopBar(), BorderLayout.NORTH);

        JPanel panelIzquierdo = construirPanelIzquierdo();
        JPanel panelDerecho = construirPanelDerecho();

        splitPrincipal = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, panelIzquierdo, panelDerecho);
        splitPrincipal.setResizeWeight(0.35);
        splitPrincipal.setDividerLocation(475);
        splitPrincipal.setContinuousLayout(true);
        splitPrincipal.setOneTouchExpandable(true);
        estilizarSplitPane(splitPrincipal);

        rootPanel.add(splitPrincipal, BorderLayout.CENTER);
        rootPanel.add(construirBarraEstado(), BorderLayout.SOUTH);

        add(rootPanel, BorderLayout.CENTER);
    }

    public void restablecerProporcionesSecciones() {
        splitPrincipal.setDividerLocation(475);
        splitDerecho.setDividerLocation(240);
        mostrarEstado("Proporciones de las secciones restablecidas.", TipoMensaje.INFO);
    }

    private void estilizarSplitPane(JSplitPane split) {
        split.setOpaque(false);
        split.setBorder(null);
        split.setDividerSize(10);
        split.setUI(new BasicSplitPaneUI() {
            @Override
            public BasicSplitPaneDivider createDefaultDivider() {
                return new BasicSplitPaneDivider(this) {
                    @Override
                    public void paint(Graphics g) {
                        Graphics2D g2 = (Graphics2D) g.create();
                        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                        g2.setColor(bgCanvas);
                        g2.fillRect(0, 0, getWidth(), getHeight());

                        g2.setColor(borderMain);
                        if (split.getOrientation() == JSplitPane.HORIZONTAL_SPLIT) {
                            int x = getWidth() / 2 - 1;
                            int y = getHeight() / 2 - 22;
                            g2.fillRoundRect(x, y, 3, 44, 3, 3);
                        } else {
                            int x = getWidth() / 2 - 22;
                            int y = getHeight() / 2 - 1;
                            g2.fillRoundRect(x, y, 44, 3, 3, 3);
                        }
                        g2.dispose();
                        super.paint(g);
                    }
                };
            }
        });
    }

    private JPanel construirTopBar() {
        JPanel header = new JPanel(new BorderLayout(16, 12));
        header.setOpaque(false);

        JPanel navRow = new JPanel(new BorderLayout());
        navRow.setOpaque(false);

        JPanel brandBox = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        brandBox.setOpaque(false);

        JLabel dot = new JLabel("●");
        dot.setForeground(accentGreen);
        dot.setFont(new Font("SansSerif", Font.BOLD, 18));

        lblBrandTitle = new JLabel("AERO·OS");
        lblBrandTitle.setFont(new Font("SansSerif", Font.BOLD, 23));
        lblBrandTitle.setForeground(accentYellow);

        lblBrandDivider = new JLabel("/");
        lblBrandDivider.setForeground(borderMain);
        lblBrandDivider.setFont(new Font("SansSerif", Font.PLAIN, 23));

        lblBrandSubtitle = new JLabel("Control de Misiones & Diagnóstico Autónomo");
        lblBrandSubtitle.setFont(new Font("SansSerif", Font.PLAIN, 18));
        lblBrandSubtitle.setForeground(textSecondary);

        brandBox.add(dot);
        brandBox.add(lblBrandTitle);
        brandBox.add(lblBrandDivider);
        brandBox.add(lblBrandSubtitle);

        JPanel topActions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        topActions.setOpaque(false);

        btnResetLayout = new ModernButton("↺ Ajustar Paneles", bgSubtle, textPrimary, borderMain);
        btnResetLayout.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                restablecerProporcionesSecciones();
            }
        });

        btnToggleTema = new ModernButton("☀ Modo Claro", bgSubtle, accentYellow, borderMain);
        btnToggleTema.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                alternarTema();
            }
        });

        btnCargarJson = new ModernButton("↻ Sincronizar JSON", bgSubtle, accentBlue, borderMain);
        btnGuardarJson = new ModernButton("↓ Exportar JSON", bgSubtle, accentGreen, borderMain);

        topActions.add(btnResetLayout);
        topActions.add(btnToggleTema);
        topActions.add(btnCargarJson);
        topActions.add(btnGuardarJson);

        navRow.add(brandBox, BorderLayout.WEST);
        navRow.add(topActions, BorderLayout.EAST);

        JPanel kpiGrid = new JPanel(new GridLayout(1, 3, 14, 0));
        kpiGrid.setOpaque(false);

        lblKpiTotal = new JLabel("0");
        lblKpiCriticos = new JLabel("0");
        lblKpiBateriaMedia = new JLabel("0%");

        cardKpiTotal = crearTarjetaKpi("MISIONES REGISTRADAS", lblKpiTotal, "Historial activo en entregas_drones.json", accentBlue);
        cardKpiCriticos = crearTarjetaKpi("ALERTAS CRÍTICAS", lblKpiCriticos, "Unidades que requieren revisión", accentYellow);
        cardKpiBateria = crearTarjetaKpi("BATERÍA MEDIA DE FLOTA", lblKpiBateriaMedia, "Promedio energético operativo", accentGreen);

        kpiGrid.add(cardKpiTotal);
        kpiGrid.add(cardKpiCriticos);
        kpiGrid.add(cardKpiBateria);

        header.add(navRow, BorderLayout.NORTH);
        header.add(kpiGrid, BorderLayout.CENTER);
        return header;
    }

    private RoundedCard crearTarjetaKpi(String etiqueta, JLabel valorLabel, String subtexto, Color colorValor) {
        RoundedCard card = new RoundedCard(14, bgSurface, borderMain);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(new EmptyBorder(12, 18, 12, 18));

        JLabel lblTop = new JLabel(etiqueta);
        lblTop.setFont(new Font("SansSerif", Font.BOLD, 13));
        lblTop.setForeground(textSecondary);
        etiquetasFormulario.add(lblTop);

        valorLabel.setFont(new Font("SansSerif", Font.BOLD, 28));
        valorLabel.setForeground(colorValor);
        valorLabel.setBorder(new EmptyBorder(4, 0, 3, 0));

        JLabel lblSub = new JLabel(subtexto);
        lblSub.setFont(new Font("SansSerif", Font.PLAIN, 14));
        lblSub.setForeground(textSecondary);
        etiquetasFormulario.add(lblSub);

        card.add(lblTop);
        card.add(valorLabel);
        card.add(lblSub);
        return card;
    }

    private JPanel construirPanelIzquierdo() {
        cardFormulario = new RoundedCard(16, bgSurface, borderMain);
        cardFormulario.setMinimumSize(new Dimension(340, 420));
        cardFormulario.setLayout(new BorderLayout(0, 10));
        cardFormulario.setBorder(new EmptyBorder(16, 18, 16, 18));

        JPanel formHeader = new JPanel();
        formHeader.setOpaque(false);
        formHeader.setLayout(new BoxLayout(formHeader, BoxLayout.Y_AXIS));

        lblFormTitle = new JLabel("Nueva Telemetría de Vuelo");
        lblFormTitle.setFont(new Font("SansSerif", Font.BOLD, 19));
        lblFormTitle.setForeground(accentYellow);

        lblFormDesc = new JLabel("Arrastre el borde derecho para redimensionar · [Enter] registra");
        lblFormDesc.setFont(new Font("SansSerif", Font.PLAIN, 14));
        lblFormDesc.setForeground(textSecondary);

        formHeader.add(lblFormTitle);
        formHeader.add(Box.createVerticalStrut(3));
        formHeader.add(lblFormDesc);

        JPanel fieldsPanel = new JPanel(new GridBagLayout());
        fieldsPanel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        gbc.insets = new Insets(3, 0, 3, 0);

        // Fila 0: Tracking y Modelo
        JPanel rowIdentidad = new JPanel(new GridLayout(1, 2, 10, 0));
        rowIdentidad.setOpaque(false);
        txtTracking = crearCampoRegistrado(Campo.TRACKING, "TRK-DRN-1001", "Formato: TRK-AAA-0000");
        txtModelo = crearCampoRegistrado(Campo.MODELO, "DJI FlyCart 30", "Nombre o modelo del dron");
        rowIdentidad.add(envolverCampoValidable("CÓDIGO TRACKING", txtTracking, Campo.TRACKING));
        rowIdentidad.add(envolverCampoValidable("MODELO UNIDAD", txtModelo, Campo.MODELO));
        gbc.gridx = 0; gbc.gridy = 0;
        fieldsPanel.add(rowIdentidad, gbc);

        // Fila 1: Algoritmo de Navegación (Extensible: selección, edición directa o botón '+ Nuevo')
        modeloAlgoritmos = new DefaultComboBoxModel<>(new String[]{
            "PathFinder-AI", "A-Star-3D", "SLAM-Visual", "LIDAR-Avoidance"
        });
        cmbAlgoritmo = new JComboBox<>(modeloAlgoritmos);
        cmbAlgoritmo.setEditable(true);
        estilizarCombo(cmbAlgoritmo);

        btnAgregarAlgoritmo = new ModernButton("+ Nuevo", bgSubtle, accentGreen, borderMain);
        btnAgregarAlgoritmo.setToolTipText("Agregar un nuevo algoritmo de navegación validado");

        JPanel rowAlgoritmo = new JPanel(new BorderLayout(8, 0));
        rowAlgoritmo.setOpaque(false);
        rowAlgoritmo.add(cmbAlgoritmo, BorderLayout.CENTER);
        rowAlgoritmo.add(btnAgregarAlgoritmo, BorderLayout.EAST);

        gbc.gridy = 1;
        fieldsPanel.add(envolverCampoValidable("ALGORITMO DE NAVEGACIÓN", rowAlgoritmo, Campo.ALGORITMO), gbc);

        // Fila 2: Batería (%) y Kilómetros (0.1 - 25.0)
        JPanel rowBateriaKm = new JPanel(new GridLayout(1, 2, 10, 0));
        rowBateriaKm.setOpaque(false);
        txtBateria = crearCampoRegistrado(Campo.BATERIA, "85.0", "0.0 a 100.0 %");
        txtBateria.getDocument().addDocumentListener(new DocumentListener() {
            private void syncGauge() {
                try {
                    double val = Double.parseDouble(txtBateria.getText().trim().replace(",", "."));
                    gaugeBateria.setNivel((int) Math.round(val));
                } catch (NumberFormatException ignored) {
                }
            }
            @Override public void insertUpdate(DocumentEvent e) { syncGauge(); }
            @Override public void removeUpdate(DocumentEvent e) { syncGauge(); }
            @Override public void changedUpdate(DocumentEvent e) { syncGauge(); }
        });

        txtKilometros = crearCampoRegistrado(Campo.KILOMETROS, "12.5", "0.1 a 25.0 km");
        rowBateriaKm.add(envolverCampoValidable("BATERÍA (0-100%)", txtBateria, Campo.BATERIA));
        rowBateriaKm.add(envolverCampoValidable("DISTANCIA (0.1-25 KM)", txtKilometros, Campo.KILOMETROS));
        gbc.gridy = 2;
        fieldsPanel.add(rowBateriaKm, gbc);

        // Fila 3: Paquetes (1-10) y Efectividad (0-100%)
        JPanel rowPaqEfec = new JPanel(new GridLayout(1, 2, 10, 0));
        rowPaqEfec.setOpaque(false);
        txtPaquetes = crearCampoRegistrado(Campo.PAQUETES, "4", "1 a 10 paquetes");
        txtEfectividad = crearCampoRegistrado(Campo.EFECTIVIDAD, "95.0", "0.0 a 100.0 %");
        rowPaqEfec.add(envolverCampoValidable("PAQUETES (1-10)", txtPaquetes, Campo.PAQUETES));
        rowPaqEfec.add(envolverCampoValidable("EFECTIVIDAD (%)", txtEfectividad, Campo.EFECTIVIDAD));
        gbc.gridy = 3;
        fieldsPanel.add(rowPaqEfec, gbc);

        // Fila 4: Altitud (10-400m) y Consumo (0.02-2.0 kWh/km)
        JPanel rowAltCons = new JPanel(new GridLayout(1, 2, 10, 0));
        rowAltCons.setOpaque(false);
        txtAltitud = crearCampoRegistrado(Campo.ALTITUD, "110.0", "10 a 400 m");
        txtConsumo = crearCampoRegistrado(Campo.CONSUMO, "0.22", "0.02 a 2.0 kWh/km");
        rowAltCons.add(envolverCampoValidable("ALTITUD MÁX. (M)", txtAltitud, Campo.ALTITUD));
        rowAltCons.add(envolverCampoValidable("CONSUMO (KWH/KM)", txtConsumo, Campo.CONSUMO));
        gbc.gridy = 4;
        fieldsPanel.add(rowAltCons, gbc);

        scrollFormulario = new JScrollPane(fieldsPanel);
        scrollFormulario.setBorder(null);
        scrollFormulario.setOpaque(false);
        scrollFormulario.getViewport().setBackground(bgSurface);
        scrollFormulario.getVerticalScrollBar().setUnitIncrement(14);

        JPanel actionsPanel = new JPanel(new BorderLayout(10, 0));
        actionsPanel.setOpaque(false);
        actionsPanel.setBorder(new EmptyBorder(6, 0, 0, 0));

        btnLimpiar = new ModernButton("Limpiar", bgSubtle, textPrimary, borderMain);
        btnEvaluarGuardar = new ModernButton("Evaluar y Registrar →", accentYellow, new Color(9, 15, 29), accentYellow);

        actionsPanel.add(btnLimpiar, BorderLayout.WEST);
        actionsPanel.add(btnEvaluarGuardar, BorderLayout.CENTER);

        cardFormulario.add(formHeader, BorderLayout.NORTH);
        cardFormulario.add(scrollFormulario, BorderLayout.CENTER);
        cardFormulario.add(actionsPanel, BorderLayout.SOUTH);
        return cardFormulario;
    }

    private JPanel construirPanelDerecho() {
        cardDiagnostico = new RoundedCard(16, bgSurface, borderMain);
        cardDiagnostico.setMinimumSize(new Dimension(380, 165));
        cardDiagnostico.setLayout(new BorderLayout(16, 10));
        cardDiagnostico.setBorder(new EmptyBorder(14, 18, 14, 18));

        JPanel diagTop = new JPanel(new BorderLayout());
        diagTop.setOpaque(false);

        lblDiagTitle = new JLabel("Diagnóstico Inteligente & Recomendación");
        lblDiagTitle.setFont(new Font("SansSerif", Font.BOLD, 19));
        lblDiagTitle.setForeground(accentBlue);

        lblBadgeEstado = new PillBadge("EN ESPERA", bgSubtle, textSecondary);

        diagTop.add(lblDiagTitle, BorderLayout.WEST);
        diagTop.add(lblBadgeEstado, BorderLayout.EAST);

        JPanel diagBody = new JPanel(new BorderLayout(16, 0));
        diagBody.setOpaque(false);

        txtAreaDiagnostico = new JTextArea(4, 38);
        txtAreaDiagnostico.setEditable(false);
        txtAreaDiagnostico.setLineWrap(true);
        txtAreaDiagnostico.setWrapStyleWord(true);
        txtAreaDiagnostico.setFont(new Font("SansSerif", Font.PLAIN, 16));
        txtAreaDiagnostico.setForeground(textPrimary);
        txtAreaDiagnostico.setBackground(bgSubtle);
        txtAreaDiagnostico.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(borderMain, 1),
            new EmptyBorder(12, 16, 12, 16)
        ));
        txtAreaDiagnostico.setText("Seleccione un registro de la bitácora inferior o evalúe una nueva misión para visualizar el análisis energético.");

        JScrollPane scrollDiag = new JScrollPane(txtAreaDiagnostico);
        scrollDiag.setBorder(null);
        scrollDiag.setOpaque(false);

        JPanel gaugeBox = new JPanel();
        gaugeBox.setOpaque(false);
        gaugeBox.setPreferredSize(new Dimension(165, 125));
        gaugeBox.setLayout(new BoxLayout(gaugeBox, BoxLayout.Y_AXIS));

        gaugeBateria = new BatteryGaugePanel(85);
        gaugeBateria.setAlignmentX(Component.CENTER_ALIGNMENT);

        lblTelemetriaConsumo = new JLabel("Consumo: -- kWh");
        lblTelemetriaConsumo.setFont(new Font("SansSerif", Font.BOLD, 14));
        lblTelemetriaConsumo.setForeground(accentYellow);
        lblTelemetriaConsumo.setAlignmentX(Component.CENTER_ALIGNMENT);

        gaugeBox.add(gaugeBateria);
        gaugeBox.add(Box.createVerticalStrut(4));
        gaugeBox.add(lblTelemetriaConsumo);

        diagBody.add(scrollDiag, BorderLayout.CENTER);
        diagBody.add(gaugeBox, BorderLayout.EAST);

        cardDiagnostico.add(diagTop, BorderLayout.NORTH);
        cardDiagnostico.add(diagBody, BorderLayout.CENTER);

        cardTabla = new RoundedCard(16, bgSurface, borderMain);
        cardTabla.setMinimumSize(new Dimension(380, 180));
        cardTabla.setLayout(new BorderLayout(0, 10));
        cardTabla.setBorder(new EmptyBorder(14, 18, 14, 18));

        JPanel tableHeader = new JPanel(new BorderLayout());
        tableHeader.setOpaque(false);

        lblTableTitle = new JLabel("Bitácora de Misiones (entregas_drones.json)");
        lblTableTitle.setFont(new Font("SansSerif", Font.BOLD, 19));
        lblTableTitle.setForeground(accentGreen);

        JPanel tableActions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        tableActions.setOpaque(false);

        lblHint = new JLabel("Arrastre el borde superior para redimensionar");
        lblHint.setFont(new Font("SansSerif", Font.PLAIN, 14));
        lblHint.setForeground(textSecondary);

        btnEliminarFila = new ModernButton("✕ Eliminar fila", bgSubtle, errorCoral, borderMain);

        tableActions.add(lblHint);
        tableActions.add(btnEliminarFila);

        tableHeader.add(lblTableTitle, BorderLayout.WEST);
        tableHeader.add(tableActions, BorderLayout.EAST);

        String[] columnas = {"Tracking", "Unidad", "Navegación", "Batería", "Distancia", "Carga", "Estado", "Recomendación"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaHistorial = new JTable(modeloTabla);
        estilizarTablaMinimalista(tablaHistorial);

        scrollTabla = new JScrollPane(tablaHistorial);
        scrollTabla.setBorder(BorderFactory.createLineBorder(borderMain));
        scrollTabla.getViewport().setBackground(bgSurface);

        cardTabla.add(tableHeader, BorderLayout.NORTH);
        cardTabla.add(scrollTabla, BorderLayout.CENTER);

        splitDerecho = new JSplitPane(JSplitPane.VERTICAL_SPLIT, cardDiagnostico, cardTabla);
        splitDerecho.setResizeWeight(0.36);
        splitDerecho.setDividerLocation(240);
        splitDerecho.setContinuousLayout(true);
        splitDerecho.setOneTouchExpandable(true);
        estilizarSplitPane(splitDerecho);

        JPanel wrapperDerecho = new JPanel(new BorderLayout());
        wrapperDerecho.setOpaque(false);
        wrapperDerecho.add(splitDerecho, BorderLayout.CENTER);
        return wrapperDerecho;
    }

    private JPanel construirBarraEstado() {
        statusBanner = new RoundedCard(10, bgSurface, borderMain);
        statusBanner.setLayout(new BorderLayout());
        statusBanner.setBorder(new EmptyBorder(9, 16, 9, 16));

        lblStatusBar = new JLabel("● Sistema AERO·OS listo para telemetría.");
        lblStatusBar.setFont(new Font("SansSerif", Font.BOLD, 15));
        lblStatusBar.setForeground(accentBlue);

        statusBanner.add(lblStatusBar, BorderLayout.WEST);
        return statusBanner;
    }

    private ModernTextField crearCampoRegistrado(Campo campo, String valorInicial, String tooltip) {
        ModernTextField tf = new ModernTextField(valorInicial, tooltip);
        mapaCampos.put(campo, tf);
        return tf;
    }

    private JPanel envolverCampoValidable(String titulo, JComponent campo, Campo tipoCampo) {
        JPanel p = new JPanel(new BorderLayout(0, 3));
        p.setOpaque(false);

        JLabel lbl = new JLabel(titulo);
        lbl.setFont(new Font("SansSerif", Font.BOLD, 13));
        lbl.setForeground(textSecondary);
        etiquetasFormulario.add(lbl);

        JLabel lblErr = new JLabel(" ");
        lblErr.setFont(new Font("SansSerif", Font.PLAIN, 13));
        lblErr.setForeground(errorCoral);
        mapaErrores.put(tipoCampo, lblErr);

        p.add(lbl, BorderLayout.NORTH);
        p.add(campo, BorderLayout.CENTER);
        p.add(lblErr, BorderLayout.SOUTH);
        return p;
    }

    private void estilizarCombo(JComboBox<String> combo) {
        combo.setFont(new Font("SansSerif", Font.PLAIN, 16));
        combo.setBackground(bgSubtle);
        combo.setForeground(textPrimary);
        combo.setFocusable(true);
        combo.setPreferredSize(new Dimension(100, 38));
        combo.setBorder(BorderFactory.createLineBorder(borderMain, 1));

        Component editorComp = combo.getEditor().getEditorComponent();
        if (editorComp instanceof JTextField) {
            JTextField editorTf = (JTextField) editorComp;
            editorTf.setFont(new Font("SansSerif", Font.PLAIN, 16));
            editorTf.setBackground(bgSubtle);
            editorTf.setForeground(textPrimary);
            editorTf.setCaretColor(modoOscuro ? accentYellow : accentBlue);
            editorTf.setBorder(new EmptyBorder(4, 10, 4, 10));
        }

        combo.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                JLabel lbl = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                lbl.setFont(new Font("SansSerif", Font.PLAIN, 16));
                lbl.setBackground(isSelected ? accentBlue : bgSubtle);
                lbl.setForeground(isSelected ? Color.WHITE : textPrimary);
                lbl.setBorder(new EmptyBorder(6, 10, 6, 10));
                return lbl;
            }
        });
    }

    private void estilizarTablaMinimalista(JTable tabla) {
        tabla.setRowHeight(42);
        tabla.setFont(new Font("SansSerif", Font.PLAIN, 15));
        tabla.setForeground(textPrimary);
        tabla.setBackground(bgSurface);
        tabla.setGridColor(bgSubtle);
        tabla.setShowVerticalLines(false);
        tabla.setIntercellSpacing(new Dimension(0, 1));
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.setSelectionBackground(bgSubtle);
        tabla.setSelectionForeground(accentYellow);

        JTableHeader header = tabla.getTableHeader();
        header.setFont(new Font("SansSerif", Font.BOLD, 14));
        header.setForeground(accentBlue);
        header.setBackground(bgSubtle);
        header.setPreferredSize(new Dimension(0, 38));
        header.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, borderMain));

        // Colores intactos para estado de drones
        tabla.getColumnModel().getColumn(6).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel cell = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                String estado = value != null ? value.toString() : "";
                cell.setFont(new Font("SansSerif", Font.BOLD, 14));
                cell.setHorizontalAlignment(SwingConstants.CENTER);
                cell.setBackground(isSelected ? bgSubtle : bgSurface);
                if (estado.contains("CRÍTICO")) {
                    cell.setForeground(modoOscuro ? new Color(251, 113, 133) : new Color(190, 18, 60));
                } else if (estado.contains("PRECAUCIÓN") || estado.contains("ACEPTABLE")) {
                    cell.setForeground(modoOscuro ? new Color(251, 191, 36) : new Color(180, 83, 9));
                } else {
                    cell.setForeground(modoOscuro ? new Color(52, 211, 153) : new Color(4, 120, 87));
                }
                return cell;
            }
        });

        tabla.getColumnModel().getColumn(0).setPreferredWidth(120);
        tabla.getColumnModel().getColumn(1).setPreferredWidth(125);
        tabla.getColumnModel().getColumn(2).setPreferredWidth(120);
        tabla.getColumnModel().getColumn(3).setPreferredWidth(75);
        tabla.getColumnModel().getColumn(4).setPreferredWidth(85);
        tabla.getColumnModel().getColumn(5).setPreferredWidth(75);
        tabla.getColumnModel().getColumn(6).setPreferredWidth(130);
        tabla.getColumnModel().getColumn(7).setPreferredWidth(250);
    }

    // =========================================================================
    // GESTIÓN DE ALGORITMOS DE NAVEGACIÓN (EXTENSIBLE - OCP)
    // =========================================================================

    public String solicitarNuevoAlgoritmo() {
        return JOptionPane.showInputDialog(
            this,
            "Nombre del nuevo algoritmo de navegación (3 a 30 caracteres):",
            "Registrar Algoritmo Autónomo",
            JOptionPane.PLAIN_MESSAGE
        );
    }

    public boolean existeAlgoritmo(String nombre) {
        if (nombre == null) {
            return false;
        }
        String buscado = nombre.trim();
        for (int i = 0; i < modeloAlgoritmos.getSize(); i++) {
            if (modeloAlgoritmos.getElementAt(i).equalsIgnoreCase(buscado)) {
                return true;
            }
        }
        return false;
    }

    public void registrarAlgoritmoEnLista(String nombre) {
        String limpio = nombre.trim();
        if (!existeAlgoritmo(limpio)) {
            modeloAlgoritmos.addElement(limpio);
        }
        cmbAlgoritmo.setSelectedItem(limpio);
    }

    public void seleccionarAlgoritmo(String nombre) {
        String buscado = nombre.trim();
        for (int i = 0; i < modeloAlgoritmos.getSize(); i++) {
            String item = modeloAlgoritmos.getElementAt(i);
            if (item.equalsIgnoreCase(buscado)) {
                cmbAlgoritmo.setSelectedItem(item);
                return;
            }
        }
    }

    // =========================================================================
    // MÉTODOS PÚBLICOS EXIGIDOS POR ControladorDrones
    // =========================================================================

    public void limpiarErrores() {
        for (Map.Entry<Campo, ModernTextField> entry : mapaCampos.entrySet()) {
            entry.getValue().setError(false);
        }
        cmbAlgoritmo.setBorder(BorderFactory.createLineBorder(borderMain, 1));
        for (JLabel lbl : mapaErrores.values()) {
            lbl.setText(" ");
        }
    }

    public void marcarError(Campo campo, String mensaje) {
        if (campo == Campo.ALGORITMO) {
            cmbAlgoritmo.setBorder(BorderFactory.createLineBorder(errorCoral, 1));
        } else {
            ModernTextField tf = mapaCampos.get(campo);
            if (tf != null) {
                tf.setError(true);
            }
        }
        JLabel lbl = mapaErrores.get(campo);
        if (lbl != null) {
            lbl.setText("⚠ " + mensaje);
        }
    }

    public void enfocar(Campo campo) {
        if (campo == Campo.ALGORITMO) {
            cmbAlgoritmo.requestFocusInWindow();
            return;
        }
        ModernTextField tf = mapaCampos.get(campo);
        if (tf != null) {
            tf.requestFocusInWindow();
        }
    }

    public void mostrarEstado(String mensaje, TipoMensaje tipo) {
        if (tipo == TipoMensaje.ERROR) {
            lblStatusBar.setForeground(errorCoral);
            lblStatusBar.setText("⚠ " + mensaje);
        } else if (tipo == TipoMensaje.EXITO) {
            lblStatusBar.setForeground(accentGreen);
            lblStatusBar.setText("✓ " + mensaje);
        } else {
            lblStatusBar.setForeground(accentBlue);
            lblStatusBar.setText("● " + mensaje);
        }
    }

    public void seleccionarRegistro(int filaModelo) {
        if (filaModelo >= 0 && filaModelo < tablaHistorial.getRowCount()) {
            int filaVista = tablaHistorial.convertRowIndexToView(filaModelo);
            tablaHistorial.setRowSelectionInterval(filaVista, filaVista);
            tablaHistorial.scrollRectToVisible(tablaHistorial.getCellRect(filaVista, 0, true));
        }
    }

    public int getFilaSeleccionadaEnModelo() {
        int filaVista = tablaHistorial.getSelectedRow();
        if (filaVista < 0) {
            return -1;
        }
        return tablaHistorial.convertRowIndexToModel(filaVista);
    }

    public void actualizarResumen(int total, int criticos, int bateriaMedia) {
        lblKpiTotal.setText(String.valueOf(total));
        lblKpiCriticos.setText(String.valueOf(criticos));
        lblKpiBateriaMedia.setText(bateriaMedia + "%");
    }

    public void actualizarPanelDiagnostico(DronEntregaAutonoma dron) {
        this.dronActualMostrado = dron;
        if (dron == null || dron.getUltimoReporte() == null) {
            mostrarDiagnosticoVacio();
            return;
        }
        ReporteDiagnostico rep = dron.getUltimoReporte();
        String estado = rep.getNivelEstado();

        // Colores de estado intactos (esmeralda, ámbar, rojo)
        if (estado.contains("CRÍTICO")) {
            lblBadgeEstado.actualizar(
                "● " + estado,
                modoOscuro ? new Color(76, 5, 25) : new Color(255, 228, 230),
                modoOscuro ? new Color(251, 113, 133) : new Color(190, 18, 60)
            );
        } else if (estado.contains("PRECAUCIÓN") || estado.contains("ACEPTABLE")) {
            lblBadgeEstado.actualizar(
                "● " + estado,
                modoOscuro ? new Color(69, 26, 3) : new Color(254, 243, 199),
                modoOscuro ? new Color(251, 191, 36) : new Color(180, 83, 9)
            );
        } else {
            lblBadgeEstado.actualizar(
                "● " + estado,
                modoOscuro ? new Color(6, 78, 59) : new Color(209, 250, 229),
                modoOscuro ? new Color(52, 211, 153) : new Color(4, 120, 87)
            );
        }

        txtAreaDiagnostico.setText(rep.formatearResumen());
        txtAreaDiagnostico.setCaretPosition(0);
        gaugeBateria.setNivel((int) Math.round(dron.getNivelBateria()));
        lblTelemetriaConsumo.setText(String.format("Consumo: %.2f kWh", dron.calcularEnergiaConsumida()));
    }

    public void mostrarDiagnosticoVacio() {
        this.dronActualMostrado = null;
        lblBadgeEstado.actualizar("EN ESPERA", bgSubtle, textSecondary);
        txtAreaDiagnostico.setText("No hay registros seleccionados. Completa el formulario de la izquierda para evaluar una misión.");
        gaugeBateria.setNivel(0);
        lblTelemetriaConsumo.setText("Consumo: -- kWh");
    }

    public void mostrarMensajeError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error del Sistema", JOptionPane.ERROR_MESSAGE);
    }

    public void limpiarFormulario() {
        limpiarErrores();
        txtTracking.setText("TRK-");
        txtModelo.setText("");
        txtBateria.setText("");
        txtKilometros.setText("");
        txtPaquetes.setText("");
        txtEfectividad.setText("");
        txtAltitud.setText("");
        txtConsumo.setText("");
        txtTracking.requestFocusInWindow();
        mostrarEstado("Formulario reiniciado.", TipoMensaje.INFO);
    }

    // Getters de datos
    public String getTracking() { return txtTracking.getText(); }
    public String getModelo() { return txtModelo.getText(); }
    public String getAlgoritmo() {
        Object val = cmbAlgoritmo.getEditor().getItem();
        return val != null ? val.toString() : "";
    }
    public String getBateria() { return txtBateria.getText(); }
    public String getKilometros() { return txtKilometros.getText(); }
    public String getPaquetes() { return txtPaquetes.getText(); }
    public String getEfectividad() { return txtEfectividad.getText(); }
    public String getAltitud() { return txtAltitud.getText(); }
    public String getConsumo() { return txtConsumo.getText(); }

    public JButton getBtnEvaluarGuardar() { return btnEvaluarGuardar; }
    public JButton getBtnLimpiar() { return btnLimpiar; }
    public JButton getBtnCargarJson() { return btnCargarJson; }
    public JButton getBtnGuardarJson() { return btnGuardarJson; }
    public JButton getBtnEliminarFila() { return btnEliminarFila; }
    public JButton getBtnAgregarAlgoritmo() { return btnAgregarAlgoritmo; }
    public JTable getTablaHistorial() { return tablaHistorial; }
    public DefaultTableModel getModeloTabla() { return modeloTabla; }

    // =========================================================================
    // COMPONENTES GRÁFICOS PERSONALIZADOS (JAVA 2D TEMA DUAL - CERO STATIC)
    // =========================================================================

    private class RoundedCard extends JPanel {
        private final int radius;
        private Color bgColor;
        private Color borderColor;

        public RoundedCard(int radius, Color bgColor, Color borderColor) {
            this.radius = radius;
            this.bgColor = bgColor;
            this.borderColor = borderColor;
            setOpaque(false);
        }

        public void actualizarColores(Color bgColor, Color borderColor) {
            this.bgColor = bgColor;
            this.borderColor = borderColor;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(bgColor);
            g2.fill(new RoundRectangle2D.Double(0, 0, getWidth() - 1, getHeight() - 1, radius, radius));
            g2.setColor(borderColor);
            g2.draw(new RoundRectangle2D.Double(0, 0, getWidth() - 1, getHeight() - 1, radius, radius));
            g2.dispose();
            super.paintComponent(g);
        }
    }

    private class ModernTextField extends JTextField {
        private Color currentBorder = borderMain;
        private boolean hasError = false;

        public ModernTextField(String text, String tooltip) {
            super(text);
            setToolTipText(tooltip);
            setFont(new Font("SansSerif", Font.PLAIN, 16));
            setForeground(textPrimary);
            setCaretColor(accentYellow);
            setBackground(bgSubtle);
            setPreferredSize(new Dimension(100, 38));
            setBorder(BorderFactory.createCompoundBorder(
                new AbstractBorder() {
                    @Override
                    public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
                        Graphics2D g2 = (Graphics2D) g.create();
                        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                        g2.setColor(currentBorder);
                        g2.draw(new RoundRectangle2D.Double(x, y, width - 1, height - 1, 8, 8));
                        g2.dispose();
                    }
                },
                new EmptyBorder(5, 11, 5, 11)
            ));

            addFocusListener(new FocusAdapter() {
                @Override
                public void focusGained(FocusEvent e) {
                    currentBorder = hasError ? errorCoral : (modoOscuro ? accentYellow : accentBlue);
                    repaint();
                }

                @Override
                public void focusLost(FocusEvent e) {
                    currentBorder = hasError ? errorCoral : borderMain;
                    repaint();
                }
            });
        }

        public void actualizarTema() {
            setForeground(textPrimary);
            setCaretColor(modoOscuro ? accentYellow : accentBlue);
            setBackground(bgSubtle);
            this.currentBorder = hasError ? errorCoral : (isFocusOwner() ? (modoOscuro ? accentYellow : accentBlue) : borderMain);
            repaint();
        }

        public void setError(boolean error) {
            this.hasError = error;
            this.currentBorder = error ? errorCoral : (isFocusOwner() ? (modoOscuro ? accentYellow : accentBlue) : borderMain);
            repaint();
        }
    }

    private class ModernButton extends JButton {
        private Color baseBg;
        private Color borderColor;
        private Color hoverBg;
        private boolean hovered = false;

        public ModernButton(String text, Color bg, Color fg, Color borderColor) {
            super(text);
            this.baseBg = bg;
            this.borderColor = borderColor;
            this.hoverBg = bg.equals(accentYellow) ? accentYellowHover : new Color(30, 50, 90);
            setForeground(fg);
            setFont(new Font("SansSerif", Font.BOLD, 15));
            setContentAreaFilled(false);
            setFocusPainted(true);
            setBorderPainted(false);
            setCursor(new Cursor(Cursor.HAND_CURSOR));
            setBorder(new EmptyBorder(9, 16, 9, 16));

            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    hovered = true;
                    repaint();
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    hovered = false;
                    repaint();
                }
            });
        }

        public void actualizarColores(Color bg, Color fg, Color borderColor) {
            this.baseBg = bg;
            this.borderColor = borderColor;
            this.hoverBg = bg.equals(accentYellow) ? accentYellowHover : (modoOscuro ? new Color(30, 50, 90) : new Color(191, 219, 254));
            setForeground(fg);
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            Color fill = hovered ? hoverBg : baseBg;
            g2.setColor(fill);
            g2.fill(new RoundRectangle2D.Double(0, 0, getWidth() - 1, getHeight() - 1, 10, 10));
            g2.setColor(isFocusOwner() ? (modoOscuro ? accentYellow : accentBlue) : borderColor);
            g2.draw(new RoundRectangle2D.Double(0, 0, getWidth() - 1, getHeight() - 1, 10, 10));
            g2.dispose();
            super.paintComponent(g);
        }
    }

    private class PillBadge extends JLabel {
        private Color pillBg;

        public PillBadge(String text, Color bg, Color fg) {
            super(text);
            this.pillBg = bg;
            setForeground(fg);
            setFont(new Font("SansSerif", Font.BOLD, 14));
            setBorder(new EmptyBorder(5, 14, 5, 14));
            setOpaque(false);
        }

        public void actualizar(String text, Color bg, Color fg) {
            setText(text);
            this.pillBg = bg;
            setForeground(fg);
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(pillBg);
            g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 16, 16));
            g2.dispose();
            super.paintComponent(g);
        }
    }

    private class BatteryGaugePanel extends JPanel {
        private int nivel;

        public BatteryGaugePanel(int nivelInicial) {
            this.nivel = nivelInicial;
            setPreferredSize(new Dimension(92, 92));
            setMaximumSize(new Dimension(92, 92));
            setOpaque(false);
        }

        public void setNivel(int nivel) {
            this.nivel = Math.max(0, Math.min(100, nivel));
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int size = 74;
            int x = (getWidth() - size) / 2;
            int y = (getHeight() - size) / 2;

            g2.setStroke(new BasicStroke(7.0f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g2.setColor(bgSubtle);
            g2.drawOval(x, y, size, size);

            // Colores intactos para el porcentaje de los drones
            Color arcColor = nivel < 25 ? BATT_ROSE : (nivel < 50 ? BATT_AMBER : BATT_EMERALD);
            g2.setColor(arcColor);
            int angle = (int) Math.round((nivel / 100.0) * 360.0);
            g2.drawArc(x, y, size, size, 90, -angle);

            g2.setColor(textPrimary);
            g2.setFont(new Font("SansSerif", Font.BOLD, 18));
            String txt = nivel + "%";
            int textW = g2.getFontMetrics().stringWidth(txt);
            g2.drawString(txt, (getWidth() - textW) / 2, (getHeight() / 2) + 6);

            g2.dispose();
        }
    }
}