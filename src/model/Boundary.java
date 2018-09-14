package src.model;

import java.awt.Dimension;

public class Boundary {
    private Dimension sizeWindow;
    private int xBoundLaneLeft;
    private int xBoundLaneRight;
    private int yBoundLaneDown;
    private int yBoundLaneUp;

    public Boundary(Dimension sizeWindow) {
        this.sizeWindow = sizeWindow;
        this.xBoundLaneLeft = (int) ((10/100) * (int) this.sizeWindow.getWidth());
        this.xBoundLaneRight = (int) ((int) this.sizeWindow.getWidth() - (int) ((10/100) * (int) this.sizeWindow.getWidth()));
        this.yBoundLaneDown = (int) this.sizeWindow.getHeight();
        this.yBoundLaneUp = 0;
    }

    public int getXBoundLaneLeft() {
        return this.xBoundLaneLeft;
    }

    public int getXBoundLaneRight() {
        return this.xBoundLaneRight;
    }

    public int getYBoundLaneDown() {
        return this.yBoundLaneDown;
    }

    public int getYBoundLaneUp() {
        return this.yBoundLaneUp;
    }
    
    public int getHeight() {
        return (int) this.sizeWindow.getSize().getHeight();
    }
    
    public int getWidth() {
        return (int) this.sizeWindow.getSize().getWidth();
    }
}