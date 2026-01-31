package com.gamezone.util;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

public class StyleUtils {
    // Color Palette
    public static final Color BG_COLOR_MAIN = new Color(30, 30, 30);
    public static final Color BG_COLOR_PANEL = new Color(45, 45, 45);
    public static final Color FG_COLOR_TEXT = new Color(240, 240, 240);
    public static final Color ACCENT_COLOR = new Color(100, 100, 255); // Neon Blue
    public static final Color HOVER_COLOR = new Color(80, 80, 220);
    public static final Color ERROR_COLOR = new Color(255, 80, 80);

    // Fonts
    public static final Font FONT_TITLE = new Font("Segoe UI", Font.BOLD, 24);
    public static final Font FONT_HEADER = new Font("Segoe UI", Font.BOLD, 16);
    public static final Font FONT_NORMAL = new Font("Segoe UI", Font.PLAIN, 14);

    // Common Styling Method
    // Common Styling Method
    public static void styleFrame(JFrame frame) {
        frame.getContentPane().setBackground(BG_COLOR_MAIN);
        // Removed standard look and feel to respect custom colors
    }

    public static void styleLabel(JLabel label) {
        label.setForeground(FG_COLOR_TEXT);
        label.setFont(FONT_NORMAL);
    }

    public static void styleTitle(JLabel label) {
        label.setForeground(ACCENT_COLOR);
        label.setFont(FONT_TITLE);
    }

    public static JButton createStyledButton(String text) {
        JButton btn = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                if (getModel().isPressed()) {
                    g.setColor(HOVER_COLOR);
                } else if (getModel().isRollover()) {
                    g.setColor(HOVER_COLOR);
                } else {
                    g.setColor(getBackground());
                }
                g.fillRect(0, 0, getWidth(), getHeight());
                super.paintComponent(g);
            }
        };
        btn.setFont(FONT_HEADER);
        btn.setForeground(Color.WHITE);
        btn.setBackground(ACCENT_COLOR);
        btn.setFocusPainted(false);
        btn.setContentAreaFilled(false);
        btn.setOpaque(true);
        btn.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(ACCENT_COLOR, 1),
                new EmptyBorder(10, 20, 10, 20)));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(HOVER_COLOR);
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(ACCENT_COLOR);
            }
        });
        return btn;
    }

    public static void styleTextField(JTextField txt) {
        txt.setBackground(BG_COLOR_PANEL);
        txt.setForeground(FG_COLOR_TEXT);
        txt.setCaretColor(FG_COLOR_TEXT);
        txt.setFont(FONT_NORMAL);
        txt.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(100, 100, 100)),
                new EmptyBorder(5, 5, 5, 5)));
    }

    public static void styleTextArea(JTextArea txt) {
        txt.setBackground(BG_COLOR_PANEL);
        txt.setForeground(FG_COLOR_TEXT);
        txt.setCaretColor(FG_COLOR_TEXT);
        txt.setFont(FONT_NORMAL);
        txt.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
    }

    public static void styleTable(JTable table) {
        table.setBackground(BG_COLOR_PANEL);
        table.setForeground(FG_COLOR_TEXT);
        table.setGridColor(new Color(60, 60, 60));
        table.setSelectionBackground(ACCENT_COLOR);
        table.setSelectionForeground(Color.WHITE);
        table.setFont(FONT_NORMAL);

        table.getTableHeader().setBackground(new Color(20, 20, 20));
        table.getTableHeader().setForeground(ACCENT_COLOR);
        table.getTableHeader().setFont(FONT_HEADER);
    }
}
