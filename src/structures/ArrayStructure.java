package structures;

import java.awt.*;
import java.util.Random;

public class ArrayStructure extends DataStructure {
    private int[] array;
    private float[] visualX; // For smooth swapping
    private final int SIZE = 20;
    private int currentIndex = -1;
    private int compareIndex = -1;
    private String message = "Array Operations Visualization";
    
    private final Color ACCENT_COLOR = new Color(0, 150, 136);
    private final Color COMPARE_COLOR = new Color(33, 150, 243);
    private final Color SWAP_COLOR = new Color(244, 67, 54);

    public ArrayStructure() {
        array = new int[SIZE];
        visualX = new float[SIZE];
        randomize();
    }
    
    public void randomize() {
        Random rand = new Random();
        for(int i = 0; i < SIZE; i++) {
            array[i] = rand.nextInt(350) + 50;
            visualX[i] = i;
        }
        message = "✨ Array Randomized";
        resetIndices();
    }

    private void resetIndices() {
        currentIndex = -1;
        compareIndex = -1;
    }
    
    public void bubbleSort() {
        new Thread(() -> {
            try {
                for (int i = 0; i < SIZE - 1; i++) {
                    for (int j = 0; j < SIZE - i - 1; j++) {
                        currentIndex = j;
                        compareIndex = j + 1;
                        if (array[j] > array[j + 1]) {
                            animateSwap(j, j + 1);
                        }
                        Thread.sleep((long)(animationSpeed * 0.1));
                    }
                }
                message = "✅ BUBBLE SORT COMPLETE!";
                resetIndices();
            } catch (InterruptedException e) {}
        }).start();
    }

    private void animateSwap(int i, int j) throws InterruptedException {
        int steps = 15;
        float startI = i;
        float startJ = j;
        int sleepTime = Math.max(5, (int)(animationSpeed * 0.05));
        
        for (int s = 0; s <= steps; s++) {
            float t = (float) s / steps;
            visualX[i] = startI + (startJ - startI) * t;
            visualX[j] = startJ + (startI - startJ) * t;
            Thread.sleep(sleepTime);
        }
        
        // Finalize
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
        visualX[i] = i;
        visualX[j] = j;
    }

    public void selectionSort() {
        new Thread(() -> {
            try {
                for (int i = 0; i < SIZE - 1; i++) {
                    int minIdx = i;
                    currentIndex = i;
                    for (int j = i + 1; j < SIZE; j++) {
                        compareIndex = j;
                        if (array[j] < array[minIdx]) minIdx = j;
                        Thread.sleep((long)(animationSpeed * 0.05));
                    }
                    if (minIdx != i) animateSwap(i, minIdx);
                }
                message = "✅ SELECTION SORT COMPLETE!";
                resetIndices();
            } catch (InterruptedException e) {}
        }).start();
    }

    public void insertionSort() {
        new Thread(() -> {
            try {
                for (int i = 1; i < SIZE; i++) {
                    int key = array[i];
                    int j = i - 1;
                    currentIndex = i;
                    while (j >= 0 && array[j] > key) {
                        compareIndex = j;
                        // For insertion sort, we slide elements
                        animateSwap(j, j + 1);
                        j = j - 1;
                        Thread.sleep((long)(animationSpeed * 0.05));
                    }
                    array[j + 1] = key;
                }
                message = "✅ INSERTION SORT COMPLETE!";
                resetIndices();
            } catch (InterruptedException e) {}
        }).start();
    }

    public void quickSort() {
        new Thread(() -> {
            try {
                message = "🚀 RUNNING QUICK SORT...";
                quickSortRec(0, SIZE - 1);
                message = "✅ QUICK SORT COMPLETE!";
                resetIndices();
            } catch (InterruptedException e) {}
        }).start();
    }

    private void quickSortRec(int low, int high) throws InterruptedException {
        if (low < high) {
            int pi = partition(low, high);
            quickSortRec(low, pi - 1);
            quickSortRec(pi + 1, high);
        }
    }

