package model;

import java.awt.Point;
import java.util.Optional;

public interface Collision {
    public boolean hasCollision();
    //public boolean canMove();
    public Optional<Point> getCollisionPoint();
    public boolean canMove();
}
