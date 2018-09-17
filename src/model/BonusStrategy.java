package src.model;

import src.observerpattern.ExpiringBonusTimerObserver;
import src.observerpattern.ObservableExpiringBonusTimer;
/**
 * 
 * @author Federico Galdenzi
 */
public abstract class BonusStrategy extends Timer implements ObservableExpiringBonusTimer {
    //private BonusTimer timerBonus;
    private Ball ball;
    private int duration;
    private int interval;
    private ExpiringBonusTimerObserver observer;
    /**
     * This is the constructor
     * @param interval the interval of the timer
     * @param duration the duration of the timer
     */
    protected BonusStrategy(int interval, int duration) {
        super(interval,duration);
    }
    
    /**
     * This method instantiates the field of the BonusStrategy class with the values passed as parameters.
     * @param ball the instance of the ball.
     * @param interval the interval of the Timer
     * @param duration the duration of the Timer
     * @param observer the observer.
     */
    protected void applyBonus(final Ball ball, final ExpiringBonusTimerObserver observer) {
        this.ball = ball;
        this.observer = observer;
    }
    /**
     * This method allows you to start the Timer of the bonus when it will be applied.
     */
    protected void startTimer() {
        this.start();
    }
    /**
     * This method allows you to pause the Timer of the bonus.
     */
    protected void pauseTimerBonus() {
        this.pause();
    }
    /**
     * This method allows you to resume the Timer of the bonus.
     */
    protected void resumeTimerBonus() {
        this.resume();
    }
    /**
     * This method allow you to expire the timer of the bonus.
     */
    protected void cancelTimerBonus() {
        this.cancel();
    }
    /**
     * Gets the ball.
     * @return the ball which the bonus is applied.
     */
    protected Ball getBall() {
        return this.ball;
    }
    @Override
    protected final void onTick() {
        this.handleBehaviour();
    }

    @Override
    protected final void onFinish() {
        this.resetBonus();
        notifyExpiringBonusTimerObserver();
    }
    @Override
    public final void setExpiringBonusTimerObserver(final ExpiringBonusTimerObserver obs) {
        this.observer = obs;
    }
    @Override
    public final void notifyExpiringBonusTimerObserver() {
        observer.executeOnBonusTimerExpiration(this);
    }
    /**
     * This method it have to be override with the right code to reset the bonus.
     */
    protected abstract void resetBonus();
    /**
     * This method it has to be override with the right code to handle the behaviour of the bonus.
     */
    protected abstract void handleBehaviour();
}
