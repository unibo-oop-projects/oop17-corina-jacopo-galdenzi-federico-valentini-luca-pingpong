package model;

import java.awt.Rectangle;
import java.awt.Toolkit;

import model.Ball;
import model.BonusStrategy;
import model.GameConstant;
import observerpattern.ExpiringBonusTimerObserver;
import utilities.Direction;

public class SizeBonus extends BonusStrategy {
    private Direction direction;
    private Rectangle leftLane;
    private int xField;
    @Override
    protected void resetBonus() {
        this.ball.setRadius(GameConstant.BALL_RADIUS);
    }

    @Override
    protected void applyBonus(Ball ball, int interval, int duration,ExpiringBonusTimerObserver observer) {
        super.applyBonus(ball,interval,duration,observer);
        if(this.ball.getRadius() == GameConstant.BALL_RADIUS) {
            this.direction = ball.getXDirection();
            leftLane = new Rectangle(0,0,this.ball.getBound().getXBoundLaneRight() / 2, this.ball.getBound().getYBoundLaneDown());
            this.xField = (int) (this.ball.getBound().getXBoundLaneRight() / 2);
            this.startTimer();
        }
    }
    
    public void setGiantBall() {
        this.ball.setRadius((int) (80 * GameConstant.COSTANT_OF_PROPORTION));
    }
    
    public void setDwarfBall() {
        this.ball.setRadius((int) (15 * GameConstant.COSTANT_OF_PROPORTION));
    }
    

    @Override
    protected void handleBehaviour() {
        if(this.direction == Direction.LEFT) {
            if(leftLane.intersects(this.ball.getBoundBall())) {
                this.setDwarfBall();
            }
            else {
                this.setGiantBall();
            }
        }
        else {
            //DIRECTION = RIGHT
            if(leftLane.intersects(this.ball.getBoundBall())) {
                this.setGiantBall();
            }
            else {
                this.setDwarfBall();
            }
        }
    }

}
