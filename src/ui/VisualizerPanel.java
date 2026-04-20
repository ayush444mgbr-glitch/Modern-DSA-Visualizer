package ui;

import javax.swing.*;
import structures.DataStructure;
import java.awt.*;
import java.awt.geom.Point2D;

public class VisualizerPanel extends JPanel {
    private DataStructure structure;
    private Timer timer;
    private float gridAlpha = 0.05f;

    public VisualizerPanel(){
        setBackground(new Color(18, 18, 18));
        // High-frequency timer for smooth animations (60 FPS)
        timer = new Timer(16, e -> repaint());
        timer.start();
    }

    public void setStructure(DataStructure structure){
        this.structure = structure;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        // Deep Space Radial Gradient
        float[] fractions = {0.0f, 1.0f};
        Color[] colors = {new Color(30, 41, 59), UIConstants.BACKGROUND};
        RadialGradientPaint rgp = new RadialGradientPaint(
            new Point2D.Float(getWidth()/2, getHeight()/2),
            Math.max(getWidth(), getHeight()),
            fractions, colors
        );
        g2d.setPaint(rgp);
        g2d.fillRect(0, 0, getWidth(), getHeight());

        drawModernGrid(g2d);

        if(structure != null){
            structure.draw(g2d, getWidth(), getHeight());
        } else {
            drawEmptyState(g2d);
        }
    }

    private void drawEmptyState(Graphics2D g2d) {
        g2d.setColor(UIConstants.TEXT_PRIMARY);
        g2d.setFont(UIConstants.FONT_HEADER.deriveFont(42f));
        String msg = "DSA VISUALIZER PRO";
        
        FontMetrics fm = g2d.getFontMetrics();
        int x = (getWidth() - fm.stringWidth(msg)) / 2;
        int y = getHeight() / 2 - 20;
        
        // Glow effect for title
        g2d.setColor(new Color(UIConstants.ACCENT.getRed(), UIConstants.ACCENT.getGreen(), UIConstants.ACCENT.getBlue(), 30));
        g2d.drawString(msg, x - 2, y + 2);
        g2d.setColor(UIConstants.TEXT_PRIMARY);
        g2d.drawString(msg, x, y);
        
        g2d.setFont(UIConstants.FONT_MAIN.deriveFont(18f));
        g2d.setColor(UIConstants.TEXT_SECONDARY);
        String subMsg = "SELECT A DATA STRUCTURE TO BEGIN EXPLORING";
        fm = g2d.getFontMetrics();
        x = (getWidth() - fm.stringWidth(subMsg)) / 2;
        g2d.drawString(subMsg, x, y + 60);
        
        // Abstract geometric decoration
        g2d.setStroke(new BasicStroke(1.5f));
        g2d.setColor(new Color(UIConstants.ACCENT.getRed(), UIConstants.ACCENT.getGreen(), UIConstants.ACCENT.getBlue(), 20));
        for (int i = 0; i < 3; i++) {
            int size = 400 + i * 60;
            g2d.drawOval(getWidth()/2 - size/2, getHeight()/2 - size/2, size, size);
        }
    }

    private void drawModernGrid(Graphics2D g2d) {
        int size = 80;
        g2d.setStroke(new BasicStroke(1));
        
        for (int i = 0; i < getWidth(); i += size) {
            g2d.setColor(new Color(255, 255, 255, 5));
            g2d.drawLine(i, 0, i, getHeight());
        }
        for (int i = 0; i < getHeight(); i += size) {
            g2d.setColor(new Color(255, 255, 255, 5));
            g2d.drawLine(0, i, getWidth(), i);
        }
    }
}