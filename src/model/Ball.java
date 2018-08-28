package model;

import java.awt.Rectangle;
import java.util.List;
import utilities.Direction;

public interface Ball {
    int getX();
    int getY();
    void move();
    void bounce();
    List<Integer> getActualSpeed();
    Boundary getBound();
    int getRadius();
    void setY(int i);
    void setX(int i);
    void changeYDirection();
    void changeXDirection();
    Direction getXDirection();
    Direction getYDirection();
    boolean hasScore();
    int getNewPointTo();
    void resetHasScore();
    void restoreOriginalPosition();
    void makeBallVisible();
    void makeBallInvisible();
    void handleBlinking();
    boolean getBallVisibility();
    void restoreInitialSpeed();
    List<Integer> getStateSpeed();
    Rectangle getBoundBall();
    void randomizeSpeed();
}
