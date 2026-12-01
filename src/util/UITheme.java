package util;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.plaf.basic.BasicComboBoxUI;
import javax.swing.plaf.basic.BasicTabbedPaneUI;
import javax.swing.table.*;

public final class UITheme {
    public static final Color NAVY = new Color(213, 220, 227);
    public static final Color NAVY_LIGHT = new Color(37, 45, 55);
    public static final Color BLUE = new Color(198, 245, 75);
    public static final Color BG = new Color(23, 28, 35);
    public static final Color WHITE = new Color(37, 45, 55);
    public static final Color TEXT = new Color(213, 220, 227);
    public static final Color MUTED = new Color(174, 183, 194);
    public static final Color BORDER = new Color(66, 77, 89);
    public static final Color PALE_BLUE = new Color(48, 58, 68);
    public static final Color ACCENT = new Color(198, 245, 75);
    public static final Color PANEL = new Color(37, 45, 55);
    public static final Color INPUT = new Color(29, 36, 44);

    private UITheme() {
    }

    public static void stylePanel(Container root) {
        if (root instanceof JComponent) {
            ((JComponent) root).setBackground(BG);
            ((JComponent) root).setForeground(TEXT);
        }
        for (Component c : root.getComponents()) {
            if (c instanceof JTable) {
                styleTable((JTable) c);
            } else if (c instanceof JScrollPane) {
                JScrollPane sp = (JScrollPane) c;
                sp.setBackground(PANEL);
                sp.getViewport().setBackground(INPUT);
                sp.setBorder(new LineBorder(BORDER, 1, true));
                sp.getVerticalScrollBar().setBackground(PANEL);
                sp.getHorizontalScrollBar().setBackground(PANEL);
                Component view = sp.getViewport().getView();
                if (view instanceof JTable)
                    styleTable((JTable) view);
                else if (view instanceof Container)
                    stylePanel((Container) view);
            } else if (c instanceof JTabbedPane) {
                JTabbedPane tabs = (JTabbedPane) c;
                tabs.setOpaque(true);
                tabs.setBackground(PANEL);
                tabs.setForeground(TEXT);
                tabs.setUI(new BasicTabbedPaneUI() {
                    @Override
                    protected void paintTabBackground(Graphics g, int tabPlacement,
                            int tabIndex, int x, int y, int w, int h, boolean isSelected) {
                        g.setColor(isSelected ? new Color(48, 58, 68) : PANEL);
                        g.fillRect(x, y, w, h);
                    }

                    @Override
                    protected void paintContentBorder(Graphics g, int tabPlacement,
                            int selectedIndex) {
                        g.setColor(PANEL);
                        int x = tabPane.getInsets().left;
                        int y = calculateTabAreaHeight(tabPlacement, runCount, maxTabHeight);
                        g.fillRect(x, y, tabPane.getWidth() - x - tabPane.getInsets().right,
                                tabPane.getHeight() - y - tabPane.getInsets().bottom);
                    }

                    @Override
                    protected void paintText(Graphics g, int tabPlacement,
                            java.awt.Font font, java.awt.FontMetrics metrics, int tabIndex,
                            String title, Rectangle textRect, boolean isSelected) {
                        g.setFont(font);
                        g.setColor(isSelected ? ACCENT : MUTED);
                        g.drawString(title, textRect.x, textRect.y + metrics.getAscent());
                    }
                });
                stylePanel(tabs);
            } else if (c instanceof JPanel) {
                JPanel panel = (JPanel) c;
                if (panel.isOpaque())
                    panel.setBackground(PANEL);
                stylePanel(panel);
            } else if (c instanceof JLabel) {
                c.setForeground(MUTED);
                c.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            } else if (c instanceof JTextField || c instanceof JPasswordField
                    || c instanceof JTextArea || c instanceof JFormattedTextField) {
                c.setFont(new Font("Segoe UI", Font.PLAIN, 13));
                c.setBackground(INPUT);
                c.setForeground(TEXT);
                if (c instanceof JComponent)
                    ((JComponent) c).setBorder(new CompoundBorder(
                            new LineBorder(BORDER, 1, true), new EmptyBorder(7, 9, 7, 9)));
                if (c instanceof JTextField)
                    ((JTextField) c).setCaretColor(ACCENT);
            } else if (c instanceof JComboBox<?>) {
                JComboBox<?> combo = (JComboBox<?>) c;
                styleComboBox(combo);
            } else if (c instanceof JButton) {
                styleButton((JButton) c);
            } else if (c instanceof Container) {
                stylePanel((Container) c);
            }
        }
    }

