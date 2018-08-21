package model;

import java.awt.Point;

import view.BonusView;

public class BonusImpl implements Bonus {
    private Point position;
    private BonusType type;
    private int radius;
    
    public BonusImpl(Point p, BonusType t, int r) {
        this.position = p;
        this.type = t;
        this.radius = r;
    }
    
    public BonusImpl(Point p) {
        this.position = p;
    }
    
    public Point getPosition() {
        return this.position;
    }
    
    public BonusType getType() {
        return this.type;
    }
    public int getRadius() {
        return this.radius;
    }
    
    @Override
    public boolean equals(Object obj) {
        return (((int)this.position.getX() == (int)((BonusImpl)obj).position.getX())
                && ((int)this.position.getY() == (int)((BonusImpl)obj).position.getY()));
    }
}
