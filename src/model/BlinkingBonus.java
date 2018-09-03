package model;

import observerpattern.ExpiringBonusTimerObserver;

public class BlinkingBonus extends BonusStrategy {

    @Override
    protected void resetBonus() {
        this.ball.getBallProprierty().makeBallVisible();
    }

    @Override
    protected void applyBonus(Ball ball, int interval, int duration,ExpiringBonusTimerObserver observer) {
        super.applyBonus(ball,interval,duration,observer);
        this.startTimer();
        //this.ball.makeBallInvisible();
    }

    @Override
    protected void handleBehaviour() {
        if(this.ball.getBallProprierty().getVisibility()) {
            this.ball.getBallProprierty().makeBallInvisible();
        }
        else
        {
            this.ball.getBallProprierty().makeBallVisible();
        }
    }

}
