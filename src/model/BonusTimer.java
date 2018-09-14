package src.model;

import src.observerpattern.ExpiringBonusTimerObserver;
import src.observerpattern.ObservableExpiringBonusTimer;

public class BonusTimer extends Timer implements ObservableExpiringBonusTimer{
    private BonusStrategy bonusStrategy;
    private ExpiringBonusTimerObserver obs;
    
    public BonusTimer (BonusStrategy bs,int interval,int seconds,ExpiringBonusTimerObserver obs)
    {
        super(interval, seconds);
        this.bonusStrategy = bs;
        this.setExpiringBonusObserver(obs);
    }
    @Override
    protected void onTick() {
        this.bonusStrategy.handleBehaviour();
    }

    @Override
    protected void onFinish() {
        this.bonusStrategy.resetBonus();
        notifyExpiringBonusObserver();
    }
    @Override
    public void setExpiringBonusObserver(ExpiringBonusTimerObserver obs) {
        this.obs = obs;
    }
    @Override
    public void notifyExpiringBonusObserver() {
        obs.executeOnBonusExpiration(this.bonusStrategy);
    }

}
