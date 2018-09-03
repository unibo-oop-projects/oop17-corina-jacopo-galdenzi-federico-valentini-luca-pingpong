package model;

import observerpattern.ExpiringBonusTimerObserver;

public abstract class BonusStrategy {
    protected BonusTimer timerBonus;
    protected Ball ball;
    protected int duration;
    protected int interval;
    protected ExpiringBonusTimerObserver observer;
    
    protected void applyBonus(Ball ball, int interval, int duration,ExpiringBonusTimerObserver observer) {
        this.ball = ball;
        this.duration = duration;
        this.interval = interval;
        this.observer = observer;
    }

    protected void startTimer() {
        timerBonus = new BonusTimer(this, this.interval, this.duration,this.observer);
        this.timerBonus.start();
    }

    protected void pauseTimerBonus() {
        this.timerBonus.pause();
    }
    protected void resumeTimerBonus() {
        this.timerBonus.resume();
    }

    protected void cancelTimerBonus() {
        try {
            this.timerBonus.cancel(); 
        }catch(Exception ex) {
            
        }
        
    }
    protected abstract void resetBonus();
    
    protected abstract void handleBehaviour();

}