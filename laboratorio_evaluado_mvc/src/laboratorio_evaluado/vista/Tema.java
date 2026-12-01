package laboratorio_evaluado.vista;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics2D;
import java.awt.GraphicsEnvironment;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import javax.swing.BorderFactory;
import javax.swing.UIManager;

/**
 * Paleta, tipografías y configuración visual compartida de la aplicación.
 * Centralizar estos valores mantiene la interfaz coherente y facilita cambios.
 */
public final class Tema {

    private Tema() {
    }

    // Superficies
    public static final Color FONDO = new Color(7, 13, 24);
    public static final Color TARJETA = new Color(14, 24, 40);
    public static final Color TARJETA_ALT = new Color(19, 31, 50);
    public static final Color CAMPO = new Color(9, 18, 32);
    public static final Color CAMPO_HOVER = new Color(12, 24, 41);
    public static final Color BORDE = new Color(36, 52, 77);
    public static final Color BORDE_SUAVE = new Color(27, 41, 62);

    // Texto
    public static final Color TEXTO = new Color(233, 240, 250);
    public static final Color TEXTO_MUTED = new Color(158, 175, 198);
    public static final Color TEXTO_TENUE = new Color(126, 147, 174);

    // Acentos y estados
    public static final Color CIAN = new Color(56, 189, 248);
    public static final Color CIAN_CLARO = new Color(125, 211, 252);
    public static final Color TEAL = new Color(45, 212, 191);
    public static final Color EXITO = new Color(52, 211, 153);
    public static final Color ADVERTENCIA = new Color(251, 191, 36);
    public static final Color PELIGRO = new Color(251, 113, 133);

    // Tabla
    public static final Color SELECCION = new Color(13, 60, 86);
    public static final Color FILA_PAR = new Color(16, 28, 46);
    public static final Color FILA_IMPAR = new Color(13, 23, 39);

    // Botones
    public static final Color BOTON_PRIMARIO = new Color(34, 211, 238);
    public static final Color BOTON_PRIMARIO_HOVER = new Color(103, 232, 249);
    public static final Color BOTON_PRIMARIO_TEXTO = new Color(3, 20, 33);
    public static final Color BOTON_SECUNDARIO = new Color(22, 36, 58);
    public static final Color BOTON_SECUNDARIO_HOVER = new Color(31, 49, 76);

    private static final String FAMILIA_UI = elegirFamilia(
        "Fira Sans", "Inter", "Segoe UI", "Noto Sans", "Cantarell", "DejaVu Sans", "SansSerif"
    );

    private static final String FAMILIA_MONO = elegirFamilia(
        "Fira Code", "JetBrains Mono", "Cascadia Mono", "Hack", "Consolas", "DejaVu Sans Mono", "Monospaced"
    );

    public static Font fuente(int estilo, float tamano) {
        return new Font(FAMILIA_UI, estilo, 1).deriveFont(tamano);
    }

    public static Font mono(int estilo, float tamano) {
        return new Font(FAMILIA_MONO, estilo, 1).deriveFont(tamano);
    }

    public static Color conAlfa(Color color, int alfa) {
        return new Color(color.getRed(), color.getGreen(), color.getBlue(), Math.max(0, Math.min(255, alfa)));
    }

    public static String aHex(Color color) {
        return String.format("#%02X%02X%02X", color.getRed(), color.getGreen(), color.getBlue());
    }

    public static Color colorEstado(String estado) {
        String valor = estado == null ? "" : estado.toUpperCase(Locale.ROOT);
        if (valor.contains("CRÍTICO") || valor.contains("CRITICO")) {
            return PELIGRO;
        }
        if (valor.contains("PRECAUCIÓN") || valor.contains("PRECAUCION") || valor.contains("ACEPTABLE")) {
            return ADVERTENCIA;
        }
        if (valor.contains("ÓPTIMO") || valor.contains("OPTIMO")) {
            return EXITO;
        }
        return TEXTO_MUTED;
    }

    public static Color fondoEstado(String estado) {
        return conAlfa(colorEstado(estado), 34);
    }

    /**
     * Aplica Nimbus (incluido en la JDK) y redefine sus colores base para
     * obtener un tema oscuro consistente en cualquier sistema operativo.
     */
    public static void instalarTema() {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ignored) {
            // Si Nimbus no está disponible se conserva el Look & Feel del sistema.
        }

        Color nimbusBase = new Color(10, 20, 36);
        Color nimbusGrey = new Color(27, 41, 62);

        UIManager.put("nimbusBase", nimbusBase);
        UIManager.put("nimbusBlueGrey", nimbusGrey);
        UIManager.put("nimbusLightBackground", CAMPO);
        UIManager.put("nimbusSelectionBackground", new Color(14, 85, 120));
        UIManager.put("nimbusSelectedText", Color.WHITE);
        UIManager.put("nimbusFocus", CIAN);
        UIManager.put("nimbusBorder", BORDE);
        UIManager.put("nimbusDisabledText", TEXTO_TENUE);
        UIManager.put("control", TARJETA);
        UIManager.put("info", TARJETA_ALT);
        UIManager.put("text", TEXTO);

