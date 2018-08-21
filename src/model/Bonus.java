package model;

import java.awt.Point; 

public interface Bonus {
    public Point getPosition();
    public BonusType getType();
    public int getRadius();
}
