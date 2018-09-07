package model;

import java.awt.Point;
import java.awt.Rectangle;
import java.util.Optional;

import utilities.Direction;

public class BorderCollision implements Collision {
    private Ball ball;
    private Optional<Point> collisionPoint;
    private boolean canMove;
    private final static int CONSTANT_RESET_POSITION = (int) GameConstant.CONSTANT_OF_PROPORTION_X * 17;
    public BorderCollision(Ball ballModel) {
        this.ball = ballModel;
    }

    private boolean check() {
        this.canMove = true;
        Rectangle ballBound = this.ball.getBoundBall();
        //I will check if the next move of the ball goes to collision with the border.
        //If there is a collision and the ball is over the border then I set the correctly Y.
        ballBound.setLocation(new Point(this.ball.getX() + this.ball.getActualSpeed().get(0),this.ball.getY() + this.ball.getActualSpeed().get(1)));
        if(this.ball.getYDirection() == Direction.DOWN) {
            if(ballBound.intersects(new Rectangle(0,this.ball.getBound().getHeight() - 1, this.ball.getBound().getWidth(),1 + this.ball.getRadius()))) {
                if(ballBound.getMaxY() > this.ball.getBound().getYBoundLaneDown()) {
                    /*
                    System.out.println("BallY: " + this.ball.getY());
                    System.out.println("Ball Height: "+ ballBound.getSize().getHeight());
                    System.out.println("MINY ball: "+ ballBound.getMinY());
                    System.out.println("MAXY ball: "+ballBound.getMaxY() + "Height Panel: "+this.ball.getBound().getHeight());
                    */
                    this.ball.setY(this.ball.getBound().getYBoundLaneDown() - (this.ball.getRadius() + CONSTANT_RESET_POSITION));
                    this.canMove = false;
                }
                return true;
            }
        }
        else if(this.ball.getYDirection() == Direction.UP) {
            if(this.ball.getBoundBall().intersects(new Rectangle(0, -this.ball.getRadius() + 1,this.ball.getBound().getWidth(),this.ball.getRadius()))) {
                if(ballBound.getMinY() < this.ball.getBound().getYBoundLaneUp()) {
                   this.ball.setY(this.ball.getBound().getYBoundLaneUp());
                   this.canMove = false;
                }
                return true;
            }
        }
        
        return false;
    }
 
    @Override
    public boolean hasCollision() {
        if (check()) {
            this.ball.changeYDirection();
            collisionPoint = Optional.of(new Point(this.ball.getX(), this.ball.getY()));
            return true;
        }
        collisionPoint = Optional.empty();
        this.canMove = true;
        return false;
    }


    @Override
    public Optional<Point> getCollisionPoint() {
        return this.collisionPoint;
    }

    @Override
    public boolean canMove() {
        return this.canMove;
    }



}
