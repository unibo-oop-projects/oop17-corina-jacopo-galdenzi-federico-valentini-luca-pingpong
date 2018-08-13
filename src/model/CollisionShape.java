package model;

import java.util.List;
import java.util.ArrayList;

public class CollisionShape implements Collision {
    private RacketImpl racket;
    private List<RacketImpl> rackets;
    private BallImpl ball;
    
    public CollisionShape(BallImpl ball, RacketImpl racket) {
        this.ball = ball;
        this.racket = racket;
        this.rackets = new ArrayList<>();
        this.rackets.add(racket);
        
    }
    public boolean checkRacketsCollision() {
        return (rackets.stream().anyMatch(racket -> this.ball.getX() - this.ball.getRadius() <= (racket.getX()) 
                && this.ball.getY() < (racket.getHeight() + racket.getY()) 
                && this.ball.getY() > racket.getY()));
    }
    public boolean check() {
        return (this.ball.getX() - this.ball.getRadius()) <= (this.racket.getX()) 
                && this.ball.getY() < (this.racket.getHeight() + this.racket.getY()) 
                && this.ball.getY() > this.racket.getY();
    }

    @Override
    public boolean hasCollision() {
        if (check()) {
            this.ball.getState().setSpeed(this.ball.getState().getSpeed().get(0) * (-1), this.ball.getState().getSpeed().get(1));
            return true;
        }
        return false;
    }
    
    public boolean canMove() {
        return true;
    }
}
