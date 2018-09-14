package src.model;

import java.awt.Dimension;
import java.awt.Rectangle;

import src.utilities.Direction;

/**
 * 
 * @author Federico Galdenzi
 * This class rappresents the ball model.
 * It allows you to move the ball and update the X and Y coordinates in according to the ball's speed.
 * Also you can get the Rectangle object from position and size of the ball, get proprierty of the ball and who has score.
 */
public class BallImpl implements Ball {
    private final BallProprierty state;
    private boolean hasScore;
    private int newPointTo;
    /**
     * Instantiates the BallImpl class and also instantiates the BallProprierty class.
     * @param sizeWindow the dimension of the playing field.
     * @param diameter the diameter of the ball.
     */
    public BallImpl(final Dimension sizeWindow, final int diameter) {
        this.state = new BallProprierty(sizeWindow, diameter);
        this.hasScore = false;
        newPointTo = -1;
    }
    /**
     * Another constructur used by JTestUnit package.
     * @param sizeWindow bb
     * @param diameter bb
     * @param xSpeed bb
     * @param ySpeed bb
     */
    public BallImpl(final Dimension sizeWindow, final int diameter, final int xSpeed, final int ySpeed) {
        this.state = new BallProprierty(sizeWindow, diameter);
        this.state.setSpeedX(xSpeed);
        this.state.setSpeedY(ySpeed);
    }
    /**
     * this method update the X,Y coordinates in according to the speed of the ball
     * also check if ball go over the field's bound and set who has scored.
     */
    public void move() {
        if (this.state.getYDirection() == Direction.UP) {
            if (this.state.getY() >= this.state.getBoundaryWindow().getYBoundLaneUp()) {
                this.state.addToPosition(0, this.state.getSpeedWithSignY());
            }
        }
        if (this.state.getYDirection() == Direction.DOWN) {
            if (this.state.getY() <= this.state.getBoundaryWindow().getYBoundLaneDown()) {
                this.state.addToPosition(0, this.state.getSpeedWithSignY());
            }
        }

        if (this.state.getXDirection() == Direction.LEFT) {
            if (this.state.getX() > this.state.getBoundaryWindow().getXBoundLaneLeft()) {
                this.hasScore = false;
                this.state.addToPosition(this.state.getSpeedWithSignX(), 0);
            } else {
                this.hasScore = true;
                this.newPointTo = 2;
            }
        }
        if (this.state.getXDirection() == Direction.RIGHT) {
            if (this.state.getX() < this.state.getBoundaryWindow().getXBoundLaneRight()) {
                hasScore = false;
                this.state.addToPosition(this.state.getSpeedWithSignX(), 0);
            } else {

                this.hasScore = true;
                this.newPointTo = 1;
            }

        }

    }
    /**
     * @return if someone of the player has score.
     */
    public boolean hasScore() {
        return this.hasScore;
    }
    /**
     * reset who has score and if someone has score.
     */
    public void resetHasScore() {
        //  randomizeDirection();
        this.hasScore = false;
        this.newPointTo = -1;
    }
    /**
     * 
     * @return the Rectangle class in according to the X,Y position and size of the ball.
     */
    public Rectangle getShape() {
        return new Rectangle(this.state.getX(), this.state.getY(), this.state.getDiameter(), this.state.getDiameter());
    }
    /**
     * @return the BallProprierty class of the ball.
     */
    public BallProprierty getProprierty() {
        return this.state;
    }
    /**
     * @return who has scored.
     */
    public int getNewPointTo() {
        // TODO Auto-generated method stub
        return this.newPointTo;
    }

}

