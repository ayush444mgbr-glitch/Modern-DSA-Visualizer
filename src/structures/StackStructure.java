package structures;

import java.awt.*;
import java.util.ArrayList;
import ui.UIConstants;

public class StackStructure extends DataStructure {
    private ArrayList<Integer> stack;
    private final int CAPACITY = 10;
    private String message = "Empty Stack";
    private final Color ACCENT_COLOR = new Color(0, 150, 136);
    private float animationOffset = 0;
    private boolean animating = false;
    private int animatingValue = -1;

    public StackStructure(){
        stack = new ArrayList<>();
    }

    public void push(int value) {
        new Thread(() -> {
            try {
                if (stack.size() >= CAPACITY) {
                    message = "❌ STACK OVERFLOW!";
                    return;
                }
                animatingValue = value;
                message = "✨ PUSHING " + value;
                animate(true);
                stack.add(value);
                message = "✅ PUSHED " + value;
            } catch (Exception e) {}
        }).start();
    }

    public void pop() {
        new Thread(() -> {
            try {
                if (stack.isEmpty()) {
                    message = "❌ STACK UNDERFLOW!";
                    return;
                }
                int val = stack.get(stack.size() - 1);
                animatingValue = val;
                message = "🔥 POPPING " + val;
                animate(false);
                stack.remove(stack.size() - 1);
                message = "✅ POPPED " + val;
            } catch (Exception e) {}
        }).start();
    }

    private void animate(boolean entering) {
        animating = true;
        int steps = 20;
        int sleepTime = Math.max(5, animationSpeed / steps);
        for (int i = 0; i <= steps; i++) {
            animationOffset = entering ? (1.0f - (float)i/steps) : ((float)i/steps);
            try { Thread.sleep(sleepTime); } catch (InterruptedException e) {}
        }
        animating = false;
    }

    public void clear() { 
        stack.clear(); 
        message = "✨ STACK CLEARED"; 
    }
    
    public void peek() { 
        if(stack.isEmpty()) {
            message = "👀 STACK IS EMPTY";
            return;
        }
        message = "👀 TOP IS " + stack.get(stack.size()-1);
    }

    @Override public void remove() { try { pop(); } catch(Exception e){} }

    @Override public void insert(int v) { try { push(v); } catch(Exception e){} }

    @Override
    public void loadSampleData() {
        stack.clear();
        stack.add(15);
        stack.add(35);
        stack.add(55);
        message = "✨ Sample Stack Loaded!";
    }

    @Override
    public void draw(Graphics g, int panelW, int panelH) {
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        int w = 180;
        int h = 60;
        int x = (panelW - w) / 2;
        int baseY = (int)(panelH * 0.85);

        // Container
        g2.setColor(new Color(255, 255, 255, 10));
        g2.setStroke(new BasicStroke(4, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2.drawRoundRect(x - 20, baseY - (CAPACITY * (h+12)) - 20, w + 40, CAPACITY * (h+12) + 40, 24, 24);

        for (int i = 0; i < stack.size(); i++) {
            int drawY = baseY - (i * (h + 12)) - h;
            boolean isTop = (i == stack.size() - 1);
            
            if (isTop && animating) {
                drawY -= (int)(animationOffset * 200);
            }
            
            drawElement(g2, x, drawY, w, h, stack.get(i), isTop);
        }

        g2.setFont(UIConstants.FONT_HEADER);
        g2.setColor(Color.WHITE);
        g2.drawString(message.toUpperCase(), 50, 80);
    }

    private void drawElement(Graphics2D g2, int x, int y, int w, int h, int val, boolean highlight) {
        Color baseColor = highlight ? UIConstants.ACCENT : new Color(255, 255, 255, 20);
        Color textColor = highlight ? Color.WHITE : UIConstants.TEXT_PRIMARY;
        
        // Glow/Shadow
        if (highlight) {
            g2.setColor(new Color(UIConstants.ACCENT.getRed(), UIConstants.ACCENT.getGreen(), UIConstants.ACCENT.getBlue(), 40));
            g2.fillRoundRect(x - 8, y - 8, w + 16, h + 16, 20, 20);
        }

        g2.setColor(baseColor);
        g2.fillRoundRect(x, y, w, h, 14, 14);
        
        g2.setColor(highlight ? UIConstants.ACCENT_BRIGHT : UIConstants.BORDER);
        g2.setStroke(new BasicStroke(1.5f));
        g2.drawRoundRect(x, y, w, h, 14, 14);
        
        g2.setColor(textColor);
        g2.setFont(UIConstants.FONT_BOLD.deriveFont(22f));
        String s = String.valueOf(val);
        FontMetrics fm = g2.getFontMetrics();
        g2.drawString(s, x + (w - fm.stringWidth(s))/2, y + (h + fm.getAscent())/2 - 4);
        
        if (highlight) {
            g2.setFont(UIConstants.FONT_SMALL.deriveFont(Font.BOLD));
            g2.setColor(UIConstants.ACCENT_BRIGHT);
            g2.drawString("TOP", x + w + 20, y + h/2 + 5);
        }
    }
}