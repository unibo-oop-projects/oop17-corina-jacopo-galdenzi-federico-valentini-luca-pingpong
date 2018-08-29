package model;

import java.awt.Point;
import java.awt.Rectangle;
import java.util.Optional;

import utilities.Direction;

public class BorderCollision implements Collision {
    private Ball ball;
    private boolean collisionInUpLane;
    private boolean collisionInDownLane;
    private Optional<Point> collisionPoint;
    private boolean canMove;
    public BorderCollision(Ball ballModel) {
        this.ball = ballModel;
    }
    public boolean check() {
        if(this.ball.getBoundBall().intersects(new Rectangle(0,this.ball.getBound().getYBoundLaneDown(), this.ball.getBound().getXBoundLaneRight(),1))) {
            return true;
        }
        else if(this.ball.getBoundBall().intersects(new Rectangle(0,0,this.ball.getBound().getXBoundLaneRight(),1))) {
            return true;
        }
        return false;
    }
    /*
    public boolean check() {
        collisionInDownLane = false;
        collisionInUpLane = false;

        if(this.ball.getY() + this.ball.getActualSpeed().get(1) + this.ball.getRadius() > this.ball.getBound().getYBoundLaneDown()) {
            collisionInDownLane = true;

        }
        //else if(this.ball.getY() > 0 && this.ball.getY() - Math.abs(this.ball.getActualSpeed().get(1)) < this.ball.getBound().getYBoundLaneUp()) {
        else if(this.ball.getYDirection() == Direction.UP && this.ball.getY() - Math.abs(this.ball.getActualSpeed().get(1)) < this.ball.getBound().getYBoundLaneUp()) {

            collisionInUpLane = true;
        }
        //System.out.println(    this.ball.getY() - Math.abs(this.ball.getActualSpeed().get(1))+";"+this.ball.getBound().getYBoundLaneUp());

        return collisionInDownLane || collisionInUpLane;
    }
    */
    @Override
    public boolean hasCollision() {
        if (check()) {
            this.ball.changeYDirection();
            /*
            if(this.collisionInDownLane) {
                this.ball.setY(this.ball.getBound().getYBoundLaneDown() - this.ball.getRadius());
                this.ball.setX(this.ball.getX() + this.ball.getActualSpeed().get(0));
            }
            else if (this.collisionInUpLane) {
                this.ball.setY(this.ball.getBound().getYBoundLaneUp() + this.ball.getRadius());
                this.ball.setX(this.ball.getX() + this.ball.getActualSpeed().get(0));
            }
            */
            collisionPoint = Optional.of(new Point(this.ball.getX(), this.ball.getY()));
            this.canMove = true;
            //this.ball.getState().setSpeed(this.ball.getState().getSpeed().get(0), this.ball.getState().getSpeed().get(1) * (-1));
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
