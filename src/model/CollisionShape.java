package model;

import java.util.List;
import java.util.ArrayList;

public class CollisionShape implements Collision {
    private Racket racket;
    private List<Racket> rackets;
    private BallImpl ball;
    
    public CollisionShape(BallImpl ball, Racket racket2) {
        this.ball = ball;
        this.racket = racket2;
        this.rackets = new ArrayList<>();
        this.rackets.add(racket2);
    }
    /*public boolean checkRacketsCollision() {
        return (rackets.stream().anyMatch(racket -> this.ball.getX() - this.ball.getRadius() <= (racket.getX()) 
                && this.ball.getY() < (racket.getHeight() + racket.getYUp()) 
                && this.ball.getY() > racket.getYUp()));
    }*/
    public boolean check() {
        return (this.ball.getX() - this.ball.getRadius()) <= (this.racket.getXUp()) 
                && (this.ball.getY() < this.racket.getYDown()
                && this.ball.getY() > this.racket.getYUp());
    }

    @Override
    public boolean hasCollision() {
        if (check()) {
         System.out.println("collisione racchetta");
            ball.changeXDirection();
           // this.ball.getState().setSpeed(this.ball.getState().getSpeed().get(0) * (-1), this.ball.getState().getSpeed().get(1));
            return true;
        }
        return false;
    }
    
    public boolean canMove() {
        return true;
    }
}
