package model;

import java.awt.Dimension;
import java.util.Collections;
import java.util.List;

public class BallImpl{
    private int positionX;
    private int originalPositionX;
    private int positionY;
    private int originalPositionY;
    private int radius;
    private Proprierty state;
    private Boundary boundaries;
    private Direction directionXBall;
    private Direction directionYBall;
    private boolean hasScore;
    private int newPointTo;
    private List<Integer> actualSpeed;
    
    public BallImpl (Dimension sizeWindow, int radius) {
        boundaries = new Boundary(sizeWindow);
        this.state = new Proprierty(5,5);
        this.directionXBall = Direction.LEFT;
        this.directionYBall = Direction.UP;
        this.hasScore = false;
        this.radius = radius;
        //this.positionX = (int) (boundaries.getXBoundLaneRight() / 2) - (radius / 2);
        this.positionX = 1319-100;
        this.positionY = 240;
        this.originalPositionX = this.positionX;
        //this.positionY = (int) (boundaries.getYBoundLaneDown() / 2) - (radius / 2);
        this.originalPositionY = this.positionY ;
        actualSpeed = getSpeedWithSigns();
        newPointTo = -1;
        
    }
    /*
     * IN THIS LOGIC MODEL I WANT TO CHECK THE COLLISION OR IF SOME PLAYER GET SCORE.
     * EVENT TO NOTIFY TO CONTROLLER:
     *          -PLAYER WIN -> RESET THE GAME AND RETURN TO HOME MENU.
     *          -PLAYER SCORES -> RESET THE GAME.
     *          -BALL COLLISION TO BOUNDARY LIMIT -> CHANGE DIRECTION ALSO SPEED.
     *          -BALL COLLISION WITH PLAYER -> CHANGE DIRECTION ALSO SPEED.
     * ALL THE METHOD THAT NOTIFY AN EVENT OR 
     * ALL THE METHOD THAT CHANGE SOMETHING ABOUT THE BALL ARE ACCESSIBLE TO THE CONTROLLER
     */
    private List<Integer> getSpeedWithSigns() {
        List<Integer> l = this.state.getSpeed();
        if(directionXBall == Direction.LEFT) {
            l.set(0, -(l.get(0)));
        }
        if(directionYBall == Direction.UP) {
            l.set(1, -(l.get(1)));
        }
        return l;
    }
    public List<Integer> getActualSpeed() {
        return actualSpeed;
    }
    public void changeXDirection() {
        if(directionXBall == Direction.LEFT) {
            directionXBall = Direction.RIGHT;
        }
        else {
            directionXBall = Direction.LEFT;
        }
        actualSpeed = getSpeedWithSigns();
    }
    public void changeYDirection() {
        if(directionYBall == Direction.UP) {
            directionYBall = Direction.DOWN;
        }
        else {
            directionYBall = Direction.UP;
        }
        actualSpeed = getSpeedWithSigns();
    }
    public void move() {
        if(directionYBall == Direction.UP) {
            if(positionY >= boundaries.getYBoundLaneUp()) {
                this.positionY += this.actualSpeed.get(1);
            }
        }
        if(directionYBall == Direction.DOWN) {
           if(positionY <= boundaries.getYBoundLaneDown())
               this.positionY += this.actualSpeed.get(1);
       
        }
        
        if (directionXBall == Direction.LEFT) {
            /*
             * CHECK THE COLLISION OF THE BALL WITH THE PLAYER?
             * CHECK THE COLLISION OF THE BALL WITH THE WALL? (UP OR DOWN)
             * WHO IS THAT NOTIFY THIS EVENT TO THE CONTROLLER?
             * MAYBE THIS METHOD CAN CHECK IF THE COLLISION EXISTS AND THEN NOTIFY TO THE CONTROLLER
             * NEXT, THE CONTROLLER USE THE MODEL BALL TO MODIFY DIRECTION, AND SPEED?
             * ALSO I HAVE TO CHECK IN THE SAME METHOD IF I GET A BONUS. 
             */
            /*
             * We checked the direction of ball, now we want to know if the ball can move or not
             */
            
            if (positionX > boundaries.getXBoundLaneLeft()) {
                this.hasScore = false;
                this.positionX += this.actualSpeed.get(0);
                //   this.positionY += this.state.getSpeed().get(1);
            }
            /*
             * else, if the ball is in the score lane then the Left's player scores
             */
            else {
                //PLAYER LEFT SCORES
                //I have to notify to someone that the left's player score
                //Controller maybe?
                this.hasScore = true;
                this.newPointTo = 1;
            }
        }
        if (directionXBall == Direction.RIGHT){
            /*
             * BALL IS IN THE RIGHT DIRECTION
             */
            if(positionX < boundaries.getXBoundLaneRight()) {
                hasScore = false;
                this.positionX += this.actualSpeed.get(0);
             //   this.positionY += this.state.getSpeed().get(1);
            }
            else
            {
                this.hasScore = true;
                this.newPointTo = 2;
            }
        
        }
       
    }

    public boolean hasScore() {
        return this.hasScore;
    }
    public void resetHasScore() {
        this.hasScore = false;
        this.newPointTo = -1;
    }
    public int getX() {
        return this.positionX;
    }
    public int getY() {
        return this.positionY;
    }
    public void restoreOriginalPosition() {
        this.positionY = this.originalPositionY;
        this.positionX = this.originalPositionX;
    }
    public void bounce() {
        
    }
    public Boundary getBound() {
        return this.boundaries;
    }
    public Proprierty getState() {
        return this.state;
    }
    public int getRadius() {
        return this.radius;
    }
    public void setX(int x) {
        this.positionX = x;
    }
    public void setY(int y) {
        this.positionY = y;
    }
    public int getNewPointTo() {
        return this.newPointTo;
    }
    public Direction getXDirection() {
        return this.directionXBall;
    }
}

enum Direction {
    LEFT, RIGHT, UP, DOWN
}