    private int partition(int low, int high) throws InterruptedException {
        int pivot = array[high];
        currentIndex = high;
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            compareIndex = j;
            Thread.sleep((long)(animationSpeed * 0.1));
            if (array[j] < pivot) {
                i++;
                animateSwap(i, j);
            }
        }
        animateSwap(i + 1, high);
        return i + 1;
    }

    public void mergeSort() {
        new Thread(() -> {
            try {
                message = "🚀 RUNNING MERGE SORT...";
                mergeSortRec(0, SIZE - 1);
                message = "✅ MERGE SORT COMPLETE!";
                resetIndices();
            } catch (InterruptedException e) {}
        }).start();
    }

    private void mergeSortRec(int l, int r) throws InterruptedException {
        if (l < r) {
            int m = l + (r - l) / 2;
            mergeSortRec(l, m);
            mergeSortRec(m + 1, r);
            merge(l, m, r);
        }
    }

    private void merge(int l, int m, int r) throws InterruptedException {
        int n1 = m - l + 1;
        int n2 = r - m;
        int L[] = new int[n1];
        int R[] = new int[n2];
        for (int i = 0; i < n1; ++i) L[i] = array[l + i];
        for (int j = 0; j < n2; ++j) R[j] = array[m + 1 + j];

        int i = 0, j = 0;
        int k = l;
        while (i < n1 && j < n2) {
            currentIndex = k;
            compareIndex = l + i; // Visualizing comparison
            Thread.sleep((long)(animationSpeed * 0.1));
            if (L[i] <= R[j]) {
                array[k] = L[i];
                i++;
            } else {
                array[k] = R[j];
                j++;
            }
            k++;
        }
        while (i < n1) {
            array[k] = L[i];
            i++; k++;
            Thread.sleep((long)(animationSpeed * 0.1));
        }
        while (j < n2) {
            array[k] = R[j];
            j++; k++;
            Thread.sleep((long)(animationSpeed * 0.1));
        }
    }

    @Override
    public void remove(){ randomize(); }

    @Override
    public void insert(int value){ randomize(); }

    @Override
    public void loadSampleData() {
        array = new int[]{150, 280, 110, 390, 200, 450, 310, 90, 240, 360, 180, 420, 260, 130, 330, 480, 220, 350, 170, 400};
        visualX = new float[SIZE];
        for(int i = 0; i < SIZE; i++) visualX[i] = i;
        message = "✨ Sample Array Loaded!";
    }

    @Override
    public void draw(Graphics g, int panelW, int panelH) {
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        int totalBars = SIZE;
        int gap = Math.max(2, panelW / (totalBars * 4)); 
        int width = (panelW - (totalBars + 1) * gap) / totalBars;
        width = Math.min(width, 60); 
        
        int totalWidth = totalBars * width + (totalBars - 1) * gap;
        int startX = (panelW - totalWidth) / 2;
        int bottomY = (int)(panelH * 0.85);

        for (int i = 0; i < SIZE; i++) {
            int height = array[i];
            float x = startX + visualX[i] * (width + gap);
            
            Color baseColor = ACCENT_COLOR;
            if (i == currentIndex) baseColor = SWAP_COLOR;
            else if (i == compareIndex) baseColor = COMPARE_COLOR;

            // Soft Outer Glow
            g2.setColor(new Color(baseColor.getRed(), baseColor.getGreen(), baseColor.getBlue(), 40));
            g2.fillRoundRect((int)x - 4, bottomY - height - 4, width + 8, height + 8, 16, 16);

            // Bar Gradient
            GradientPaint gp = new GradientPaint(x, bottomY - height, baseColor, x, bottomY, baseColor.darker());
            g2.setPaint(gp);
            g2.fillRoundRect((int)x, bottomY - height, width, height, 12, 12);
            
            // Highlight Glass Effect
            g2.setColor(new Color(255, 255, 255, 40));
            g2.fillRoundRect((int)x + width/4, bottomY - height + 5, width / 2, height - 10, 8, 8);

            // Value Label
            g2.setColor(Color.WHITE);
            g2.setFont(new Font("Segoe UI", Font.BOLD, Math.max(10, width/3)));
            String s = String.valueOf(height);
            FontMetrics fm = g2.getFontMetrics();
            g2.drawString(s, (int)x + (width - fm.stringWidth(s))/2, bottomY - height - 15);
        }

        g2.setFont(new Font("Segoe UI", Font.BOLD, 28));
        g2.setColor(Color.WHITE);
        g2.drawString(message, 50, 80);
    }
}