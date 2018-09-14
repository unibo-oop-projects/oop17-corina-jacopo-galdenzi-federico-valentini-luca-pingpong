package src.model;

import java.awt.Rectangle;

public interface Ball {
    
    void move();
    boolean hasScore();
    int getNewPointTo();
    void resetHasScore();
    Rectangle getShape();
    BallProprierty getProprierty();
}
