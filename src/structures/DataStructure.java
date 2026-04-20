package structures;

import java.awt.Graphics;

public abstract class DataStructure {

    protected int animationSpeed = 500;

    public void setAnimationSpeed(int speed) {
        this.animationSpeed = speed;
    }

    public abstract void insert(int value);
    public abstract void remove();
    
    /**
     * Draw the data structure
     * @param g The graphics context
     * @param width The width of the visualization area
     * @param height The height of the visualization area
     */
    public abstract void draw(Graphics g, int width, int height);
    
    // Load sample data for initial visualization
    public abstract void loadSampleData();

}