    /**
     * Memaksa seluruh bagian JComboBox (field terpilih, panah, dan popup)
     * memakai palet charcoal-lime, bukan warna default Look & Feel Windows.
     */
    public static void styleComboBox(JComboBox<?> combo) {
        combo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        combo.setBackground(INPUT);
        combo.setForeground(TEXT);
        combo.setOpaque(true);
        combo.setEditable(false);
        combo.setLightWeightPopupEnabled(true);
        combo.setBorder(new LineBorder(BORDER, 1, true));
        combo.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list,
                    Object value, int index, boolean selected, boolean focus) {
                super.getListCellRendererComponent(list, value, index, selected, focus);
                setOpaque(true);
                setBackground(selected ? new Color(55, 70, 43) : INPUT);
                setForeground(selected ? ACCENT : TEXT);
                setFont(new Font("Segoe UI", Font.PLAIN, 13));
                setBorder(new EmptyBorder(6, 9, 6, 9));
                return this;
            }
        });
        combo.setUI(new BasicComboBoxUI() {
            @Override
            protected JButton createArrowButton() {
                // Ikon panah digambar sebagai bentuk vektor, bukan karakter font,
                // sehingga tidak berubah menjadi kotak pada komputer tanpa glyph tertentu.
                JButton arrow = new JButton() {
                    @Override
                    protected void paintComponent(Graphics g) {
                        g.setColor(PANEL);
                        g.fillRect(0, 0, getWidth(), getHeight());
                        Graphics2D g2 = (Graphics2D) g.create();
                        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                                RenderingHints.VALUE_ANTIALIAS_ON);
                        g2.setColor(ACCENT);
                        int cx = getWidth() / 2;
                        int cy = getHeight() / 2;
                        int[] xs = { cx - 4, cx + 4, cx };
                        int[] ys = { cy - 2, cy - 2, cy + 3 };
                        g2.fillPolygon(xs, ys, 3);
                        g2.dispose();
                    }
                };
                arrow.setPreferredSize(new Dimension(30, 24));
                arrow.setMinimumSize(new Dimension(30, 24));
                arrow.setBorder(BorderFactory.createMatteBorder(0, 1, 0, 0, BORDER));
                arrow.setFocusPainted(false);
                arrow.setOpaque(true);
                arrow.setContentAreaFilled(false);
                arrow.setToolTipText("Buka pilihan");
                arrow.setUI(new BasicButtonUI());
                return arrow;
            }

            // Area utama combo digambar sendiri agar tidak muncul bidang putih.
            @Override
            public void paintCurrentValueBackground(Graphics g,
                    Rectangle bounds, boolean hasFocus) {
                g.setColor(INPUT);
                g.fillRect(bounds.x, bounds.y, bounds.width, bounds.height);
            }

        });
        combo.setBackground(INPUT);
        combo.setForeground(TEXT);
    }

    /** Terapkan default warna Swing sebelum komponen GUI dibuat. */
    public static void installGlobalDefaults() {
        UIManager.put("ComboBox.background", INPUT);
        UIManager.put("ComboBox.foreground", TEXT);
        UIManager.put("ComboBox.selectionBackground", new Color(55, 70, 43));
        UIManager.put("ComboBox.selectionForeground", ACCENT);
        UIManager.put("ComboBox.buttonBackground", PANEL);
        UIManager.put("ComboBox.disabledBackground", PANEL);
        UIManager.put("ComboBox.disabledForeground", MUTED);
        UIManager.put("List.background", INPUT);
        UIManager.put("List.foreground", TEXT);
        UIManager.put("List.selectionBackground", new Color(55, 70, 43));
        UIManager.put("List.selectionForeground", ACCENT);
        UIManager.put("TextField.background", INPUT);
        UIManager.put("TextField.foreground", TEXT);
        UIManager.put("Button.background", PANEL);
        UIManager.put("Button.foreground", TEXT);
        UIManager.put("TabbedPane.background", PANEL);
        UIManager.put("TabbedPane.foreground", TEXT);
    }

    public static void styleButton(JButton b) {
        b.setUI(new BasicButtonUI());
        b.setFont(new Font("Segoe UI", Font.BOLD, 12));
        b.setForeground(TEXT);
        b.setBackground(PANEL);
        b.setFocusPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setBorder(new CompoundBorder(new LineBorder(BORDER, 1, true),
                new EmptyBorder(9, 15, 9, 15)));
        b.setOpaque(true);
        b.setContentAreaFilled(true);
        b.setBorderPainted(true);
    }

    public static void styleTable(JTable table) {
        table.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        table.setForeground(TEXT);
        table.setBackground(INPUT);
        table.setRowHeight(32);
        table.setShowVerticalLines(false);
        table.setGridColor(BORDER);
        table.setSelectionBackground(new Color(69, 88, 48));
        table.setSelectionForeground(ACCENT);
        table.setFillsViewportHeight(true);
        table.setOpaque(true);
        DefaultTableCellRenderer cell = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object value,
                    boolean selected, boolean focus, int row, int column) {
                super.getTableCellRendererComponent(t, value, selected, focus, row, column);
                setBackground(selected ? new Color(55, 70, 43) : INPUT);
                setForeground(value instanceof Number ? ACCENT : TEXT);
                setBorder(new EmptyBorder(0, 7, 0, 7));
                return this;
            }
        };
        for (int i = 0; i < table.getColumnModel().getColumnCount(); i++)
            table.getColumnModel().getColumn(i).setCellRenderer(cell);
        JTableHeader h = table.getTableHeader();
        h.setFont(new Font("Segoe UI", Font.BOLD, 12));
        h.setBackground(PANEL);
        h.setForeground(ACCENT);
        h.setOpaque(true);
        h.setPreferredSize(new Dimension(h.getPreferredSize().width, 38));
        h.setReorderingAllowed(false);
        h.setBorder(new MatteBorder(0, 0, 1, 0, BORDER));
        h.setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object value,
                    boolean selected, boolean focus, int row, int column) {
                super.getTableCellRendererComponent(t, value, selected, focus, row, column);
                setBackground(PANEL);
                setForeground(ACCENT);
                setFont(new Font("Segoe UI", Font.BOLD, 12));
                setBorder(new EmptyBorder(0, 7, 0, 7));
                return this;
            }
        });
    }

    public static JLabel sectionTitle(String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("Segoe UI", Font.BOLD, 19));
        l.setForeground(ACCENT);
        return l;
    }

    public static JLabel muted(String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        l.setForeground(MUTED);
        return l;
    }
}
