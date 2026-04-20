package structures;

import java.awt.*;
import java.util.ArrayList;
import ui.UIConstants;

public class QueueStructure extends DataStructure {
    private ArrayList<Integer> queue;
    private final int CAPACITY = 10;
    private String message = "Ready to Enqueue";
    private float animationOffset = 0;
    private boolean animating = false;

    public QueueStructure() {
        queue = new ArrayList<>();
    }

    public void enqueue(int value) {
        new Thread(() -> {
            try {
                if (queue.size() >= CAPACITY) {
                    message = "❌ QUEUE OVERFLOW!";
                    return;
                }
                message = "📥 ENQUEUING " + value;
                animate();
                queue.add(value);
                message = "✅ ENQUEUED " + value;
            } catch (Exception e) {}
        }).start();
    }

    public void dequeue() {
        new Thread(() -> {
            try {
                if (queue.isEmpty()) {
                    message = "❌ QUEUE UNDERFLOW!";
                    return;
                }
                int val = queue.get(0);
                message = "📤 DEQUEUING " + val;
                animate();
                queue.remove(0);
                message = "✅ DEQUEUED " + val;
            } catch (Exception e) {}
        }).start();
    }

    private void animate() {
        animating = true;
        int steps = 20;
        int sleepTime = Math.max(5, animationSpeed / steps);
        for (int i = 0; i <= steps; i++) {
            animationOffset = (1.0f - (float)i/steps);
            try { Thread.sleep(sleepTime); } catch (InterruptedException e) {}
        }
        animating = false;
    }

    public void clear() { 
        queue.clear(); 
        message = "✨ QUEUE CLEARED"; 
    }
    
    public void peek() {
        if(queue.isEmpty()) {
            message = "👀 QUEUE IS EMPTY";
            return;
        }
        message = "👀 FRONT IS " + queue.get(0);
    }

    @Override public void remove() { try { dequeue(); } catch(Exception e){} }

    @Override public void insert(int v) { try { enqueue(v); } catch(Exception e){} }

    @Override
    public void loadSampleData() {
        queue.clear();
        queue.add(10);
        queue.add(20);
        queue.add(30);
        queue.add(40);
        message = "✨ Sample Queue Loaded!";
    }

    @Override
    public void draw(Graphics g, int panelW, int panelH) {
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        int w = 110;
        int h = 110;
        int spacing = 18;
        int totalWidth = (queue.size()) * (w + spacing);
        int startX = (panelW - totalWidth) / 2;
        int y = (panelH - h) / 2;

        // Container
        g2.setColor(new Color(255, 255, 255, 10));
        g2.setStroke(new BasicStroke(4));
        int containerWidth = Math.max(totalWidth + 40, 400);
        g2.drawRoundRect((panelW - containerWidth)/2, y - 25, containerWidth, h + 50, 24, 24);

        for (int i = 0; i < queue.size(); i++) {
            int drawX = startX + i * (w + spacing);
            drawElement(g2, drawX, y, w, h, queue.get(i), i == 0, i == queue.size()-1);
        }

        g2.setFont(UIConstants.FONT_HEADER);
        g2.setColor(Color.WHITE);
        g2.drawString(message.toUpperCase(), 50, 80);
    }

    private void drawElement(Graphics2D g2, int x, int y, int w, int h, int val, boolean isFront, boolean isRear) {
        Color baseColor = isFront ? UIConstants.ACCENT : (isRear ? UIConstants.INFO : UIConstants.CARD_BG);
        Color textColor = isFront || isRear ? Color.WHITE : UIConstants.TEXT_PRIMARY;
        
        // Glow for front/rear
        if (isFront || isRear) {
            Color glowColor = isFront ? UIConstants.ACCENT : UIConstants.INFO;
            g2.setColor(new Color(glowColor.getRed(), glowColor.getGreen(), glowColor.getBlue(), 40));
            g2.fillRoundRect(x - 8, y - 8, w + 16, h + 16, 22, 22);
        }

        g2.setColor(baseColor);
        g2.fillRoundRect(x, y, w, h, 18, 18);
        
        g2.setColor(isFront || isRear ? baseColor.brighter() : UIConstants.BORDER);
        g2.setStroke(new BasicStroke(1.5f));
        g2.drawRoundRect(x, y, w, h, 18, 18);
        
        g2.setColor(textColor);
        g2.setFont(UIConstants.FONT_BOLD.deriveFont(26f));
        String s = String.valueOf(val);
        FontMetrics fm = g2.getFontMetrics();
        g2.drawString(s, x + (w - fm.stringWidth(s))/2, y + (h + fm.getAscent())/2 - 4);
        
        g2.setFont(UIConstants.FONT_SMALL.deriveFont(Font.BOLD));
        if (isFront) {
            g2.setColor(UIConstants.ACCENT_BRIGHT);
            g2.drawString("FRONT", x + 5, y - 15);
        }
        if (isRear) {
            g2.setColor(UIConstants.INFO);
            g2.drawString("REAR", x + 5, y + h + 25);
        }
    }
}
