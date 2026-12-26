package pkgfinal.project;

import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GraphicsEnvironment;
import java.awt.Insets;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import javax.swing.AbstractButton;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ButtonModel;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ScrollPaneConstants;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.border.AbstractBorder;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.plaf.basic.BasicComboBoxUI;
import javax.swing.plaf.basic.BasicScrollBarUI;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableCellRenderer;

/**
 * Tema visual aplikasi. Seluruh warna, font, tombol, input, tabel, dan kartu
 * diatur di satu tempat agar tampilan setiap form konsisten.
 */
public final class Ui {

    // ---- Palet warna ---------------------------------------------------
    public static final Color BG = new Color(0xF3F5F9);
    public static final Color SURFACE = Color.WHITE;
    public static final Color SURFACE_ALT = new Color(0xF8FAFC);
    public static final Color INK = new Color(0x111827);
    public static final Color INK_SOFT = new Color(0x374151);
    public static final Color MUTED = new Color(0x6B7280);
    public static final Color BORDER = new Color(0xE2E8F0);
    public static final Color BORDER_STRONG = new Color(0xCBD5E1);

    public static final Color ACCENT = new Color(0x2563EB);
    public static final Color ACCENT_HOVER = new Color(0x1D4ED8);
    public static final Color ACCENT_SOFT = new Color(0xEFF6FF);
    public static final Color ACCENT_INK = new Color(0x1E3A8A);

    public static final Color DANGER = new Color(0xDC2626);
    public static final Color DANGER_HOVER = new Color(0xB91C1C);
    public static final Color DANGER_SOFT = new Color(0xFEF2F2);
    public static final Color SUCCESS = new Color(0x047857);
    public static final Color WARNING = new Color(0xB45309);

    public static final Color SIDEBAR = new Color(0x0F172A);
    public static final Color SIDEBAR_HOVER = new Color(0x1E293B);
    public static final Color SIDEBAR_ACTIVE = new Color(0x1D4ED8);
    public static final Color SIDEBAR_TEXT = new Color(0xE2E8F0);
    public static final Color SIDEBAR_MUTED = new Color(0x94A3B8);
    public static final Color SIDEBAR_DISABLED = new Color(0x475569);

    public static final Color CHART_BLUE = new Color(0xDBEAFE);
    public static final Color CHART_TEAL = new Color(0xCCFBF1);
    public static final Color CHART_AMBER = new Color(0xFEF3C7);

    // ---- Font ----------------------------------------------------------
    private static final String FONT_FAMILY = pickFontFamily();
    public static final String FONT_FAMILY_NAME = FONT_FAMILY;
    public static final Font FONT_BASE = new Font(FONT_FAMILY, Font.PLAIN, 13);
    public static final Font FONT_SMALL = new Font(FONT_FAMILY, Font.PLAIN, 12);
    public static final Font FONT_LABEL = new Font(FONT_FAMILY, Font.BOLD, 12);
    public static final Font FONT_INPUT = new Font(FONT_FAMILY, Font.PLAIN, 13);
    public static final Font FONT_BUTTON = new Font(FONT_FAMILY, Font.BOLD, 13);
    public static final Font FONT_TITLE = new Font(FONT_FAMILY, Font.BOLD, 22);
    public static final Font FONT_SECTION = new Font(FONT_FAMILY, Font.BOLD, 14);
    public static final Font FONT_STAT = new Font(FONT_FAMILY, Font.BOLD, 14);

    private static final String STYLE_KEY = "pkgfinal.ui.buttonStyle";
    private static boolean installed;

    private Ui() {
    }

    private static String pickFontFamily() {
        Set<String> available = new HashSet<>(Arrays.asList(
                GraphicsEnvironment.getLocalGraphicsEnvironment().getAvailableFontFamilyNames()));
        for (String candidate : new String[]{"Inter", "Segoe UI", "Noto Sans", "Liberation Sans", "DejaVu Sans"}) {
            if (available.contains(candidate)) {
                return candidate;
            }
        }
        return Font.SANS_SERIF;
    }

