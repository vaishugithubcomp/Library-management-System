import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.table.*;

/**
 * Shared Swing theme, color palette, typography, and component styling helpers
 * for the SVKM College Library Management System.
 */
public final class AppTheme {

    // --- Color Palette (Academic Navy + Clean Slate) ---
    public static final Color BG_CANVAS = new Color(241, 245, 249);       // #F1F5F9
    public static final Color BG_CARD = Color.WHITE;
    public static final Color BG_SUBTLE = new Color(248, 250, 252);       // #F8FAFC

    public static final Color PRIMARY = new Color(30, 58, 138);           // #1E3A8A
    public static final Color PRIMARY_DARK = new Color(23, 37, 84);       // #172554
    public static final Color PRIMARY_LIGHT = new Color(219, 234, 254);   // #DBEAFE

    public static final Color BTN_PRIMARY = new Color(37, 99, 235);       // #2563EB
    public static final Color BTN_PRIMARY_HOVER = new Color(29, 78, 216); // #1D4ED8

    public static final Color BTN_SUCCESS = new Color(5, 150, 105);       // #059669
    public static final Color BTN_SUCCESS_HOVER = new Color(4, 120, 87);  // #047857

    public static final Color BTN_INFO = new Color(13, 148, 136);         // #0D9488
    public static final Color BTN_INFO_HOVER = new Color(15, 118, 110);   // #0F766E

    public static final Color BTN_WARN = new Color(217, 119, 6);          // #D97706
    public static final Color BTN_WARN_HOVER = new Color(180, 83, 9);     // #B45309

    public static final Color BTN_DANGER = new Color(220, 38, 38);        // #DC2626
    public static final Color BTN_DANGER_HOVER = new Color(185, 28, 28);  // #B91C1C

    public static final Color BTN_NEUTRAL = new Color(71, 85, 105);       // #475569
    public static final Color BTN_NEUTRAL_HOVER = new Color(51, 65, 85);  // #334155

    public static final Color TEXT_PRIMARY = new Color(15, 23, 42);       // #0F172A
    public static final Color TEXT_SECONDARY = new Color(71, 85, 105);    // #475569
    public static final Color BORDER_LIGHT = new Color(203, 213, 225);    // #CBD5E1
    public static final Color BORDER_FOCUS = new Color(37, 99, 235);      // #2563EB
    public static final Color TABLE_GRID = new Color(226, 232, 240);      // #E2E8F0

    // --- Typography ---
    public static final String FONT_FAMILY = "Segoe UI";
    public static final Font FONT_HERO = new Font(FONT_FAMILY, Font.BOLD, 28);
    public static final Font FONT_HEADER_TITLE = new Font(FONT_FAMILY, Font.BOLD, 24);
    public static final Font FONT_HEADER_SUB = new Font(FONT_FAMILY, Font.PLAIN, 14);
    public static final Font FONT_SECTION = new Font(FONT_FAMILY, Font.BOLD, 17);
    public static final Font FONT_LABEL = new Font(FONT_FAMILY, Font.BOLD, 14);
    public static final Font FONT_INPUT = new Font(FONT_FAMILY, Font.PLAIN, 15);
    public static final Font FONT_BUTTON = new Font(FONT_FAMILY, Font.BOLD, 14);
    public static final Font FONT_MENU = new Font(FONT_FAMILY, Font.BOLD, 14);
    public static final Font FONT_MENU_ITEM = new Font(FONT_FAMILY, Font.PLAIN, 14);
    public static final Font FONT_TABLE_HEADER = new Font(FONT_FAMILY, Font.BOLD, 14);
    public static final Font FONT_TABLE_CELL = new Font(FONT_FAMILY, Font.PLAIN, 14);

    private static boolean lafInitialized = false;

    private AppTheme() {
    }

