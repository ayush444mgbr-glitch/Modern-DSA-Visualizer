package ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import structures.*;

public class MainFrame extends JFrame {

    private VisualizerPanel visualizerPanel;
    private DataStructure currentStructure;
    private JPanel controlsPanel;
    private Sidebar sidebar;
    private JLabel statusLabel;
    private JSlider speedSlider;
    private JSplitPane splitPane;

    public MainFrame() {
        setupFrame();
        initComponents();
        layoutComponents();
        setStructure("Stack");
        setVisible(true);
    }

    private void setupFrame() {
        setTitle("Modern DSA Visualizer Pro v2.6");
        setSize(1400, 950);
        setMinimumSize(new Dimension(1000, 700));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBackground(UIConstants.BACKGROUND);
    }

    private void initComponents() {
        visualizerPanel = new VisualizerPanel();
        sidebar = new Sidebar(this::setStructure);
        
        statusLabel = new JLabel(" Ready to visualize...");
        statusLabel.setForeground(UIConstants.TEXT_SECONDARY);
        statusLabel.setFont(UIConstants.FONT_SMALL);
        
        controlsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        controlsPanel.setOpaque(false);
        
        speedSlider = new JSlider(0, 1000, 500);
        speedSlider.setBackground(UIConstants.SIDEBAR_BG);
        speedSlider.setPreferredSize(new Dimension(150, 25));
        speedSlider.setUI(new CustomSliderUI(speedSlider));
    }

