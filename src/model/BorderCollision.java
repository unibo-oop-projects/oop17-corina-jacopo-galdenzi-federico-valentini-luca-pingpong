package model;

import java.awt.Point;
import java.awt.Rectangle;
import java.util.Optional;

public class BorderCollision implements Collision {
    private Ball ball;
    private Optional<Point> collisionPoint;
    private boolean canMove;
    public BorderCollision(Ball ballModel) {
        this.ball = ballModel;
    }

    private boolean check() {
        if(this.ball.getBoundBall().intersects(new Rectangle(0,this.ball.getBound().getYBoundLaneDown() - 1, this.ball.getBound().getXBoundLaneRight(),1))) {
            return true;
        }
        else if(this.ball.getBoundBall().intersects(new Rectangle(0,0,this.ball.getBound().getXBoundLaneRight(),1))) {
            return true;
        }
        return false;
    }
 
    @Override
    public boolean hasCollision() {
        if (check()) {
            this.ball.changeYDirection();
            collisionPoint = Optional.of(new Point(this.ball.getX(), this.ball.getY()));
            this.canMove = true;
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
