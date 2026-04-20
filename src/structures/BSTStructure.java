package structures;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import ui.UIConstants;

public class BSTStructure extends DataStructure {
    class Node {
        int value;
        Node left, right;
        int x, y;
        boolean active = false;

        public Node(int item) { value = item; }
    }

    private Node root;
    private String message = "Binary Search Tree";

    public BSTStructure() { root = null; }

    @Override
    public void insert(int value) {
        new Thread(() -> {
            try {
                message = "🔍 FINDING POSITION FOR " + value + "...";
                root = insertRec(root, value);
                message = "✅ INSERTED " + value;
                Thread.sleep(animationSpeed);
            } catch (InterruptedException e) {}
        }).start();
    }

    private Node insertRec(Node root, int value) throws InterruptedException {
        if (root == null) return new Node(value);

        root.active = true;
        Thread.sleep((long)(animationSpeed * 0.6));
        root.active = false;

        if (value < root.value) root.left = insertRec(root.left, value);
        else if (value > root.value) root.right = insertRec(root.right, value);

        return root;
    }

    public void search(int value) {
        new Thread(() -> {
            try {
                message = "🔍 SEARCHING " + value + "...";
                searchRec(root, value);
            } catch (InterruptedException e) {}
        }).start();
    }

    private void searchRec(Node root, int value) throws InterruptedException {
        if (root == null) { message = "❌ NOT FOUND"; return; }
        root.active = true;
        Thread.sleep((long)(animationSpeed * 0.6));
        root.active = false;

        if (root.value == value) { message = "✨ FOUND " + value; return; }
        if (value < root.value) searchRec(root.left, value);
        else searchRec(root.right, value);
    }

    public void delete(int value) {
        new Thread(() -> {
            try {
                message = "🔍 SEARCHING " + value + " TO DELETE...";
                root = deleteRec(root, value);
                message = "✅ DELETED " + value;
            } catch (InterruptedException e) {}
        }).start();
    }

    private Node deleteRec(Node root, int value) throws InterruptedException {
        if (root == null) {
            message = "❌ " + value + " NOT FOUND";
            return null;
        }

        root.active = true;
        Thread.sleep((long)(animationSpeed * 0.6));
        root.active = false;

        if (value < root.value) {
            root.left = deleteRec(root.left, value);
        } else if (value > root.value) {
            root.right = deleteRec(root.right, value);
        } else {
            // Node found
            message = "✨ FOUND " + value + "! RE-LINKING...";
            if (root.left == null) return root.right;
            if (root.right == null) return root.left;

            // Node with two children: Get inorder successor
            int minVal = minValue(root.right);
            root.value = minVal;
            message = "🔄 REPLACING WITH SUCCESSOR " + minVal;
            root.right = deleteRec(root.right, root.value);
        }
        return root;
    }

    private int minValue(Node root) {
        int minv = root.value;
        while (root.left != null) {
            minv = root.left.value;
            root = root.left;
        }
        return minv;
    }

    @Override public void remove() { root = null; }

    @Override
    public void loadSampleData() {
        root = new Node(50);
        root.left = new Node(30);
        root.right = new Node(70);
        root.left.left = new Node(20);
        root.left.right = new Node(40);
        root.right.left = new Node(60);
        root.right.right = new Node(80);
        message = "✨ SAMPLE BST LOADED!";
    }

    @Override
    public void draw(Graphics g, int panelW, int panelH) {
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        int centerX = panelW / 2;
        int startY = 150;

        if (root != null) {
            updatePositions(root, centerX, startY, panelW / 4);
            drawNode(g2, root);
        }
        g2.setFont(UIConstants.FONT_HEADER);
        g2.setColor(Color.WHITE);
        g2.drawString(message.toUpperCase(), 50, 80);
    }

    private void updatePositions(Node n, int x, int y, int offset) {
        if (n == null) return;
        n.x = x; n.y = y;
        int nextOffset = Math.max(offset, 40);
        updatePositions(n.left, x - nextOffset, y + 100, nextOffset / 2);
        updatePositions(n.right, x + nextOffset, y + 100, nextOffset / 2);
    }

    private void drawNode(Graphics2D g2, Node n) {
        int r = 28;
        
        if (n.left != null) {
            g2.setStroke(new BasicStroke(2, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g2.setColor(new Color(255, 255, 255, 30));
            g2.drawLine(n.x, n.y, n.left.x, n.left.y);
            drawNode(g2, n.left);
        }
        if (n.right != null) {
            g2.setStroke(new BasicStroke(2, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g2.setColor(new Color(255, 255, 255, 30));
            g2.drawLine(n.x, n.y, n.right.x, n.right.y);
            drawNode(g2, n.right);
        }

        Color baseColor = n.active ? UIConstants.ERROR : UIConstants.ACCENT;
        if (!n.active && n != root) baseColor = UIConstants.CARD_BG;
        if (n == root && !n.active) baseColor = UIConstants.ACCENT;

        // Outer Glow
        g2.setColor(new Color(baseColor.getRed(), baseColor.getGreen(), baseColor.getBlue(), 40));
        g2.fillOval(n.x - r - 8, n.y - r - 8, (r + 8) * 2, (r + 8) * 2);

        // Node Circle
        g2.setColor(baseColor);
        g2.fillOval(n.x - r, n.y - r, r * 2, r * 2);
        
        g2.setColor(n.active ? UIConstants.ERROR.brighter() : (n == root ? UIConstants.ACCENT_BRIGHT : UIConstants.BORDER));
        g2.setStroke(new BasicStroke(2f));
        g2.drawOval(n.x - r, n.y - r, r * 2, r * 2);
        
        g2.setFont(UIConstants.FONT_BOLD.deriveFont(18f));
        String s = String.valueOf(n.value);
        FontMetrics fm = g2.getFontMetrics();
        g2.setColor(Color.WHITE);
        g2.drawString(s, n.x - fm.stringWidth(s)/2, n.y + fm.getAscent()/2 - 4);
    }
}
