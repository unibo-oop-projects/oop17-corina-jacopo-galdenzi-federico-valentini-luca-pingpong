package model;

import observerpattern.ExpiringBonusTimerObserver;

public class SpeedBonus extends BonusStrategy {

    @Override
    protected void applyBonus(Ball ball, int interval, int duration,ExpiringBonusTimerObserver observer) {
        super.applyBonus(ball,interval,duration,observer);
        this.startTimer();
        this.ball.getProprierties().addToSpeed(GameConstant.BONUS_SPEED_X, 0);
    }

    @Override
    protected void resetBonus() {
        this.ball.getProprierties().addToSpeed(- GameConstant.BONUS_SPEED_X, 0);
    }

    @Override
    protected void handleBehaviour() {
        return;
    }

}
