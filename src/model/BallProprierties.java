package model;

import java.awt.Dimension;
import java.awt.Point;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import utilities.Direction;
import utilities.Utility;
/**
 * The Class BallProprierty.
 */
public class BallProprierties {
    private final Point position;
    private final Point originalPosition;
    private final List<Integer> speed;
    private final Boundary boundaries;
    private int diameter;
    private Direction directionXBall;
    private Direction directionYBall;
    private boolean visibility;
    private final static int X = 0;
    private final static int Y = 1;
    /**
     * Instantiates a new ball proprierty.
     */
    public BallProprierties(Dimension sizeWindow, int diameter) {
        this.diameter = diameter;
        this.boundaries = new Boundary(sizeWindow);
        this.position = new Point((int) (boundaries.getXBoundLaneRight() / 2) - (this.diameter / 2), (int) (boundaries.getYBoundLaneDown() / 2) - (this.diameter / 2));
        this.originalPosition = new Point(this.position);
        this.speed = IntStream.rangeClosed(1, 2).boxed().collect(Collectors.toList());
        this.visibility = true;
        randomizeSpeed();
    }

    /**
     * Gets the speed.
     *
     * @return the speed
     */
    
    public int getSpeedWithSignX() {
        if((this.directionXBall == Direction.LEFT && speed.get(X) > 0) || (this.directionXBall == Direction.RIGHT && speed.get(X) < 0)) {
            return this.speed.get(X) * (-1);
        }
        return this.speed.get(X);
    }
    
    public int getSpeedWithSignY() {
        if((this.directionYBall == Direction.UP && this.speed.get(Y) > 0) || (this.directionYBall == Direction.DOWN && speed.get(Y) < 0)) {
            return this.speed.get(Y) * (-1);
        }
        return this.speed.get(Y);
    }
    
    public void addToSpeed(int x, int y) {
        this.speed.set(X, this.speed.get(X) + x);
        this.speed.set(Y, this.speed.get(Y) + y);
    }
    
    public void setSpeedX(int x) {
        this.speed.set(X, x);
    }
    
    public void setSpeedY(int y) {
        this.speed.set(Y, y);
    }
    
    public int getDiameter() {
        return this.diameter;
    }
    
    public void setDiameter(int diameter) {
        this.diameter = diameter;
    }
    
    public Boundary getBoundaryWindow() {
        return this.boundaries;
    }
    
    private void randomizeDirection() {
        if(Utility.getRandomNumberInRange(1, 10)%2 == 0){
            this.directionXBall = Direction.LEFT;
        }
        else {
            this.directionXBall = Direction.RIGHT; 
        }

        if(Utility.getRandomNumberInRange(1, 10)%2 == 0){
            this.directionYBall = Direction.UP;
        }
        else {
            this.directionYBall = Direction.DOWN; 
        }
    }
    
    private void setSpeed(int x, int y) {
        this.setSpeedX(x);
        this.setSpeedY(y);
    }
    
    /**
     * Randomize speed.
     */
    public void randomizeSpeed() {
        setSpeed( Utility.getRandomNumberInRange(GameConstant.BALL_MIN_SPEED_X, 
                GameConstant.BALL_MAX_SPEED_X), Utility.getRandomNumberInRange(GameConstant.BALL_MIN_SPEED_Y, 
                        GameConstant.BALL_MAX_SPEED_Y));
    }
    
    public void restoreInitialSpeed() {
        this.setSpeed(GameConstant.BALL_MEDIUM_SPEED_X, GameConstant.MEDIUM_ANGLE_BALL);
    }
    /**
     * Make ball visible.
     */
    public void makeBallVisible() {
        this.visibility = true;
    }
    /**
     * Make ball invisible.
     */
    public void makeBallInvisible() {
        this.visibility = false;
    }
    /**
     * Gets the visibility.
     *
     * @return the visibility
     */
    public boolean getVisibility() {
        return visibility;
    }
    
    public Direction getXDirection() {
        return this.directionXBall;
    }
    
    public Direction getYDirection() {
        return this.directionYBall;
    }
    
    public void changeXDirection() {
        if(directionXBall == Direction.LEFT) {
            directionXBall = Direction.RIGHT;
        }
        else {
            directionXBall = Direction.LEFT;
        }
    }
    
    public void changeYDirection() {
        if(directionYBall == Direction.UP) {
            directionYBall = Direction.DOWN;
        }
        else {
            directionYBall = Direction.UP;
        }
    }
    
    public void addToPosition(int x, int y) {
        this.position.setLocation(this.position.x + x, this.position.y + y);
    }
    
    public int getX() {
        return (int) this.position.getX();
    }
    public int getY() {
        return (int) this.position.getY();
    }
    public void setX(int x) {
        this.position.setLocation(x, this.position.y);
    }
    public void setY(int y) {
        this.position.setLocation(this.position.x, y);
    }

    public void restoreOriginalPosition() {
        this.randomizeDirection();
        this.position.setLocation(this.originalPosition);
    }
}
