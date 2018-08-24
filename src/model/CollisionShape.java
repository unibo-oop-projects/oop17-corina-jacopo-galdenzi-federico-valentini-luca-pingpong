package model;

import java.util.List;
import java.util.Optional;
import java.awt.Point;
import java.util.ArrayList;
import utilities.Direction;
public class CollisionShape implements Collision {
    private List<Racket> rackets;
    private Ball ball;
    private boolean canMove;
    private Optional<Point> collisionPoint;
    public CollisionShape(Ball ballModel, Racket racketOne, Racket racketTwo) {
        this.ball = ballModel;
        this.rackets = new ArrayList<>();
        this.rackets.add(racketOne);
        this.rackets.add(racketTwo);
    }
    
    private boolean check() {
        if(this.ball.getXDirection() == Direction.LEFT) {
            if((this.ball.getY() - this.ball.getRadius() < this.rackets.get(0).getYDown() && this.ball.getY() + this.ball.getRadius() > this.rackets.get(0).getYUp())) {
             
                    if(this.ball.getX() + this.ball.getActualSpeed().get(0) <= this.rackets.get(0).getXDown()){
                        this.ball.setX(this.rackets.get(0).getXDown());
                        //this.ball.setY(this.ball.getY() + this.ball.getActualSpeed().get(1));
                        
                        //this.canMove=false;
                        return true;
                    }
                }
        }
        else {
               if ((this.ball.getY() - this.ball.getRadius() < this.rackets.get(1).getYDown() && this.ball.getY() + this.ball.getRadius() > this.rackets.get(1).getYUp())) {
                   if (this.ball.getX() + this.ball.getActualSpeed().get(0) + this.ball.getRadius() >= this.rackets.get(1).getXUp()) {
                        this.ball.setX(this.rackets.get(1).getXUp() - this.ball.getRadius());
                        //this.ball.setY(this.ball.getY() + this.ball.getActualSpeed().get(1));
                        //this.canMove=false;
                        
                        return true;
                    }
              }
          }
        
        return false;
    }
    
    @Override
    public boolean hasCollision() {
        if (check()) {
        
            ball.changeXDirection();
           // this.ball.getState().setSpeed(this.ball.getState().getSpeed().get(0) * (-1), this.ball.getState().getSpeed().get(1));
            collisionPoint = Optional.of(new Point(this.ball.getX(), this.ball.getY()));
            this.canMove = false;
            return true;
        }
        collisionPoint = Optional.empty();
        this.canMove = true;
        return false;
    }
    
    public Optional<Point> getCollisionPoint() {
        return this.collisionPoint;
    }

    @Override
    public boolean canMove() {
        return this.canMove;
    }
}
