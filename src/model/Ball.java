package model;

import java.awt.Point;
import java.util.List;
import java.util.Optional;

import utilities.Direction;

public interface Ball {
    int getX();
    int getY();
    void move();
    void bounce();
    List<Integer> getActualSpeed();
    Boundary getBound();
    int getRadius();
    Proprierty getState();
    void addAppliedBonus(BonusStrategy bs);
    void deleteAppliedBonus(BonusStrategy bs);
    void pauseAppliedBonus();
    void resumeAppliedBonus();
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
    void deleteAllAppliedBonus();
    void makeBallVisible();
    void makeBallInvisible();
    void handleHiding();
    boolean getBallVisibility();
    void restoreInitialSpeed();
    List<Integer> getStateSpeed();
    List<BonusStrategy> getAppliedBonus();
}
