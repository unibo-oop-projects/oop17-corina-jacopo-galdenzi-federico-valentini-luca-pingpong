package model;

import java.awt.Point;
import java.util.List;

public interface Ball {
    int getX();
    int getY();
    void move();
    void bounce();
    List<Integer> getActualSpeed();
    Boundary getBound();
    int getRadius();
    void addBonus(BonusStrategy bs);
    void deleteBonus(BonusStrategy bs);
    void pauseBonusApplied();
    void resumeBonusApplied();
    void setY(int i);
    void setX(int i);
    void changeYDirection();
    void changeXDirection();
    Direction getXDirection();
    boolean hasScore();
    int getNewPointTo();
    void resetHasScore();
    void restoreOriginalPosition();
}
