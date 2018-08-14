package model;

import java.util.List;
import java.util.ArrayList;

public class CollisionShape implements Collision {
    private Racket racket;
    private List<Racket> rackets;
    private BallImpl ball;
    private boolean canMove;
    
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
        return (this.ball.getX()) <= (this.racket.getXDown()) 
                && (this.ball.getY() < this.racket.getYDown()
                && this.ball.getY() > this.racket.getYUp());
    }
    
    
    public boolean check2() {
        canMove=true;
        if((this.ball.getY() < this.racket.getYDown() && this.ball.getY() > this.racket.getYUp())) {
            if(this.ball.getXDirection() == Direction.LEFT) {
                if(this.ball.getX() + this.ball.getActualSpeed().get(0) <= this.racket.getXDown()){
                    this.ball.setX(this.racket.getXDown());
                    this.ball.setY(this.ball.getY() + this.ball.getActualSpeed().get(1));
                    
                    this.canMove=false;
                    return true;
                }
            }
            else {
               /* if(this.ball.getX() + this.ball.getActualSpeed().get(0) >= this.racket.getXDown()){
                    this.ball.setX(this.racket.getXDown()); //dell'altro player fra
                    this.ball.setY(this.ball.getY() + this.ball.getActualSpeed().get(1));
                    this.canMove=false;
                    return true;
                }*/
            }
        }
        return false;
    }
    
    @Override
    public boolean hasCollision() {
        if (check2()) {
         System.out.println("collisione racchetta");
         System.out.println(this.racket.getXUp() + ";" + this.racket.getXDown());
         System.out.println(this.racket.getYUp() + ";" + this.racket.getYDown());
         System.out.print(this.ball.getX() + ";" + this.ball.getY());
            ball.changeXDirection();
           // this.ball.getState().setSpeed(this.ball.getState().getSpeed().get(0) * (-1), this.ball.getState().getSpeed().get(1));
            return true;
        }
        return false;
    }
    
    public boolean canMove() {
        return this.canMove;
    }
}
