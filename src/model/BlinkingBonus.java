package src.model;

import src.observerpattern.ExpiringBonusTimerObserver;
/**
 * 
 * @author Federico Galdenzi
 * This class rappresent the Blinking bonus, it has a behaviour that reverse the visibility of the ball
 * at every interval.
 */
public class BlinkingBonus extends BonusStrategy {
    /**
     * 
     * @param interval
     * @param duration
     */
    public BlinkingBonus(int interval, int duration) {
        super(interval, duration);
    }
    @Override
    protected final void resetBonus() {
        this.getBall().getProprierty().makeBallVisible();
    }

    @Override
    protected final void applyBonus(final Ball ball, final ExpiringBonusTimerObserver observer) {
        super.applyBonus(ball, observer);
        this.startTimer();
    }

    @Override
    protected final void handleBehaviour() {
        if (this.getBall().getProprierty().getVisibility()) {
            this.getBall().getProprierty().makeBallInvisible();
        } else {
            this.getBall().getProprierty().makeBallVisible();
        }
    }

}
