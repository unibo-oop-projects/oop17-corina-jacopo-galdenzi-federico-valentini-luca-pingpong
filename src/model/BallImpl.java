package model;

import java.awt.Dimension;
import java.awt.Rectangle;
import utilities.Direction;
import utilities.Utility;
import java.util.ArrayList;
import java.util.List;


public class BallImpl implements Ball{
    private final BallProprierties state;
    private boolean hasScore;
    private int newPointTo;

    public BallImpl (Dimension sizeWindow, int diameter) {
        this.state = new BallProprierties(sizeWindow, diameter);
        this.hasScore = false;
        newPointTo = -1;
    }
    
    public BallImpl (Dimension sizeWindow, int diameter,int xSpeed, int ySpeed) {
        this.state = new BallProprierties(sizeWindow,diameter);
        this.state.setSpeedX(xSpeed);
        this.state.setSpeedY(ySpeed);
    }
    public void move() {
        if(this.state.getYDirection() == Direction.UP) {
            if(this.state.getY() >= this.state.getBoundaryWindow().getYBoundLaneUp()) {
                this.state.addToSpeed(0, this.state.getSpeedWithSignY());
            }
        }
        
        if(this.state.getYDirection() == Direction.DOWN) {
            if(this.state.getY() <= this.state.getBoundaryWindow().getYBoundLaneDown())
                this.state.addToPosition(0, this.state.getSpeedWithSignY());

        }

        if (this.state.getXDirection() == Direction.LEFT) {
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

            if (this.state.getX() > this.state.getBoundaryWindow().getXBoundLaneLeft()) {
                this.hasScore = false;
                this.state.addToPosition(this.state.getSpeedWithSignX(), 0);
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
                this.newPointTo = 2;
            }
        }
        if (this.state.getXDirection() == Direction.RIGHT){
            /*
             * BALL IS IN THE RIGHT DIRECTION
             */
            if(this.state.getX() < this.state.getBoundaryWindow().getXBoundLaneRight()) {
                hasScore = false;
                this.state.addToSpeed(this.state.getSpeedWithSignX(), 0);
            }
            else
            {

                this.hasScore = true;
                this.newPointTo = 1;
            }

        }

    }

    public boolean hasScore() {
        return this.hasScore;
    }
    public void resetHasScore() {
        //  randomizeDirection();
        this.hasScore = false;
        this.newPointTo = -1;
    }
 
    public Rectangle getShape() {
        return new Rectangle(this.state.getX(), this.state.getY(), this.state.getDiameter(), this.state.getDiameter());
    }
    
    public BallProprierties getProprierties() {
        return this.state;
    }
    
    public int getNewPointTo() {
        // TODO Auto-generated method stub
        return this.newPointTo;
    }

}

