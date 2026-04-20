package structures;

import java.awt.*;
import java.util.*;
import java.util.List;
import ui.UIConstants;

public class GraphStructure extends DataStructure {
    class Node {
        int id;
        double normX, normY; // Normalized coordinates (0.0 to 1.0)
        int x, y; // Actual pixel coordinates (updated during draw)
        boolean visited = false;
        boolean active = false;

        public Node(int id, double normX, double normY) {
            this.id = id;
            this.normX = normX;
            this.normY = normY;
        }
    }

    class Edge {
        Node source, dest;
        boolean active = false;
        public Edge(Node s, Node d) { this.source = s; this.dest = d; }
    }

    private ArrayList<Node> nodes = new ArrayList<>();
    private ArrayList<Edge> edges = new ArrayList<>();
    private String message = "Graph Traversal";
    private int nextId = 0;

    public void addNode() {
        if (nodes.size() >= 12) return;
        Random r = new Random();
        nodes.add(new Node(nextId++, 0.2 + r.nextDouble() * 0.6, 0.2 + r.nextDouble() * 0.6));
        message = "Added Node " + (nextId-1);
    }

    public void addEdge() {
        if (nodes.size() < 2) return;
        Random r = new Random();
        Node n1 = nodes.get(r.nextInt(nodes.size()));
        Node n2 = nodes.get(r.nextInt(nodes.size()));
        if (n1 != n2) {
            edges.add(new Edge(n1, n2));
            message = "Added Edge " + n1.id + "-" + n2.id;
        }
    }

    public void bfs() {
        if (nodes.isEmpty()) return;
        new Thread(() -> {
            try {
                resetGraph();
                message = "🚀 RUNNING BFS TRAVERSAL...";
                Queue<Node> queue = new LinkedList<>();
                Node startNode = nodes.get(0);
                startNode.visited = true;
                queue.add(startNode);

                while (!queue.isEmpty()) {
                    Node current = queue.poll();
                    current.active = true;
                    message = "🔍 VISITING NODE " + current.id;
                    Thread.sleep(animationSpeed);
                    
                    for (Edge e : edges) {
                        Node neighbor = null;
                        if (e.source == current) neighbor = e.dest;
                        else if (e.dest == current) neighbor = e.source;

                        if (neighbor != null && !neighbor.visited) {
                            e.active = true;
                            neighbor.visited = true;
                            queue.add(neighbor);
                            Thread.sleep((long)(animationSpeed * 0.5));
                            e.active = false;
                        }
                    }
                    current.active = false;
                }
                message = "✅ BFS TRAVERSAL COMPLETE!";
            } catch (InterruptedException e) {}
        }).start();
    }

    public void dfs() {
        if (nodes.isEmpty()) return;
        new Thread(() -> {
            try {
                resetGraph();
                message = "🚀 RUNNING DFS TRAVERSAL...";
                dfsRec(nodes.get(0));
                message = "✅ DFS TRAVERSAL COMPLETE!";
            } catch (InterruptedException e) {}
        }).start();
    }

    private void dfsRec(Node current) throws InterruptedException {
        current.visited = true;
        current.active = true;
        message = "🔍 VISITING NODE " + current.id;
        Thread.sleep(animationSpeed);
        current.active = false;

        for (Edge e : edges) {
            Node neighbor = null;
            if (e.source == current) neighbor = e.dest;
            else if (e.dest == current) neighbor = e.source;

            if (neighbor != null && !neighbor.visited) {
                e.active = true;
                Thread.sleep((long)(animationSpeed * 0.5));
                e.active = false;
                dfsRec(neighbor);
            }
        }
    }

    private void resetGraph() {
        for (Node n : nodes) { n.visited = false; n.active = false; }
        for (Edge e : edges) { e.active = false; }
    }

    @Override public void remove() { 
        if(!nodes.isEmpty()) nodes.remove(nodes.size()-1); 
        message = "Removed last node";
    }

    @Override public void insert(int v) { addNode(); }

    @Override
    public void loadSampleData() {
        nodes.clear(); edges.clear(); nextId = 0;
        nodes.add(new Node(nextId++, 0.35, 0.4));
        nodes.add(new Node(nextId++, 0.65, 0.4));
        nodes.add(new Node(nextId++, 0.5, 0.7));
        nodes.add(new Node(nextId++, 0.5, 0.2));
        edges.add(new Edge(nodes.get(0), nodes.get(1)));
        edges.add(new Edge(nodes.get(1), nodes.get(2)));
        edges.add(new Edge(nodes.get(2), nodes.get(0)));
        edges.add(new Edge(nodes.get(0), nodes.get(3)));
        message = "✨ SAMPLE GRAPH LOADED!";
    }

    @Override
    public void draw(Graphics g, int panelW, int panelH) {
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Update positions
        for (Node n : nodes) {
            n.x = (int)(n.normX * panelW);
            n.y = (int)(n.normY * panelH);
        }

        // Draw Edges
        g2.setStroke(new BasicStroke(2, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        for (Edge e : edges) {
            g2.setColor(e.active ? UIConstants.ERROR : new Color(255, 255, 255, 30));
            g2.drawLine(e.source.x, e.source.y, e.dest.x, e.dest.y);
        }

        // Draw Nodes
        int r = 26;
        for (Node n : nodes) {
            Color baseColor = n.active ? UIConstants.ERROR : (n.visited ? UIConstants.SUCCESS : UIConstants.ACCENT);
            if (!n.active && !n.visited) baseColor = UIConstants.CARD_BG;

            // Glow
            g2.setColor(new Color(baseColor.getRed(), baseColor.getGreen(), baseColor.getBlue(), 40));
            g2.fillOval(n.x - r - 8, n.y - r - 8, (r + 8) * 2, (r + 8) * 2);

            g2.setColor(baseColor);
            g2.fillOval(n.x - r, n.y - r, r * 2, r * 2);
            
            g2.setColor(n.active ? UIConstants.ERROR.brighter() : UIConstants.BORDER);
            g2.drawOval(n.x - r, n.y - r, r * 2, r * 2);
            
            g2.setFont(UIConstants.FONT_BOLD.deriveFont(16f));
            String s = String.valueOf(n.id);
            FontMetrics fm = g2.getFontMetrics();
            g2.setColor(Color.WHITE);
            g2.drawString(s, n.x - fm.stringWidth(s)/2, n.y + fm.getAscent()/2 - 4);
        }

        g2.setFont(UIConstants.FONT_HEADER);
        g2.setColor(Color.WHITE);
        g2.drawString(message.toUpperCase(), 50, 80);
    }
}
