package model;

public abstract class BonusStrategy {
    protected BonusTimer timerBonus;
    protected Ball ball;
    
    protected void applyBonus(Ball ball) {
        this.ball = ball;
        this.timerBonus = new BonusTimer(this);
        startTimer();
    }
    
    private void startTimer() {
        this.timerBonus.start();
    }
    
    protected void pauseTimerBonus() {
        this.timerBonus.pause();
    }
    protected void resumeTimerBonus() {
        this.timerBonus.resume();
    }
    
    protected void cancelTimerBonus() {
        this.timerBonus.cancel();
        resetBonus();
    }
    
    protected abstract void resetBonus();
}