    /**
     * Memasang default global (font dan warna dialog) satu kali. Aman dipanggil
     * berulang kali.
     */
    public static void install() {
        if (installed) {
            return;
        }
        installed = true;
        UIManager.put("OptionPane.background", SURFACE);
        UIManager.put("OptionPane.messageForeground", INK);
        UIManager.put("OptionPane.messageFont", FONT_BASE);
        UIManager.put("OptionPane.buttonFont", FONT_BUTTON);
        UIManager.put("Panel.background", SURFACE);
        UIManager.put("Label.foreground", INK);
        UIManager.put("TextField.foreground", INK);
        UIManager.put("TextField.background", SURFACE);
        UIManager.put("TextArea.foreground", INK);
        UIManager.put("TextArea.background", SURFACE);
        UIManager.put("ComboBox.background", SURFACE);
        UIManager.put("ComboBox.foreground", INK);
        UIManager.put("ComboBox.selectionBackground", ACCENT_SOFT);
        UIManager.put("ComboBox.selectionForeground", INK);
        UIManager.put("List.background", SURFACE);
        UIManager.put("List.foreground", INK);
        UIManager.put("List.selectionBackground", ACCENT_SOFT);
        UIManager.put("List.selectionForeground", INK);
        UIManager.put("Table.background", SURFACE);
        UIManager.put("Table.foreground", INK);
        UIManager.put("Table.gridColor", BORDER);
        UIManager.put("TableHeader.background", SURFACE_ALT);
        UIManager.put("TableHeader.foreground", MUTED);
        UIManager.put("TabbedPane.font", FONT_BASE);
        UIManager.put("TabbedPane.background", BG);
        UIManager.put("TabbedPane.foreground", INK);
        UIManager.put("TabbedPane.selected", SURFACE);
        UIManager.put("TabbedPane.contentAreaColor", SURFACE);
        UIManager.put("TabbedPane.light", SURFACE);
        UIManager.put("TabbedPane.highlight", SURFACE);
        UIManager.put("TabbedPane.focus", SURFACE);
        UIManager.put("TabbedPane.unselectedBackground", BG);

        // Terapkan font dasar ke seluruh key UI yang sudah terdaftar.
        for (Object key : UIManager.getLookAndFeelDefaults().keySet()) {
            if (key instanceof String name && name.endsWith(".font")) {
                UIManager.put(name, FONT_BASE);
            }
        }
    }