        UIManager.put("Panel.background", FONDO);
        UIManager.put("Viewport.background", TARJETA);
        UIManager.put("ScrollPane.background", TARJETA);
        UIManager.put("Label.foreground", TEXTO);
        UIManager.put("Label.font", fuente(Font.PLAIN, 13f));
        UIManager.put("Button.font", fuente(Font.BOLD, 12f));
        UIManager.put("ToggleButton.font", fuente(Font.PLAIN, 13f));
        UIManager.put("RadioButton.font", fuente(Font.PLAIN, 13f));
        UIManager.put("CheckBox.font", fuente(Font.PLAIN, 13f));
        UIManager.put("ComboBox.font", fuente(Font.PLAIN, 13f));
        UIManager.put("ComboBox.background", CAMPO);
        UIManager.put("ComboBox.foreground", TEXTO);
        UIManager.put("ComboBox.selectionBackground", SELECCION);
        UIManager.put("ComboBox.selectionForeground", TEXTO);
        UIManager.put("TextField.font", fuente(Font.PLAIN, 13f));
        UIManager.put("TextField.background", CAMPO);
        UIManager.put("TextField.foreground", TEXTO);
        UIManager.put("TextField.caretForeground", CIAN);
        UIManager.put("TextArea.font", fuente(Font.PLAIN, 13f));
        UIManager.put("TextArea.background", TARJETA);
        UIManager.put("TextArea.foreground", TEXTO);
        UIManager.put("List.font", fuente(Font.PLAIN, 13f));
        UIManager.put("List.background", TARJETA_ALT);
        UIManager.put("List.foreground", TEXTO);
        UIManager.put("List.selectionBackground", SELECCION);
        UIManager.put("List.selectionForeground", TEXTO);
        UIManager.put("PopupMenu.background", TARJETA_ALT);
        UIManager.put("PopupMenu.border", BorderFactory.createLineBorder(BORDE));

        UIManager.put("Table.font", fuente(Font.PLAIN, 12f));
        UIManager.put("Table.background", TARJETA);
        UIManager.put("Table.foreground", TEXTO);
        UIManager.put("Table.selectionBackground", SELECCION);
        UIManager.put("Table.selectionForeground", TEXTO);
        UIManager.put("Table.gridColor", BORDE_SUAVE);
        UIManager.put("TableHeader.font", fuente(Font.BOLD, 11f));
        UIManager.put("TableHeader.background", TARJETA_ALT);
        UIManager.put("TableHeader.foreground", TEXTO_MUTED);
        UIManager.put("TableHeader.cellBorder", BorderFactory.createEmptyBorder());
        UIManager.put("Table.cellNoFocusBorder", BorderFactory.createEmptyBorder());
        UIManager.put("Table.focusCellHighlightBorder", BorderFactory.createEmptyBorder());

        UIManager.put("ToolTip.background", new Color(24, 39, 60));
        UIManager.put("ToolTip.foreground", TEXTO);
        UIManager.put("ToolTip.font", fuente(Font.PLAIN, 11f));
        UIManager.put("ToolTip.border", BorderFactory.createLineBorder(BORDE));

        UIManager.put("OptionPane.background", TARJETA);
        UIManager.put("OptionPane.messageForeground", TEXTO);
        UIManager.put("OptionPane.messageFont", fuente(Font.PLAIN, 13f));
        UIManager.put("OptionPane.buttonFont", fuente(Font.BOLD, 12f));
    }

    /**
     * Icono de aplicación dibujado con Java2D: un cuadricóptero simplificado.
     */
    public static Image crearIconoAplicacion() {
        int lado = 64;
        BufferedImage imagen = new BufferedImage(lado, lado, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = imagen.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g.setPaint(new GradientPaint(0, 0, new Color(8, 47, 73), lado, lado, new Color(13, 148, 136)));
        g.fillRoundRect(0, 0, lado - 1, lado - 1, 18, 18);

        g.setColor(new Color(224, 250, 255));
        g.setStroke(new BasicStroke(3.2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.drawLine(20, 21, 44, 43);
        g.drawLine(44, 21, 20, 43);
        g.drawOval(12, 12, 12, 12);
        g.drawOval(40, 12, 12, 12);
        g.drawOval(12, 40, 12, 12);
        g.drawOval(40, 40, 12, 12);
        g.fillRoundRect(26, 26, 12, 12, 4, 4);
        g.dispose();
        return imagen;
    }

    private static String elegirFamilia(String... candidatas) {
        Set<String> disponibles = new HashSet<>();
        for (String familia : GraphicsEnvironment.getLocalGraphicsEnvironment().getAvailableFontFamilyNames()) {
            disponibles.add(familia.toLowerCase(Locale.ROOT));
        }
        for (String candidata : candidatas) {
            if (disponibles.contains(candidata.toLowerCase(Locale.ROOT))) {
                return candidata;
            }
        }
        return Font.SANS_SERIF;
    }
}
