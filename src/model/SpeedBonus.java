package src.model;

import src.observerpattern.ExpiringBonusTimerObserver;
/**
 * 
 * @author Federico Galdenzi
 * This class rappresents the speed bonus.
 * when the bonus is applied to the ball it will increment of a constant the X speed.
 * it has no behaviour to handle.
 */
public class SpeedBonus extends BonusStrategy {
    
    public SpeedBonus(final int interval, final int duration) {
        super(interval,duration);
    }
    @Override
    protected final void applyBonus(final Ball ball, final ExpiringBonusTimerObserver observer) {
        super.applyBonus(ball, observer);
        this.startTimer();
        this.getBall().getProprierty().addToSpeed(GameConstant.BONUS_SPEED_X, 0);
    }

    @Override
    protected final void resetBonus() {
        this.getBall().getProprierty().addToSpeed(-GameConstant.BONUS_SPEED_X, 0);
    }

    @Override
    protected final void handleBehaviour() {
        return;
    }

}