    // ---- Root & layout helpers ----------------------------------------
    public static JPanel root() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BG);
        panel.setBorder(new EmptyBorder(24, 24, 24, 24));
        return panel;
    }

    public static JPanel column(int gap) {
        JPanel panel = new JPanel();
        panel.setOpaque(false);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        if (gap > 0) {
            panel.add(Box.createVerticalStrut(gap));
        }
        return panel;
    }

    public static JPanel row(int gap) {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, gap, 0));
        panel.setOpaque(false);
        return panel;
    }

    public static JPanel rowRight(int gap) {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT, gap, 0));
        panel.setOpaque(false);
        return panel;
    }

    public static Component strut(int height) {
        return Box.createVerticalStrut(height);
    }

    public static Component hstrut(int width) {
        return Box.createHorizontalStrut(width);
    }

    public static Component glue() {
        return Box.createGlue();
    }

    // ---- Input groups & cards -----------------------------------------
    public static JPanel formField(JLabel label, JComponent input) {
        fieldLabel(label);
        JPanel panel = new JPanel();
        panel.setOpaque(false);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        input.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(label);
        panel.add(Box.createVerticalStrut(6));
        panel.add(input);
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, panel.getPreferredSize().height));
        return panel;
    }

    public static JPanel twoColumns(JComponent left, JComponent right, int gap) {
        JPanel panel = new JPanel(new java.awt.GridLayout(1, 2, gap, 0));
        panel.setOpaque(false);
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(left);
        panel.add(right);
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, panel.getPreferredSize().height));
        return panel;
    }

    public static void fillWidth(JComponent component) {
        component.setAlignmentX(Component.LEFT_ALIGNMENT);
        component.setMaximumSize(new Dimension(Integer.MAX_VALUE, component.getPreferredSize().height));
    }

    // ---- Typography ----------------------------------------------------
    public static JLabel pageTitle(JLabel label, String text) {
        label.setText(text);
        label.setFont(FONT_TITLE);
        label.setForeground(INK);
        return label;
    }

    public static JLabel subtitle(String text) {
        JLabel label = new JLabel(text);
        label.setFont(FONT_BASE);
        label.setForeground(MUTED);
        return label;
    }

    public static JLabel sectionTitle(String text) {
        JLabel label = new JLabel(text);
        label.setFont(FONT_SECTION);
        label.setForeground(INK);
        return label;
    }

    public static JLabel fieldLabel(JLabel label) {
        label.setFont(FONT_LABEL);
        label.setForeground(INK_SOFT);
        return label;
    }

    public static JLabel muted(String text) {
        JLabel label = new JLabel(text);
        label.setFont(FONT_SMALL);
        label.setForeground(MUTED);
        return label;
    }

    public static JLabel pill(String text, Color background, Color foreground) {
        JLabel label = new JLabel(text);
        label.setFont(FONT_LABEL);
        label.setForeground(foreground);
        label.setOpaque(true);
        label.setBackground(background);
        label.setBorder(new EmptyBorder(4, 10, 4, 10));
        return label;
    }

    /**
     * Header halaman: judul + subjudul.
     */
    public static JPanel header(JLabel title, String titleText, String subtitleText) {
        pageTitle(title, titleText);
        JPanel panel = new JPanel();
        panel.setOpaque(false);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(title);
        if (subtitleText != null && !subtitleText.isEmpty()) {
            panel.add(Box.createVerticalStrut(4));
            JLabel sub = subtitle(subtitleText);
            sub.setAlignmentX(Component.LEFT_ALIGNMENT);
            panel.add(sub);
        }
        panel.setBorder(new EmptyBorder(0, 2, 16, 2));
        return panel;
    }

    // ---- Cards ---------------------------------------------------------
    public static RoundedPanel card() {
        return card(new BorderLayout());
    }

    public static RoundedPanel card(java.awt.LayoutManager layout) {
        RoundedPanel panel = new RoundedPanel();
        panel.setLayout(layout);
        panel.setBackground(SURFACE);
        panel.setBorder(BorderFactory.createCompoundBorder(
                new RoundedBorder(BORDER, 12, new Insets(0, 0, 0, 0)),
                new EmptyBorder(18, 18, 18, 18)));
        return panel;
    }

    public static RoundedPanel softCard(Color background) {
        RoundedPanel panel = new RoundedPanel();
        panel.setLayout(new BorderLayout());
        panel.setBackground(background);
        panel.setBorder(new EmptyBorder(14, 16, 14, 16));
        return panel;
    }

    // ---- Inputs --------------------------------------------------------
    public static JTextField field(JTextField field) {
        styleInput(field, 8);
        return field;
    }

    public static JPasswordField passwordField(JPasswordField field) {
        styleInput(field, 8);
        return field;
    }

    public static void styleArea(JTextArea area, JScrollPane scroll) {
        area.setFont(FONT_INPUT);
        area.setForeground(INK);
        area.setBackground(SURFACE);
        area.setCaretColor(INK);
        area.setBorder(new EmptyBorder(8, 10, 8, 10));
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        scroll.getViewport().setBackground(SURFACE);
        styleScrollBar(scroll);
        scroll.setBorder(new RoundedBorder(BORDER_STRONG, 8, new Insets(1, 1, 1, 1)));
    }

    private static void styleInput(javax.swing.text.JTextComponent field, int radius) {
        field.setFont(FONT_INPUT);
        field.setForeground(INK);
        field.setBackground(SURFACE);
        field.setCaretColor(INK);
        field.setBorder(new RoundedBorder(BORDER_STRONG, radius, new Insets(8, 10, 8, 10)));
        field.setPreferredSize(new Dimension(180, 36));
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                field.setBorder(new RoundedBorder(ACCENT, radius, new Insets(8, 10, 8, 10)));
            }

            @Override
            public void focusLost(FocusEvent e) {
                field.setBorder(new RoundedBorder(BORDER_STRONG, radius, new Insets(8, 10, 8, 10)));
            }
        });
    }

    public static <T> JComboBox<T> combo(JComboBox<T> combo) {
        combo.setFont(FONT_INPUT);
        combo.setForeground(INK);
        combo.setBackground(SURFACE);
        combo.setFocusable(false);
        combo.setBorder(new RoundedBorder(BORDER_STRONG, 8, new Insets(4, 10, 4, 4)));
        combo.setUI(new BasicComboBoxUI() {
            @Override
            protected JButton createArrowButton() {
                JButton button = new JButton() {
                    @Override
                    protected void paintComponent(Graphics g) {
                        Graphics2D g2 = (Graphics2D) g.create();
                        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                        g2.setColor(MUTED);
                        g2.setStroke(new BasicStroke(1.6f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                        int cx = getWidth() / 2;
                        int cy = getHeight() / 2;
                        g2.drawLine(cx - 4, cy - 1, cx, cy + 3);
                        g2.drawLine(cx, cy + 3, cx + 4, cy - 1);
                        g2.dispose();
                    }
                };
                button.setBorder(BorderFactory.createEmptyBorder());
                button.setContentAreaFilled(false);
                button.setFocusable(false);
                button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                button.setPreferredSize(new Dimension(26, 28));
                return button;
            }

            @Override
            public void paintCurrentValueBackground(Graphics g, Rectangle bounds, boolean hasFocus) {
                // latar belakang diisi oleh komponen combo (putih polos)
            }
        });
        combo.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                    boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                setFont(FONT_INPUT);
                setBorder(new EmptyBorder(7, 8, 7, 8));
                if (isSelected) {
                    setBackground(ACCENT_SOFT);
                    setForeground(INK);
                } else {
                    setBackground(SURFACE);
                    setForeground(INK);
                }
                return this;
            }
        });
        combo.setPreferredSize(new Dimension(180, 36));
        combo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        return combo;
    }

    public static void styleScrollBar(JScrollPane scroll) {
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUI(new FlatScrollBarUI());
        scroll.getHorizontalScrollBar().setUI(new FlatScrollBarUI());
        scroll.getVerticalScrollBar().setPreferredSize(new Dimension(10, 0));
        scroll.getHorizontalScrollBar().setPreferredSize(new Dimension(0, 10));
        scroll.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scroll.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);
    }

    // ---- Buttons -------------------------------------------------------
    private enum ButtonKind {
        PRIMARY, SECONDARY, DANGER, GHOST, SIDEBAR, SIDEBAR_DANGER
    }

    private record ButtonStyle(Color bg, Color hover, Color pressed, Color fg,
            Color borderColor, Color disabledBg, Color disabledFg, Color focusRing) {
    }

    private static ButtonStyle styleFor(ButtonKind kind) {
        return switch (kind) {
            case PRIMARY -> new ButtonStyle(ACCENT, ACCENT_HOVER, new Color(0x1E40AF), Color.WHITE,
                    null, new Color(0x93C5FD), Color.WHITE, new Color(0xBFDBFE));
            case SECONDARY -> new ButtonStyle(SURFACE, new Color(0xF1F5F9), new Color(0xE2E8F0), INK_SOFT,
                    BORDER_STRONG, new Color(0xF8FAFC), new Color(0x94A3B8), new Color(0xBFDBFE));
            case DANGER -> new ButtonStyle(SURFACE, DANGER_SOFT, new Color(0xFEE2E2), DANGER,
                    new Color(0xFCA5A5), SURFACE, new Color(0xFCA5A5), new Color(0xFECACA));
            case GHOST -> new ButtonStyle(null, new Color(0xF1F5F9), new Color(0xE2E8F0), INK_SOFT,
                    null, null, new Color(0x94A3B8), new Color(0xBFDBFE));
            case SIDEBAR -> new ButtonStyle(null, SIDEBAR_HOVER, new Color(0x334155), SIDEBAR_TEXT,
                    null, null, SIDEBAR_DISABLED, new Color(0x60A5FA));
            case SIDEBAR_DANGER -> new ButtonStyle(null, new Color(0x3B1D1D), new Color(0x4C1D1D),
                    new Color(0xFCA5A5), null, null, SIDEBAR_DISABLED, new Color(0xFCA5A5));
        };
    }

    public static void primary(JButton button) {
        styleButton(button, ButtonKind.PRIMARY, 8);
    }

    public static void secondary(JButton button) {
        styleButton(button, ButtonKind.SECONDARY, 8);
    }

    public static void danger(JButton button) {
        styleButton(button, ButtonKind.DANGER, 8);
    }

    public static void ghost(JButton button) {
        styleButton(button, ButtonKind.GHOST, 8);
    }

    public static void sidebarButton(JButton button) {
        styleButton(button, ButtonKind.SIDEBAR, 8);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setBorder(new EmptyBorder(9, 14, 9, 14));
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    public static void sidebarDangerButton(JButton button) {
        styleButton(button, ButtonKind.SIDEBAR_DANGER, 8);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setBorder(new EmptyBorder(9, 14, 9, 14));
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    private static void styleButton(JButton button, ButtonKind kind, int radius) {
        button.setUI(new RoundButtonUI(radius));
        button.setFont(FONT_BUTTON);
        button.setForeground(INK_SOFT);
        button.setContentAreaFilled(false);
        button.setOpaque(false);
        button.setFocusPainted(false);
        button.setRolloverEnabled(true);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        if (button.getBorder() == null || !(button.getBorder() instanceof EmptyBorder)) {
            button.setBorder(new EmptyBorder(9, 16, 9, 16));
        }
        button.putClientProperty(STYLE_KEY, styleFor(kind));
        button.setPreferredSize(null);
        button.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                button.repaint();
            }

            @Override
            public void focusLost(FocusEvent e) {
                button.repaint();
            }
        });
    }

    // ---- Tables --------------------------------------------------------
    public static void styleTable(JTable table, JScrollPane scroll) {
        table.setFont(FONT_BASE);
        table.setForeground(INK);
        table.setBackground(SURFACE);
        table.setSelectionBackground(ACCENT_SOFT);
        table.setSelectionForeground(INK);
        table.setRowHeight(38);
        table.setShowVerticalLines(false);
        table.setShowHorizontalLines(true);
        table.setGridColor(new Color(0xF1F5F9));
        table.setIntercellSpacing(new Dimension(0, 0));
        table.setFillsViewportHeight(true);
        table.setAutoCreateRowSorter(false);
        table.setFocusable(false);
        table.setRowSelectionAllowed(true);
        table.setColumnSelectionAllowed(false);

        JTableHeader header = table.getTableHeader();
        header.setReorderingAllowed(false);
        header.setPreferredSize(new Dimension(0, 38));
        header.setDefaultRenderer(new HeaderRenderer());
        if (header.getUI() != null) {
            header.setBackground(SURFACE_ALT);
        }
        table.setDefaultRenderer(Object.class, new BodyRenderer());

        scroll.setBorder(new RoundedBorder(BORDER, 10, new Insets(1, 1, 1, 1)));
        scroll.setBackground(SURFACE);
        scroll.getViewport().setBackground(SURFACE);
        styleScrollBar(scroll);
        scroll.setBorder(new RoundedBorder(BORDER, 10, new Insets(1, 1, 1, 1)));
    }

    public static void setColumnWidths(JTable table, int... widths) {
        for (int i = 0; i < widths.length && i < table.getColumnModel().getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setPreferredWidth(widths[i]);
        }
    }

    public static void rightAlign(JTable table, int... columns) {
        for (int column : columns) {
            if (column >= 0 && column < table.getColumnModel().getColumnCount()) {
                javax.swing.table.TableColumn tableColumn = table.getColumnModel().getColumn(column);
                tableColumn.setCellRenderer(new BodyRenderer(SwingConstants.RIGHT));
            }
        }
    }

    // ---- Window --------------------------------------------------------
    public static void frame(JFrame frame) {
        frame.getContentPane().setBackground(BG);
    }

    public static void setMinimumSize(JFrame frame, int width, int height) {
        frame.setMinimumSize(new Dimension(width, height));
    }

    // ---- Komponen kustom ----------------------------------------------
    public static final class RoundedBorder extends AbstractBorder {

        private final Color color;
        private final int radius;
        private final Insets insets;

        public RoundedBorder(Color color, int radius, Insets insets) {
            this.color = color;
            this.radius = radius;
            this.insets = insets;
        }

        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(color);
            g2.drawRoundRect(x, y, width - 1, height - 1, radius, radius);
            g2.dispose();
        }

        @Override
        public Insets getBorderInsets(Component c) {
            return insets;
        }

        @Override
        public Insets getBorderInsets(Component c, Insets destination) {
            destination.set(insets.top, insets.left, insets.bottom, insets.right);
            return destination;
        }
    }

    public static final class RoundedPanel extends JPanel {

        private int radius = 12;

        public RoundedPanel() {
            setOpaque(false);
        }

        public void setRadius(int radius) {
            this.radius = radius;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(getBackground());
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    private static final class RoundButtonUI extends BasicButtonUI {

        private final int radius;

        RoundButtonUI(int radius) {
            this.radius = radius;
        }

        @Override
        public void installDefaults(AbstractButton button) {
            super.installDefaults(button);
            button.setFocusPainted(false);
        }

        @Override
        public void paint(Graphics g, JComponent c) {
            AbstractButton button = (AbstractButton) c;
            ButtonStyle style = (ButtonStyle) button.getClientProperty(STYLE_KEY);
            if (style != null) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                ButtonModel model = button.getModel();
                boolean enabled = button.isEnabled();
                if (!enabled) {
                    if (style.disabledBg() != null) {
                        g2.setColor(style.disabledBg());
                        g2.fillRoundRect(0, 0, button.getWidth(), button.getHeight(), radius, radius);
                    }
                } else {
                    Color fill = style.bg();
                    if (model.isPressed()) {
                        fill = style.pressed();
                    } else if (model.isRollover()) {
                        fill = style.hover();
                    }
                    if (fill != null) {
                        g2.setColor(fill);
                        g2.fillRoundRect(0, 0, button.getWidth(), button.getHeight(), radius, radius);
                    }
                }
                if (enabled && style.borderColor() != null) {
                    g2.setColor(style.borderColor());
                    g2.drawRoundRect(0, 0, button.getWidth() - 1, button.getHeight() - 1, radius, radius);
                }
                if (enabled && button.isFocusOwner() && style.focusRing() != null) {
                    g2.setColor(style.focusRing());
                    g2.setStroke(new BasicStroke(1.4f));
                    g2.drawRoundRect(2, 2, button.getWidth() - 5, button.getHeight() - 5,
                            Math.max(2, radius - 2), Math.max(2, radius - 2));
                }
                g2.dispose();
            }
            super.paint(g, c);
        }

        @Override
        protected void paintText(Graphics g, JComponent c, Rectangle textRect, String text) {
            AbstractButton button = (AbstractButton) c;
            ButtonStyle style = (ButtonStyle) button.getClientProperty(STYLE_KEY);
            if (style == null) {
                super.paintText(g, c, textRect, text);
                return;
            }
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            g2.setFont(button.getFont());
            g2.setColor(button.isEnabled() ? style.fg() : style.disabledFg());
            FontMetrics metrics = g2.getFontMetrics();
            int x = textRect.x + Math.max(0, (textRect.width - metrics.stringWidth(text)) / 2);
            int y = textRect.y + (textRect.height - metrics.getHeight()) / 2 + metrics.getAscent();
            g2.drawString(text, x, y);
            g2.dispose();
        }
    }

    private static final class HeaderRenderer implements TableCellRenderer {

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                boolean hasFocus, int row, int column) {
            JLabel label = new JLabel(value == null ? "" : value.toString());
            label.setFont(FONT_LABEL);
            label.setForeground(MUTED);
            label.setBackground(SURFACE_ALT);
            label.setOpaque(true);
            label.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER),
                    new EmptyBorder(0, 10, 0, 10)));
            return label;
        }
    }

    private static final class BodyRenderer extends DefaultTableCellRenderer {

        private final int alignment;

        BodyRenderer() {
            this(SwingConstants.LEFT);
        }

        BodyRenderer(int alignment) {
            this.alignment = alignment;
            setHorizontalAlignment(alignment);
        }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                boolean hasFocus, int row, int column) {
            Component component = super.getTableCellRendererComponent(table, value, isSelected, false, row, column);
            if (component instanceof JLabel label) {
                label.setFont(FONT_BASE);
                label.setBorder(new EmptyBorder(0, 10, 0, 10));
                label.setHorizontalAlignment(alignment);
                if (isSelected) {
                    label.setBackground(ACCENT_SOFT);
                    label.setForeground(INK);
                } else {
                    label.setBackground(row % 2 == 0 ? SURFACE : SURFACE_ALT);
                    label.setForeground(INK);
                }
            }
            return component;
        }
    }

    private static final class FlatScrollBarUI extends BasicScrollBarUI {

        @Override
        protected JButton createDecreaseButton(int orientation) {
            return zeroButton();
        }

        @Override
        protected JButton createIncreaseButton(int orientation) {
            return zeroButton();
        }

        private JButton zeroButton() {
            JButton button = new JButton();
            button.setPreferredSize(new Dimension(0, 0));
            button.setMinimumSize(new Dimension(0, 0));
            button.setMaximumSize(new Dimension(0, 0));
            button.setBorder(BorderFactory.createEmptyBorder());
            return button;
        }

        @Override
        protected void paintTrack(Graphics g, JComponent c, Rectangle trackBounds) {
            g.setColor(SURFACE);
            g.fillRect(trackBounds.x, trackBounds.y, trackBounds.width, trackBounds.height);
        }

        @Override
        protected void paintThumb(Graphics g, JComponent c, Rectangle thumbBounds) {
            if (thumbBounds.isEmpty() || !scrollbar.isEnabled()) {
                return;
            }
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(new Color(0xCBD5E1));
            int width = thumbBounds.width - 4;
            int height = thumbBounds.height - 4;
            if (scrollbar.getOrientation() == JScrollBar.VERTICAL) {
                g2.fillRoundRect(thumbBounds.x + 2, thumbBounds.y + 2, width, height, 6, 6);
            } else {
                g2.fillRoundRect(thumbBounds.x + 2, thumbBounds.y + 2, width, height, 6, 6);
            }
            g2.dispose();
        }

        @Override
        protected Dimension getMinimumThumbSize() {
            return new Dimension(8, 30);
        }
    }
}
