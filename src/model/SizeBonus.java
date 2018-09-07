package model;

import java.awt.Rectangle;
import model.Ball;
import model.BonusStrategy;
import model.GameConstant;
import observerpattern.ExpiringBonusTimerObserver;
import utilities.Direction;

public class SizeBonus extends BonusStrategy {
    private Rectangle leftLane;
    private int bonusTo;
    @Override
    protected void resetBonus() {
        this.ball.setRadius(GameConstant.BALL_RADIUS);
    }

    @Override
    protected void applyBonus(Ball ball, int interval, int duration,ExpiringBonusTimerObserver observer) {
        super.applyBonus(ball,interval,duration,observer);
        leftLane = new Rectangle(0,0,this.ball.getBound().getXBoundLaneRight() / 2, this.ball.getBound().getYBoundLaneDown());
        if(this.ball.getXDirection() == Direction.RIGHT) {
            bonusTo = 1;
        }
        else {
            bonusTo = 2;
        }
        this.startTimer();

    }

    public void setGiantBall() {
        this.ball.setRadius((int) (80 * GameConstant.CONSTANT_OF_PROPORTION_X));
    }

    public void setDwarfBall() {
        this.ball.setRadius((int) (15 * GameConstant.CONSTANT_OF_PROPORTION_X));
    }


    @Override
    protected void handleBehaviour() {
        /*if(this.direction == Direction.LEFT) {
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
        }*/
        if(this.bonusTo == 1) {
            if(leftLane.contains(this.ball.getBoundBall())) {
                this.setGiantBall();

            }
            else {
                this.setDwarfBall();
            }
        }
        else {
            //DIRECTION = LEFT
            if(leftLane.contains(this.ball.getBoundBall())) {
                this.setDwarfBall();
            }
            else {
                this.setGiantBall();
            }
        }

    }

}
