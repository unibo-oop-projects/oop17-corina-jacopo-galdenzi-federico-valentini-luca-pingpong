package model;

import java.awt.Point;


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
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((position == null) ? 0 : position.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (!(obj instanceof BonusImpl)) {
            return false;
        }
        BonusImpl other = (BonusImpl) obj;
        if (position == null) {
            if (other.position != null) {
                return false;
            }
        } else if (!position.equals(other.position)) {
            return false;
        }
        return true;
    }

    /*@Override
    public boolean equals(Object obj) {
        return (((int)this.position.getX() == (int)((BonusImpl)obj).position.getX())
                && ((int)this.position.getY() == (int)((BonusImpl)obj).position.getY()));
    }*/
}
