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
        this.ball.getProprierties().setDiameter(GameConstant.BALL_DIAMETER);
    }

    @Override
    protected void applyBonus(Ball ball, int interval, int duration,ExpiringBonusTimerObserver observer) {
        super.applyBonus(ball,interval,duration,observer);
        leftLane = new Rectangle(0,0,this.ball.getProprierties().getBoundaryWindow().getXBoundLaneRight() / 2, this.ball.getProprierties().getBoundaryWindow().getYBoundLaneDown());
        if(this.ball.getProprierties().getXDirection() == Direction.RIGHT) {
            bonusTo = 1;
        }
        else {
            bonusTo = 2;
        }
        this.startTimer();

    }

    private void setGiantBall() {
        this.ball.getProprierties().setDiameter((int) (80 * GameConstant.CONSTANT_OF_PROPORTION_X));
    }

    private void setDwarfBall() {
        this.ball.getProprierties().setDiameter((int) (15 * GameConstant.CONSTANT_OF_PROPORTION_X));
    }


    @Override
    protected void handleBehaviour() {
        if(this.bonusTo == 1) {
            if(leftLane.contains(this.ball.getShape())) {
                this.setGiantBall();

            }
            else {
                this.setDwarfBall();
            }
        }
        else {
            if(leftLane.contains(this.ball.getShape())) {
                this.setDwarfBall();
            }
            else {
                this.setGiantBall();
            }
        }

    }

}
