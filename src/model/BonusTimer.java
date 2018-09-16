package src.model;

import src.observerpattern.ExpiringBonusTimerObserver;
import src.observerpattern.ObservableExpiringBonusTimer;
/**
 * 
 * @author Federico Galdenzi
 * This class represent the timer of the bonus.
 * This class encapsulates the BonusStrategy and ExpiringBonusTimerObserver.
 * every interval the timer execute the bonusStrategy handleBehaviour method.
 * when the timer will finish, it will call the resetBonus method. 
 */
public class BonusTimer extends Timer implements ObservableExpiringBonusTimer {
    private BonusStrategy bonusStrategy;
    private ExpiringBonusTimerObserver obs;
    /**
     * This is the Constructor of BonusTimer.
     * @param bs the bonus strategy,
     * @param interval the interval of timer.
     * @param seconds the duration of timer.
     * @param obs the observer.
     */
    public BonusTimer(final BonusStrategy bs, final int interval, final int seconds, final ExpiringBonusTimerObserver obs) {
        super(interval, seconds);
        this.bonusStrategy = bs;
        this.setExpiringBonusTimerObserver(obs);
    }
    @Override
    protected final void onTick() {
        this.bonusStrategy.handleBehaviour();
    }

    @Override
    protected final void onFinish() {
        this.bonusStrategy.resetBonus();
        notifyExpiringBonusTimerObserver();
    }
    @Override
    public final void setExpiringBonusTimerObserver(final ExpiringBonusTimerObserver obs) {
        this.obs = obs;
    }
    @Override
    public final void notifyExpiringBonusTimerObserver() {
        obs.executeOnBonusTimerExpiration(this.bonusStrategy);
    }

}
