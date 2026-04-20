package ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.*;
import java.util.function.Consumer;

public class Sidebar extends JPanel {
    private String currentSelected = "Stack";
    private Consumer<String> onSelectionChanged;
    private JPanel buttonContainer;
    private final Map<String, NavItem> navItems = new LinkedHashMap<>();

    public Sidebar(Consumer<String> onSelectionChanged) {
        this.onSelectionChanged = onSelectionChanged;
        setLayout(new BorderLayout());
        setBackground(UIConstants.SIDEBAR_BG);
        setPreferredSize(new Dimension(UIConstants.SIDEBAR_WIDTH, 0));
        setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, UIConstants.BORDER));

        // Header
        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setOpaque(false);
        header.setBorder(new EmptyBorder(40, 30, 40, 30));

        JLabel logo = new JLabel("DSA VISUALIZER");
        logo.setFont(UIConstants.FONT_HEADER);
        logo.setForeground(UIConstants.TEXT_PRIMARY);
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel version = new JLabel("PRO EDITION V3.0");
        version.setFont(UIConstants.FONT_SMALL.deriveFont(Font.BOLD));
        version.setForeground(UIConstants.ACCENT);
        version.setAlignmentX(Component.LEFT_ALIGNMENT);

        header.add(logo);
        header.add(Box.createRigidArea(new Dimension(0, 8)));
        header.add(version);
        add(header, BorderLayout.NORTH);

        // Buttons
        buttonContainer = new JPanel();
        buttonContainer.setLayout(new BoxLayout(buttonContainer, BoxLayout.Y_AXIS));
        buttonContainer.setOpaque(false);
        buttonContainer.setBorder(new EmptyBorder(0, 15, 0, 15));

        String[] structures = {"Stack", "Queue", "Array (Sorting)", "Binary Search Tree", "Graph", "Recursion"};
        for (String s : structures) {
            NavItem item = new NavItem(s);
            navItems.put(s, item);
            buttonContainer.add(item);
            buttonContainer.add(Box.createRigidArea(new Dimension(0, 8)));
        }

        JScrollPane scrollPane = new JScrollPane(buttonContainer);
        scrollPane.setBorder(null);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.getVerticalScrollBar().setPreferredSize(new Dimension(0, 0)); // Hidden but scrollable
        add(scrollPane, BorderLayout.CENTER);
        
        // Footer
        JPanel footer = new JPanel(new BorderLayout());
        footer.setOpaque(false);
        footer.setBorder(new EmptyBorder(30, 25, 30, 25));
        
        JButton helpBtn = new JButton("DOCUMENTATION");
        styleFooterButton(helpBtn);
        footer.add(helpBtn);
        add(footer, BorderLayout.SOUTH);
    }

    private class NavItem extends JPanel {
        private String text;
        private boolean isHovered = false;
        private float alpha = 0f; // For smooth transitions if we add a timer later

        public NavItem(String text) {
            this.text = text;
            setPreferredSize(new Dimension(UIConstants.SIDEBAR_WIDTH - 30, 52));
            setMaximumSize(new Dimension(UIConstants.SIDEBAR_WIDTH - 30, 52));
            setCursor(new Cursor(Cursor.HAND_CURSOR));
            setOpaque(false);

            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) { isHovered = true; repaint(); }
                @Override
                public void mouseExited(MouseEvent e) { isHovered = false; repaint(); }
                @Override
                public void mousePressed(MouseEvent e) {
                    currentSelected = text;
                    onSelectionChanged.accept(text);
                    Sidebar.this.repaint();
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            boolean isSelected = text.equals(currentSelected);
            
            // Background
            if (isSelected) {
                g2.setColor(new Color(UIConstants.ACCENT.getRed(), UIConstants.ACCENT.getGreen(), UIConstants.ACCENT.getBlue(), 40));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                
                // Active Indicator
                g2.setColor(UIConstants.ACCENT);
                g2.fillRoundRect(0, 12, 4, getHeight() - 24, 2, 2);
            } else if (isHovered) {
                g2.setColor(new Color(255, 255, 255, 10));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
            }

            // Text
            g2.setFont(UIConstants.FONT_BOLD);
            g2.setColor(isSelected ? UIConstants.TEXT_PRIMARY : (isHovered ? UIConstants.TEXT_PRIMARY : UIConstants.TEXT_SECONDARY));
            FontMetrics fm = g2.getFontMetrics();
            int textY = (getHeight() + fm.getAscent()) / 2 - 2;
            g2.drawString(text.toUpperCase(), 50, textY);

            // Simple Icon Placeholder (Drawing shapes)
            drawIcon(g2, 15, (getHeight() - 20) / 2, isSelected);
        }

        private void drawIcon(Graphics2D g2, int x, int y, boolean active) {
            g2.setColor(active ? UIConstants.ACCENT : UIConstants.TEXT_SECONDARY);
            g2.setStroke(new BasicStroke(2f));
            
            // Draw different icons based on structure
            if (text.contains("Stack")) {
                g2.drawRect(x, y + 10, 16, 6);
                g2.drawRect(x, y + 2, 16, 6);
            } else if (text.contains("Queue")) {
                g2.drawRoundRect(x, y + 5, 18, 10, 4, 4);
                g2.drawLine(x + 5, y + 5, x + 5, y + 15);
            } else if (text.contains("Array")) {
                g2.drawRect(x, y, 6, 6); g2.drawRect(x + 8, y, 6, 6);
                g2.drawRect(x, y + 8, 6, 6); g2.drawRect(x + 8, y + 8, 6, 6);
            } else if (text.contains("Tree")) {
                g2.drawOval(x + 6, y, 6, 6);
                g2.drawLine(x + 9, y + 6, x + 4, y + 12);
                g2.drawLine(x + 9, y + 6, x + 14, y + 12);
            } else if (text.contains("Graph")) {
                g2.fillOval(x, y, 4, 4); g2.fillOval(x + 12, y + 10, 4, 4);
                g2.drawLine(x + 4, y + 2, x + 12, y + 10);
            } else {
                g2.drawArc(x, y, 16, 16, 0, 270);
            }
        }
    }

    private void styleFooterButton(JButton btn) {
        btn.setFont(UIConstants.FONT_BOLD.deriveFont(12f));
        btn.setBackground(UIConstants.CARD_BG);
        btn.setForeground(UIConstants.TEXT_SECONDARY);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createLineBorder(UIConstants.BORDER));
        btn.setPreferredSize(new Dimension(0, 48));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) { btn.setBackground(UIConstants.BORDER); btn.setForeground(UIConstants.TEXT_PRIMARY); }
            @Override
            public void mouseExited(MouseEvent e) { btn.setBackground(UIConstants.CARD_BG); btn.setForeground(UIConstants.TEXT_SECONDARY); }
        });
    }
}
