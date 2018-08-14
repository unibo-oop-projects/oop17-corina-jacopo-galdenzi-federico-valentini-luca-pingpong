package model;

import java.util.List;
import java.util.ArrayList;

public class CollisionShape implements Collision {
    private List<Racket> rackets;
    private BallImpl ball;
    private boolean canMove;
    
    public CollisionShape(BallImpl ball, Racket racketOne, Racket racketTwo) {
        this.ball = ball;
        this.rackets = new ArrayList<>();
        this.rackets.add(racketOne);
        this.rackets.add(racketTwo);
    }
    
    public boolean check2() {
        canMove=true;
        if(this.ball.getXDirection() == Direction.LEFT) {
            if((this.ball.getY() - this.ball.getRadius() < this.rackets.get(0).getYDown() && this.ball.getY() + this.ball.getRadius() > this.rackets.get(0).getYUp())) {
             
                    if(this.ball.getX() + this.ball.getActualSpeed().get(0) <= this.rackets.get(0).getXDown()){
                        this.ball.setX(this.rackets.get(0).getXDown());
                        //this.ball.setY(this.ball.getY() + this.ball.getActualSpeed().get(1));
                        
                        this.canMove=false;
                        return true;
                    }
                }
        }
        else {
               if ((this.ball.getY() - this.ball.getRadius() < this.rackets.get(1).getYDown() && this.ball.getY() + this.ball.getRadius() > this.rackets.get(1).getYUp())) {
                   if (this.ball.getX() + this.ball.getActualSpeed().get(0) + this.ball.getRadius() >= this.rackets.get(1).getXUp()) {
                        this.ball.setX(this.rackets.get(1).getXUp() - this.ball.getRadius());
                        //this.ball.setY(this.ball.getY() + this.ball.getActualSpeed().get(1));
                        this.canMove=false;
                        return true;
                    }
              }
          }
        
        return false;
    }
    
    @Override
    public boolean hasCollision() {
        if (check2()) {
         System.out.println("collisione racchetta");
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
