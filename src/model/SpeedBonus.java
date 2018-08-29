package model;

import observerpattern.ExpiringBonusTimerObserver;

public class SpeedBonus extends BonusStrategy {

    private boolean canApplyBonus = false;
    @Override
    protected void applyBonus(Ball ball, int interval, int duration,ExpiringBonusTimerObserver observer) {
        super.applyBonus(ball,interval,duration,observer);
        if(canApplyBonus()) {
            this.startTimer();
            ball.getStateSpeed().set(0,ball.getStateSpeed().get(0) + GameConstant.BONUS_SPEED_X);
        }
    }

    @Override
    protected void resetBonus() {
        if(this.canApplyBonus) {
            ball.getStateSpeed().set(0,ball.getStateSpeed().get(0) - GameConstant.BONUS_SPEED_X);
        }
    }

    private boolean canApplyBonus() {
        this.canApplyBonus = true;
        if (this.ball.getStateSpeed().get(0) + GameConstant.BONUS_SPEED_X >= GameConstant.BALL_MAX_SPEED_X + (GameConstant.BONUS_SPEED_X * 2)) {
            this.canApplyBonus = false;      
        }
        return this.canApplyBonus;
    }

    public boolean getCanApplyBonus() {
        return this.canApplyBonus;
    }

    @Override
    protected void handleBehaviour() {
        return;
    }

}