    private void layoutComponents() {
        setLayout(new BorderLayout());

        // Bottom Panel
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(UIConstants.SIDEBAR_BG);
        bottomPanel.setPreferredSize(new Dimension(0, UIConstants.BOTTOM_PANEL_HEIGHT));
        bottomPanel.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, UIConstants.BORDER));

        JPanel statusContainer = new JPanel(new FlowLayout(FlowLayout.LEFT, 25, 10));
        statusContainer.setOpaque(false);
        statusContainer.add(statusLabel);
        bottomPanel.add(statusContainer, BorderLayout.NORTH);

        bottomPanel.add(controlsPanel, BorderLayout.CENTER);

        JPanel rightControls = new JPanel(new FlowLayout(FlowLayout.RIGHT, 25, 20));
        rightControls.setOpaque(false);
        
        JLabel speedLbl = new JLabel("ANIMATION SPEED");
        speedLbl.setFont(UIConstants.FONT_BOLD);
        speedLbl.setForeground(UIConstants.TEXT_SECONDARY);
        
        rightControls.add(speedLbl);
        rightControls.add(speedSlider);
        
        JButton sampleBtn = createStyledButton("LOAD SAMPLE", UIConstants.INFO);
        sampleBtn.addActionListener(e -> {
            if (currentStructure != null) currentStructure.loadSampleData();
        });
        rightControls.add(sampleBtn);
        
        bottomPanel.add(rightControls, BorderLayout.EAST);

        // Main Split
        splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, sidebar, visualizerPanel);
        splitPane.setDividerLocation(UIConstants.SIDEBAR_WIDTH);
        splitPane.setDividerSize(1);
        splitPane.setBorder(null);
        splitPane.setBackground(UIConstants.BACKGROUND);

        add(splitPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    public void updateStatus(String msg) {
        statusLabel.setText(" STATUS: " + msg.toUpperCase());
    }

    private void setStructure(String type) {
        controlsPanel.removeAll();
        updateStatus("Active: " + type);
        
        if (type.equals("Stack")) {
            StackStructure stack = new StackStructure();
            currentStructure = stack;
            
            JTextField input = createStyledTextField();
            JButton pushBtn = createStyledButton("PUSH", UIConstants.ACCENT);
            JButton popBtn = createStyledButton("POP", UIConstants.ERROR);
            JButton peekBtn = createStyledButton("PEEK", UIConstants.INFO);
            JButton clearBtn = createStyledButton("CLEAR", UIConstants.TEXT_SECONDARY);
            
            addControl(new JLabel("VALUE: ") {{ setForeground(UIConstants.TEXT_SECONDARY); setFont(UIConstants.FONT_BOLD); }});
            addControl(input);
            addControl(pushBtn);
            addControl(popBtn);
            addControl(peekBtn);
            addControl(clearBtn);
            
            pushBtn.addActionListener(e -> {
                try { stack.push(Integer.parseInt(input.getText())); input.setText(""); } catch(Exception ex) { showError("Enter a valid integer"); }
            });
            popBtn.addActionListener(e -> { try { stack.pop(); } catch(Exception ex) {} });
            peekBtn.addActionListener(e -> { try { stack.peek(); } catch(Exception ex) {} });
            clearBtn.addActionListener(e -> stack.clear());
            
        } else if (type.startsWith("Array")) {
            ArrayStructure array = new ArrayStructure();
            currentStructure = array;
            
            ((JButton)addControl(createStyledButton("RANDOMIZE", UIConstants.TEXT_SECONDARY))).addActionListener(e -> array.randomize());
            ((JButton)addControl(createStyledButton("BUBBLE", UIConstants.ACCENT))).addActionListener(e -> array.bubbleSort());
            ((JButton)addControl(createStyledButton("SELECTION", UIConstants.INFO))).addActionListener(e -> array.selectionSort());
            ((JButton)addControl(createStyledButton("QUICK", UIConstants.ERROR))).addActionListener(e -> array.quickSort());
            ((JButton)addControl(createStyledButton("MERGE", UIConstants.SUCCESS))).addActionListener(e -> array.mergeSort());
            
        } else if (type.startsWith("Binary Search Tree")) {
            BSTStructure bst = new BSTStructure();
            currentStructure = bst;
            
            JTextField input = createStyledTextField();
            addControl(new JLabel("VALUE: ") {{ setForeground(UIConstants.TEXT_SECONDARY); setFont(UIConstants.FONT_BOLD); }});
            addControl(input);
            ((JButton)addControl(createStyledButton("INSERT", UIConstants.ACCENT))).addActionListener(e -> {
                try { bst.insert(Integer.parseInt(input.getText())); input.setText(""); } catch(Exception ex) {}
            });
            ((JButton)addControl(createStyledButton("SEARCH", UIConstants.INFO))).addActionListener(e -> {
                try { bst.search(Integer.parseInt(input.getText())); } catch(Exception ex) {}
            });
            ((JButton)addControl(createStyledButton("DELETE", UIConstants.ERROR))).addActionListener(e -> {
                try { bst.delete(Integer.parseInt(input.getText())); } catch(Exception ex) {}
            });
            
        } else if (type.equals("Graph")) {
            GraphStructure graph = new GraphStructure();
            currentStructure = graph;
            
            ((JButton)addControl(createStyledButton("ADD NODE", UIConstants.ACCENT))).addActionListener(e -> graph.addNode());
            ((JButton)addControl(createStyledButton("ADD EDGE", UIConstants.INFO))).addActionListener(e -> graph.addEdge());
            ((JButton)addControl(createStyledButton("RUN BFS", UIConstants.SUCCESS))).addActionListener(e -> graph.bfs());
            ((JButton)addControl(createStyledButton("RUN DFS", UIConstants.WARNING))).addActionListener(e -> graph.dfs());
            
        } else if (type.startsWith("Recursion")) {
            RecursionStructure rec = new RecursionStructure();
            currentStructure = rec;
            
            JTextField input = createStyledTextField();
            addControl(new JLabel("N (1-10): ") {{ setForeground(UIConstants.TEXT_SECONDARY); setFont(UIConstants.FONT_BOLD); }});
            addControl(input);
            ((JButton)addControl(createStyledButton("CALCULATE", UIConstants.ACCENT))).addActionListener(e -> {
                try { rec.calculateFactorial(Integer.parseInt(input.getText())); input.setText(""); } catch(Exception ex) {}
            });
            
        } else if (type.equals("Queue")) {
            QueueStructure queue = new QueueStructure();
            currentStructure = queue;
            
            JTextField input = createStyledTextField();
            addControl(new JLabel("VALUE: ") {{ setForeground(UIConstants.TEXT_SECONDARY); setFont(UIConstants.FONT_BOLD); }});
            addControl(input);
            ((JButton)addControl(createStyledButton("ENQUEUE", UIConstants.ACCENT))).addActionListener(e -> {
                try { 
                    int val = Integer.parseInt(input.getText());
                    queue.enqueue(val); 
                    input.setText(""); 
                } catch(NumberFormatException ex) {
                    showError("Enter a valid integer");
                }
            });
            ((JButton)addControl(createStyledButton("DEQUEUE", UIConstants.ERROR))).addActionListener(e -> queue.dequeue());
            ((JButton)addControl(createStyledButton("PEEK", UIConstants.INFO))).addActionListener(e -> queue.peek());
        }
        
        currentStructure.loadSampleData();
        currentStructure.setAnimationSpeed(1000 - speedSlider.getValue());
        visualizerPanel.setStructure(currentStructure);
        controlsPanel.revalidate();
        controlsPanel.repaint();
    }

    private Component addControl(Component c) {
        controlsPanel.add(c);
        return c;
    }

    private JButton createStyledButton(String text, Color baseColor) {
        return new StyledButton(text, baseColor);
    }

    private static class StyledButton extends JButton {
        private final Color baseColor;
        private boolean hovered = false;

        public StyledButton(String text, Color baseColor) {
            super(text.toUpperCase());
            this.baseColor = baseColor;
            setFont(UIConstants.FONT_BOLD.deriveFont(12f));
            setForeground(Color.WHITE);
            setFocusPainted(false);
            setBorder(BorderFactory.createEmptyBorder(12, 24, 12, 24));
            setCursor(new Cursor(Cursor.HAND_CURSOR));
            setContentAreaFilled(false);
            setOpaque(false);

            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) { hovered = true; repaint(); }
                @Override
                public void mouseExited(MouseEvent e) { hovered = false; repaint(); }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            
            g2.setColor(hovered ? baseColor.brighter() : baseColor);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
            
            super.paintComponent(g);
        }
    }

    private JTextField createStyledTextField() {
        JTextField field = new JTextField(6) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(UIConstants.CARD_BG);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                super.paintComponent(g);
            }
        };
        field.setOpaque(false);
        field.setFont(UIConstants.FONT_MONO);
        field.setForeground(UIConstants.TEXT_PRIMARY);
        field.setCaretColor(UIConstants.TEXT_PRIMARY);
        field.setBorder(BorderFactory.createCompoundBorder(
            new RoundedBorder(UIConstants.BORDER, 10),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        return field;
    }

    // Helper class for rounded borders
    private static class RoundedBorder extends javax.swing.border.AbstractBorder {
        private final Color color;
        private final int radius;
        public RoundedBorder(Color color, int radius) { this.color = color; this.radius = radius; }
        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(color);
            g2.drawRoundRect(x, y, width - 1, height - 1, radius, radius);
        }
    }

    private void showError(String msg) {
        UIManager.put("OptionPane.background", UIConstants.SIDEBAR_BG);
        UIManager.put("Panel.background", UIConstants.SIDEBAR_BG);
        UIManager.put("OptionPane.messageForeground", UIConstants.TEXT_PRIMARY);
        JOptionPane.showMessageDialog(this, msg, "Error", JOptionPane.ERROR_MESSAGE);
    }

    private static class CustomSliderUI extends javax.swing.plaf.basic.BasicSliderUI {
        public CustomSliderUI(JSlider b) { super(b); }
        @Override
        public void paintThumb(Graphics g) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(UIConstants.ACCENT);
            g2.fillOval(thumbRect.x, thumbRect.y + 2, 16, 16);
            g2.setColor(Color.WHITE);
            g2.setStroke(new BasicStroke(2f));
            g2.drawOval(thumbRect.x, thumbRect.y + 2, 16, 16);
        }
        @Override
        public void paintTrack(Graphics g) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(UIConstants.BORDER);
            g2.fillRoundRect(trackRect.x, trackRect.y + trackRect.height/2 - 2, trackRect.width, 4, 4, 4);
            
            // Painted progress
            int thumbPos = thumbRect.x + thumbRect.width/2;
            g2.setColor(UIConstants.ACCENT);
            g2.fillRoundRect(trackRect.x, trackRect.y + trackRect.height/2 - 2, thumbPos - trackRect.x, 4, 4, 4);
        }
    }
}
