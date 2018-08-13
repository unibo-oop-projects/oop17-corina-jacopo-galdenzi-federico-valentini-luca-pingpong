package model;

import java.awt.Dimension;

public class BallImpl{
    private int positionX;
    private int positionY;
    private int radius;
    private Proprierty state;
    private Boundary boundaries;
    private Direction directionBall;
    private boolean hasScore;
    
    public BallImpl (Dimension sizeWindow, int radius) {
        boundaries = new Boundary(sizeWindow);
        this.state = new Proprierty(-30,30);
        this.directionBall = Direction.LEFT;
        this.hasScore = false;
        this.radius = radius;
        this.positionX = (int) (boundaries.getXBoundLaneRight() / 2) - (radius / 2);
        this.positionY = (int) (boundaries.getYBoundLaneDown() / 2) - (radius / 2);
        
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
    
    public void move() {
        if (directionBall == Direction.LEFT) {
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
                hasScore = false;
                this.positionX += this.state.getSpeed().get(0);
                this.positionY += this.state.getSpeed().get(1);
            }
            /*
             * else, if the ball is in the score lane then the Left's player scores
             */
            else {
                //PLAYER LEFT SCORES
                //I have to notify to someone that the left's player score
                //Controller maybe?
                hasScore = true;
            }
        }
        else {
            /*
             * BALL IS IN THE RIGHT DIRECTION
             */
            if(positionX < boundaries.getXBoundLaneRight()) {
                hasScore = false;
                this.positionX += this.state.getSpeed().get(0);
                this.positionY += this.state.getSpeed().get(1);
            }
            else
            {
                hasScore = true;
            }
        
        }
       
    }
    
    public boolean getHasScore() {
        return this.hasScore;
    }
    public int getX() {
        return this.positionX;
    }
    public int getY() {
        return this.positionY;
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
}

enum Direction {
    LEFT, RIGHT
}