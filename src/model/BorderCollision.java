package model;

import java.awt.Point;
import java.awt.Rectangle;
import java.util.Optional;

import utilities.Direction;

public class BorderCollision implements Collision {
    private Ball ball;
    private Optional<Point> collisionPoint;
    private boolean canMove;
    private final static int CONSTANT_RESET_POSITION = (int) GameConstant.CONSTANT_OF_PROPORTION_Y * 17;
    public BorderCollision(Ball ballModel) {
        this.ball = ballModel;
    }

    private boolean check() {
        this.canMove = true;
        Rectangle ballBound = this.ball.getShape();
        //I will check if the next move of the ball goes to collision with the border.
        //If there is a collision and the ball is over the border then I set the correctly Y.
        ballBound.setLocation(new Point(this.ball.getProprierties().getX() + this.ball.getProprierties().getSpeedWithSignX(), this.ball.getProprierties().getY() + this.ball.getProprierties().getSpeedWithSignY()));
        if(this.ball.getProprierties().getYDirection() == Direction.DOWN) {
            if(ballBound.intersects(new Rectangle(0,this.ball.getProprierties().getBoundaryWindow().getHeight() - 1, this.ball.getProprierties().getBoundaryWindow().getWidth(), 1 + this.ball.getProprierties().getDiameter()))) {
                if(ballBound.getMaxY() > this.ball.getProprierties().getBoundaryWindow().getYBoundLaneDown()) {
                    /*
                    System.out.println("BallY: " + this.ball.getY());
                    System.out.println("Ball Height: "+ ballBound.getSize().getHeight());
                    System.out.println("MINY ball: "+ ballBound.getMinY());
                    System.out.println("MAXY ball: "+ballBound.getMaxY() + "Height Panel: "+this.ball.getBound().getHeight());
                    */
                    this.ball.getProprierties().setY(this.ball.getProprierties().getBoundaryWindow().getYBoundLaneDown() - (this.ball.getProprierties().getDiameter() + CONSTANT_RESET_POSITION));
                    this.canMove = false;
                }
                return true;
            }
        }
        else if(this.ball.getProprierties().getYDirection() == Direction.UP) {
            if(this.ball.getShape().intersects(new Rectangle(0, -this.ball.getProprierties().getDiameter() + 1,this.ball.getProprierties().getBoundaryWindow().getWidth(),this.ball.getProprierties().getDiameter()))) {
                if(ballBound.getMinY() < this.ball.getProprierties().getBoundaryWindow().getYBoundLaneUp()) {
                   this.ball.getProprierties().setY(this.ball.getProprierties().getBoundaryWindow().getYBoundLaneUp());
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
            this.ball.getProprierties().changeYDirection();
            collisionPoint = Optional.of(new Point(this.ball.getProprierties().getX(), this.ball.getProprierties().getY()));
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