    /**
     * Initializes global Swing UI defaults once for dialogs, menus, and tooltips.
     */
    public static void initLookAndFeel() {
        if (lafInitialized) {
            return;
        }
        lafInitialized = true;
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }
        UIManager.put("OptionPane.background", BG_CARD);
        UIManager.put("Panel.background", BG_CANVAS);
        UIManager.put("OptionPane.messageFont", FONT_INPUT);
        UIManager.put("OptionPane.buttonFont", FONT_BUTTON);
        UIManager.put("OptionPane.messageForeground", TEXT_PRIMARY);
    }

    /**
     * Configures common JFrame size, centering, background, and close behavior.
     */
    public static void styleFrame(JFrame frame, String title, int width, int height, boolean exitOnClose) {
        initLookAndFeel();
        frame.setTitle(title);
        frame.setSize(width, height);
        frame.setMinimumSize(new Dimension(Math.min(width, 820), Math.min(height, 540)));
        frame.setLocationRelativeTo(null);
        frame.getContentPane().setBackground(BG_CANVAS);
        frame.setDefaultCloseOperation(exitOnClose ? JFrame.EXIT_ON_CLOSE : JFrame.DISPOSE_ON_CLOSE);
    }

    /**
     * Creates a gradient navy header banner for frames.
     */
    public static JPanel createHeaderPanel(String title, String subtitle) {
        JPanel header = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, PRIMARY_DARK, getWidth(), 0, PRIMARY);
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
                // Subtle accent bottom line
                g2.setColor(BTN_PRIMARY);
                g2.fillRect(0, getHeight() - 3, getWidth(), 3);
                g2.dispose();
            }
        };
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setBorder(new EmptyBorder(18, 28, 20, 28));
        header.setOpaque(false);

        JLabel titleLbl = new JLabel(title);
        titleLbl.setFont(FONT_HEADER_TITLE);
        titleLbl.setForeground(Color.WHITE);
        titleLbl.setAlignmentX(Component.LEFT_ALIGNMENT);

        header.add(titleLbl);

        if (subtitle != null && !subtitle.trim().isEmpty()) {
            JLabel subLbl = new JLabel(subtitle);
            subLbl.setFont(FONT_HEADER_SUB);
            subLbl.setForeground(PRIMARY_LIGHT);
            subLbl.setBorder(new EmptyBorder(4, 0, 0, 0));
            subLbl.setAlignmentX(Component.LEFT_ALIGNMENT);
            header.add(subLbl);
        }
        return header;
    }

    /**
     * Creates a clean white card container with a subtle rounded border.
     */
    public static JPanel createCardPanel(LayoutManager layout, int padVertical, int padHorizontal) {
        JPanel card = new JPanel(layout) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(BG_CARD);
                g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 14, 14);
                g2.setColor(BORDER_LIGHT);
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 14, 14);
                g2.dispose();
            }
        };
        card.setOpaque(false);
        card.setBorder(new EmptyBorder(padVertical, padHorizontal, padVertical, padHorizontal));
        return card;
    }

    /**
     * Creates a padded canvas wrapper panel with BG_CANVAS background.
     */
    public static JPanel createCanvasPanel(LayoutManager layout, int padVertical, int padHorizontal) {
        JPanel panel = new JPanel(layout);
        panel.setBackground(BG_CANVAS);
        panel.setBorder(new EmptyBorder(padVertical, padHorizontal, padVertical, padHorizontal));
        return panel;
    }

    /**
     * Creates a styled footer action bar.
     */
    public static JPanel createFooterBar(int alignment, int hgap) {
        JPanel bar = new JPanel(new FlowLayout(alignment, hgap, 12));
        bar.setBackground(BG_CARD);
        bar.setBorder(new MatteBorder(1, 0, 0, 0, BORDER_LIGHT));
        return bar;
    }

    public static void styleLabel(JLabel label) {
        label.setFont(FONT_LABEL);
        label.setForeground(TEXT_PRIMARY);
    }

    public static void styleSectionLabel(JLabel label) {
        label.setFont(FONT_SECTION);
        label.setForeground(PRIMARY);
    }

    /**
     * Styles JTextField / JPasswordField with padding and focus highlight.
     */
    public static void styleTextField(final JTextField field) {
        field.setFont(FONT_INPUT);
        field.setForeground(TEXT_PRIMARY);
        field.setBackground(Color.WHITE);
        field.setCaretColor(PRIMARY);
        field.setPreferredSize(new Dimension(240, 38));
        setFieldBorder(field, BORDER_LIGHT, 1);

        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                setFieldBorder(field, BORDER_FOCUS, 2);
            }

            @Override
            public void focusLost(FocusEvent e) {
                setFieldBorder(field, BORDER_LIGHT, 1);
            }
        });
    }

    private static void setFieldBorder(JTextField field, Color color, int thickness) {
        int pad = thickness == 2 ? 5 : 6;
        field.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(color, thickness, true),
            new EmptyBorder(pad, 10, pad, 10)
        ));
    }

    public static void styleComboBox(JComboBox box) {
        box.setFont(FONT_INPUT);
        box.setForeground(TEXT_PRIMARY);
        box.setBackground(Color.WHITE);
        box.setPreferredSize(new Dimension(240, 38));
        box.setBorder(new LineBorder(BORDER_LIGHT, 1, true));
    }

    public static void styleRadioButton(JRadioButton rb) {
        rb.setFont(FONT_INPUT);
        rb.setForeground(TEXT_PRIMARY);
        rb.setOpaque(false);
        rb.setFocusPainted(false);
        rb.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    /**
     * Applies modern flat rounded styling with hover feedback to an existing JButton.
     */
    public static void styleButton(final JButton btn, final Color bg, final Color hoverBg) {
        btn.setFont(FONT_BUTTON);
        btn.setForeground(Color.WHITE);
        btn.setBackground(bg);
        btn.setOpaque(false);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(9, 20, 9, 20));
        btn.setUI(new RoundedButtonUI(bg, hoverBg));
    }

    /**
     * Styles a JMenuBar and its menus/items cleanly.
     */
    public static void styleMenuBar(JMenuBar mb, JMenu... menus) {
        mb.setBackground(Color.WHITE);
        mb.setBorder(new MatteBorder(0, 0, 1, 0, BORDER_LIGHT));
        mb.setPreferredSize(new Dimension(mb.getWidth(), 38));
        for (JMenu menu : menus) {
            menu.setFont(FONT_MENU);
            menu.setForeground(TEXT_PRIMARY);
            menu.setBorder(new EmptyBorder(4, 12, 4, 12));
            menu.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            for (int i = 0; i < menu.getItemCount(); i++) {
                JMenuItem item = menu.getItem(i);
                if (item != null) {
                    item.setFont(FONT_MENU_ITEM);
                    item.setForeground(TEXT_PRIMARY);
                    item.setBackground(Color.WHITE);
                    item.setBorder(new EmptyBorder(6, 14, 6, 18));
                    item.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                }
            }
        }
    }

    /**
     * Styles a JTable and its enclosing JScrollPane for report screens.
     */
    public static void styleTable(JTable table, JScrollPane scrollPane) {
        table.setFont(FONT_TABLE_CELL);
        table.setForeground(TEXT_PRIMARY);
        table.setBackground(Color.WHITE);
        table.setRowHeight(34);
        table.setGridColor(TABLE_GRID);
        table.setShowVerticalLines(false);
        table.setShowHorizontalLines(true);
        table.setSelectionBackground(PRIMARY_LIGHT);
        table.setSelectionForeground(TEXT_PRIMARY);
        table.setFillsViewportHeight(true);
        table.setIntercellSpacing(new Dimension(12, 1));

        JTableHeader header = table.getTableHeader();
        header.setFont(FONT_TABLE_HEADER);
        header.setBackground(PRIMARY);
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(header.getWidth(), 40));
        header.setReorderingAllowed(false);

        // Custom header renderer so colors render consistently on Windows LAF
        header.setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object value,
                    boolean isSelected, boolean hasFocus, int row, int col) {
                JLabel lbl = (JLabel) super.getTableCellRendererComponent(
                        t, value, isSelected, hasFocus, row, col);
                lbl.setBackground(PRIMARY);
                lbl.setForeground(Color.WHITE);
                lbl.setFont(FONT_TABLE_HEADER);
                lbl.setHorizontalAlignment(SwingConstants.LEFT);
                lbl.setBorder(new EmptyBorder(0, 12, 0, 12));
                lbl.setOpaque(true);
                return lbl;
            }
        });

        // Zebra striping and cell padding
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object value,
                    boolean isSelected, boolean hasFocus, int row, int col) {
                JLabel lbl = (JLabel) super.getTableCellRendererComponent(
                        t, value, isSelected, hasFocus, row, col);
                lbl.setFont(FONT_TABLE_CELL);
                lbl.setBorder(new EmptyBorder(0, 12, 0, 12));
                if (isSelected) {
                    lbl.setBackground(PRIMARY_LIGHT);
                    lbl.setForeground(PRIMARY_DARK);
                } else {
                    lbl.setBackground(row % 2 == 0 ? Color.WHITE : BG_SUBTLE);
                    lbl.setForeground(TEXT_PRIMARY);
                }
                return lbl;
            }
        });

        scrollPane.setBorder(new LineBorder(BORDER_LIGHT, 1, true));
        scrollPane.getViewport().setBackground(Color.WHITE);
    }

    /**
     * Applies a uniform styled report layout (header, table card, footer Exit button).
     */
    public static void buildReportLayout(JFrame frame, String reportTitle, JTable table, JButton exitBtn) {
        styleFrame(frame, "SVKM College, Dhule — " + reportTitle, 1040, 700, false);
        Container d = frame.getContentPane();
        d.setLayout(new BorderLayout());

        d.add(createHeaderPanel("SVKM College, Dhule", reportTitle), BorderLayout.NORTH);

        JScrollPane jsp = new JScrollPane(table);
        styleTable(table, jsp);

        JPanel centerWrap = createCanvasPanel(new BorderLayout(), 20, 24);
        JPanel card = createCardPanel(new BorderLayout(), 14, 14);
        card.add(jsp, BorderLayout.CENTER);
        centerWrap.add(card, BorderLayout.CENTER);
        d.add(centerWrap, BorderLayout.CENTER);

        styleButton(exitBtn, BTN_NEUTRAL, BTN_NEUTRAL_HOVER);
        exitBtn.setPreferredSize(new Dimension(130, 40));
        JPanel footer = createFooterBar(FlowLayout.RIGHT, 20);
        footer.add(exitBtn);
        d.add(footer, BorderLayout.SOUTH);
    }

    /**
     * Helper to build GridBagConstraints cleanly for aligned 2-column or 4-column forms.
     */
    public static GridBagConstraints gbc(int x, int y, int width, double weightx, int fill) {
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = x;
        c.gridy = y;
        c.gridwidth = width;
        c.weightx = weightx;
        c.fill = fill;
        c.anchor = GridBagConstraints.WEST;
        c.insets = new Insets(9, 10, 9, 10);
        return c;
    }

    /**
     * Loads the first existing image file from candidate paths.
     */
    public static BufferedImage loadImage(String... paths) {
        for (String path : paths) {
            try {
                File f = new File(path);
                if (f.exists() && f.isFile()) {
                    BufferedImage img = ImageIO.read(f);
                    if (img != null) {
                        return img;
                    }
                }
            } catch (Exception ignored) {
            }
        }
        return null;
    }

    /**
     * Panel that scales and paints an image smoothly inside rounded corners.
     */
    public static class ScaledImagePanel extends JPanel {
        private final BufferedImage image;
        private final boolean coverMode;

        public ScaledImagePanel(BufferedImage image, boolean coverMode) {
            this.image = image;
            this.coverMode = coverMode;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
            g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

            int w = getWidth();
            int h = getHeight();
            Shape clip = new RoundRectangle2D.Float(0, 0, w - 1, h - 1, 14, 14);
            g2.setClip(clip);

            if (image != null) {
                double imgW = image.getWidth();
                double imgH = image.getHeight();
                double scale = coverMode
                        ? Math.max(w / imgW, h / imgH)
                        : Math.min(w / imgW, h / imgH);
                int drawW = (int) Math.round(imgW * scale);
                int drawH = (int) Math.round(imgH * scale);
                int x = (w - drawW) / 2;
                int y = (h - drawH) / 2;
                if (!coverMode) {
                    g2.setColor(BG_CARD);
                    g2.fillRect(0, 0, w, h);
                }
                g2.drawImage(image, x, y, drawW, drawH, null);
            } else {
                g2.setColor(PRIMARY_LIGHT);
                g2.fillRect(0, 0, w, h);
                g2.setColor(PRIMARY_DARK);
                g2.setFont(FONT_SECTION);
                FontMetrics fm = g2.getFontMetrics();
                String msg = "SVKM College, Dhule";
                g2.drawString(msg, (w - fm.stringWidth(msg)) / 2, h / 2);
            }

            g2.setClip(null);
            g2.setColor(BORDER_LIGHT);
            g2.drawRoundRect(0, 0, w - 1, h - 1, 14, 14);
            g2.dispose();
        }
    }

    /**
     * Custom ButtonUI that renders rounded flat buttons with hover and press states.
     */
    private static class RoundedButtonUI extends BasicButtonUI {
        private final Color baseColor;
        private final Color hoverColor;
        private boolean hovered = false;
        private boolean pressed = false;

        RoundedButtonUI(Color baseColor, Color hoverColor) {
            this.baseColor = baseColor;
            this.hoverColor = hoverColor;
        }

        @Override
        public void installUI(JComponent c) {
            super.installUI(c);
            c.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    hovered = true;
                    c.repaint();
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    hovered = false;
                    pressed = false;
                    c.repaint();
                }

                @Override
                public void mousePressed(MouseEvent e) {
                    pressed = true;
                    c.repaint();
                }

                @Override
                public void mouseReleased(MouseEvent e) {
                    pressed = false;
                    c.repaint();
                }
            });
        }

        @Override
        public void paint(Graphics g, JComponent c) {
            AbstractButton b = (AbstractButton) c;
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            Color fill = baseColor;
            if (!b.isEnabled()) {
                fill = BORDER_LIGHT;
            } else if (pressed) {
                fill = hoverColor.darker();
            } else if (hovered) {
                fill = hoverColor;
            }

            g2.setColor(fill);
            g2.fillRoundRect(0, 0, c.getWidth(), c.getHeight(), 10, 10);
            g2.dispose();

            super.paint(g, c);
        }
    }
}
