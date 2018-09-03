package model;

import observerpattern.ExpiringBonusTimerObserver;

public class SpeedBonus extends BonusStrategy {

    @Override
    protected void applyBonus(Ball ball, int interval, int duration,ExpiringBonusTimerObserver observer) {
        super.applyBonus(ball,interval,duration,observer);
        this.startTimer();
        ball.getStateSpeed().set(0,ball.getStateSpeed().get(0) + GameConstant.BONUS_SPEED_X);
    }

    @Override
    protected void resetBonus() {
        ball.getStateSpeed().set(0,ball.getStateSpeed().get(0) - GameConstant.BONUS_SPEED_X);
    }

    @Override
    protected void handleBehaviour() {
        return;
    }

}
