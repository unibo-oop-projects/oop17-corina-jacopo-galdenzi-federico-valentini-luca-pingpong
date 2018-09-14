package src.model;

import java.awt.Rectangle;
import java.util.List;

import src.utilities.Direction;

public interface Ball {
    
    void move();
    boolean hasScore();
    int getNewPointTo();
    void resetHasScore();
    Rectangle getShape();
    BallProprierty getProprierty();
}
