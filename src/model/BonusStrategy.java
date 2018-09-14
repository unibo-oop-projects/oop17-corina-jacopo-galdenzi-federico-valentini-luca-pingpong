package model;

import observerpattern.ExpiringBonusTimerObserver;
/**
 * 
 * @author Federico Galdenzi
 *
 */
public abstract class BonusStrategy {
    private BonusTimer timerBonus;
    private Ball ball;
    private int duration;
    private int interval;
    private ExpiringBonusTimerObserver observer;
    /**
     * This method instantiates the field of the BonusStrategy class with the values passed as parameters.
     * @param ball the instance of the ball.
     * @param interval the interval of the Timer
     * @param duration the duration of the Timer
     * @param observer the observer.
     */
    protected void applyBonus(final Ball ball, final int interval, final int duration, final ExpiringBonusTimerObserver observer) {
        this.ball = ball;
        this.duration = duration;
        this.interval = interval;
        this.observer = observer;
    }
    /**
     * This method allows you to start the Timer of the bonus when it will be applied.
     */
    protected void startTimer() {
        timerBonus = new BonusTimer(this, this.interval, this.duration, this.observer);
        this.timerBonus.start();
    }
    /**
     * This method allows you to pause the Timer of the bonus.
     */
    protected void pauseTimerBonus() {
        this.timerBonus.pause();
    }
    /**
     * This method allows you to resume the Timer of the bonus.
     */
    protected void resumeTimerBonus() {
        this.timerBonus.resume();
    }
    /**
     * This method allow you to expire the timer of the bonus.
     */
    protected void cancelTimerBonus() {
        try {
            this.timerBonus.cancel(); 
        } catch (Exception ex) { }
    }
    /**
     * Gets the ball.
     * @return the ball which the bonus is applied.
     */
    protected Ball getBall() {
        return this.ball;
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
