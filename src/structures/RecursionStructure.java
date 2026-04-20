package structures;

import java.awt.*;
import java.util.ArrayList;

public class RecursionStructure extends DataStructure {
    class Call {
        int n;
        Integer result;
        float offset = 1.0f; // For entry animation
        public Call(int n) { this.n = n; }
    }
    
    private ArrayList<Call> callStack = new ArrayList<>();
    private String message = "Recursion: Factorial";
    private final Color ACCENT_COLOR = new Color(0, 150, 136);

    public void calculateFactorial(int n) {
        new Thread(() -> {
            callStack.clear();
            message = "Calculating " + n + "!";
            try {
                factorialRec(n);
                message = "✅ " + n + "! = " + getFinalResult();
            } catch (InterruptedException e) {}
        }).start();
    }
    
    private int factorialRec(int n) throws InterruptedException {
        Call c = new Call(n);
        callStack.add(c);
        animateEntry(c);
        
        if (n <= 1) {
            c.result = 1;
            Thread.sleep((long)(animationSpeed * 0.6));
            return 1;
        }
        
        int res = n * factorialRec(n - 1);
        c.result = res;
        Thread.sleep((long)(animationSpeed * 0.6));
        return res;
    }

    private void animateEntry(Call c) throws InterruptedException {
        int steps = 15;
        int sleepTime = Math.max(5, (int)(animationSpeed * 0.05));
        for (int i = 0; i <= steps; i++) {
            c.offset = 1.0f - (float)i/steps;
            Thread.sleep(sleepTime);
        }
    }

    private int getFinalResult() {
        if (callStack.isEmpty()) return 0;
        return callStack.get(0).result != null ? callStack.get(0).result : 0;
    }

    @Override public void remove() { callStack.clear(); }

    @Override public void insert(int v) { calculateFactorial(v); }

    @Override
    public void loadSampleData() {
        calculateFactorial(5);
        message = "✨ Sample Factorial(5) Loaded!";
    }

    @Override
    public void draw(Graphics g, int panelW, int panelH) {
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        int w = Math.min(350, panelW - 100);
        int h = 55;
        int x = (panelW - w) / 2;
        int baseY = (int)(panelH * 0.85);

        for (int i = 0; i < callStack.size(); i++) {
            Call c = callStack.get(i);
            int drawY = baseY - (i * (h + 12)) - h;
            
            drawY += (int)(c.offset * 100);

            drawFrame(g2, x, drawY, w, h, c, i == callStack.size() - 1);
        }

        g2.setFont(new Font("Segoe UI", Font.BOLD, 28));
        g2.setColor(Color.WHITE);
        g2.drawString(message, 50, 80);
    }

    private void drawFrame(Graphics2D g2, int x, int y, int w, int h, Call c, boolean isCurrent) {
        Color baseColor = isCurrent ? ACCENT_COLOR : new Color(255, 255, 255, 180);
        
        // Glow
        g2.setColor(new Color(baseColor.getRed(), baseColor.getGreen(), baseColor.getBlue(), 30));
        g2.fillRoundRect(x - 5, y - 5, w + 10, h + 10, 18, 18);

        GradientPaint gp = new GradientPaint(x, y, baseColor, x, y + h, baseColor.darker());
        g2.setPaint(gp);
        g2.fillRoundRect(x, y, w, h, 12, 12);
        
        g2.setColor(new Color(255, 255, 255, 80));
        g2.drawRoundRect(x, y, w, h, 12, 12);
        
        g2.setColor(Color.BLACK);
        g2.setFont(new Font("Inter", Font.BOLD, 18));
        String text = "factorial(" + c.n + ")";
        if (c.result != null) text += " ➜ " + c.result;
        
        FontMetrics fm = g2.getFontMetrics();
        g2.drawString(text, x + (w - fm.stringWidth(text))/2, y + (h + fm.getAscent())/2 - 5);
        
        if (isCurrent) {
            g2.setColor(new Color(255, 193, 7));
            g2.drawString("ACTIVE", x + w + 15, y + h/2 + 8);
        }
    }
}