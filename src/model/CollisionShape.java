package model;

import java.util.List;
import java.util.Optional;
import java.util.Random;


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
    
    private void ballBounce() {
        int i;
        List<Integer> listSection = new ArrayList<>();
        int player = this.ball.getXDirection() == Direction.LEFT ? 0 : 1; 
        int costantSection = (int) (this.rackets.get(player).getHeight() / 5);
        int speedBonus=0;
        Random rnd = new Random();
        
        listSection.add(this.rackets.get(player).getYUp());
        int numberOfSpeedBonus = (int) this.ball.getAppliedBonus().stream().filter(x -> x.getClass().isAssignableFrom(SpeedBonus.class)).count();
        System.out.println(numberOfSpeedBonus);
        for(i = 0; i < GameCostant.NUMBER_OF_SECTION_BAR - 1; i++) {
            listSection.add(listSection.get(i) + costantSection);
            
            if (this.ball.getY() >= listSection.get(i) 
                    && this.ball.getY() <= listSection.get(i+1)) {
                
                switch(i) {
                case 0:
                case 1:
                    this.ball.getStateSpeed().set(1, rnd.nextInt((GameCostant.MAX_ANGLE_BALL - GameCostant.MEDIUM_ANGLE_BALL) + 1) + GameCostant.MEDIUM_ANGLE_BALL);
                    this.ball.getStateSpeed().set(0, rnd.nextInt((GameCostant.BALL_MAX_SPEED_X - GameCostant.BALL_MEDIUM_SPEED_X) + 1) + GameCostant.BALL_MEDIUM_SPEED_X + (numberOfSpeedBonus * GameCostant.BONUS_SPEED_X));
                    break;
                case 2:
                    this.ball.getStateSpeed().set(0, rnd.nextInt((GameCostant.BALL_MEDIUM_SPEED_X - GameCostant.BALL_MIN_SPEED_X) + 1) + GameCostant.BALL_MIN_SPEED_X + (numberOfSpeedBonus * GameCostant.BONUS_SPEED_X));
                    this.ball.getStateSpeed().set(1, rnd.nextInt((GameCostant.MEDIUM_ANGLE_BALL - GameCostant.MIN_ANGLE_BALL) + 1) + GameCostant.MIN_ANGLE_BALL);
                    break;
                case 3:
                    this.ball.getStateSpeed().set(0, rnd.nextInt((GameCostant.BALL_MEDIUM_SPEED_X - GameCostant.BALL_MIN_SPEED_X) + 1) + GameCostant.BALL_MIN_SPEED_X + (numberOfSpeedBonus * GameCostant.BONUS_SPEED_X));
                    this.ball.getStateSpeed().set(1, 0);
                    break;
                case 4:
                    this.ball.getStateSpeed().set(0, rnd.nextInt((GameCostant.BALL_MEDIUM_SPEED_X - GameCostant.BALL_MIN_SPEED_X) + 1) + GameCostant.BALL_MIN_SPEED_X + (numberOfSpeedBonus * GameCostant.BONUS_SPEED_X));
                    this.ball.getStateSpeed().set(1, rnd.nextInt((GameCostant.MEDIUM_ANGLE_BALL - GameCostant.MIN_ANGLE_BALL) + 1) + GameCostant.MIN_ANGLE_BALL);
                    break;
                case 5:
                    this.ball.getStateSpeed().set(0, rnd.nextInt((GameCostant.BALL_MAX_SPEED_X - GameCostant.BALL_MEDIUM_SPEED_X) + 1) + GameCostant.BALL_MEDIUM_SPEED_X + (numberOfSpeedBonus * GameCostant.BONUS_SPEED_X));
                    this.ball.getStateSpeed().set(1, rnd.nextInt((GameCostant.MAX_ANGLE_BALL - GameCostant.MEDIUM_ANGLE_BALL) + 1) + GameCostant.MEDIUM_ANGLE_BALL);
                    break;
                }
               
            }
        }
        
        this.ball.changeXDirection();
        //System.out.println(this.ball.getActualSpeed());
    }
    @Override
    public boolean hasCollision() {
        if (check()) {
            this.ballBounce();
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
