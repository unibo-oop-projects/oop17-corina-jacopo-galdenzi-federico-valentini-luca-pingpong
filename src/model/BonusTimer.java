package model;

import observerpattern.ExpiringBonusTimerObserver;
import observerpattern.ObservableExpiringBonusTimer;

public class BonusTimer extends Timer implements ObservableExpiringBonusTimer{
    private BonusStrategy bonusStrategy;
    private ExpiringBonusTimerObserver obs;
    public BonusTimer (BonusStrategy bs,int interval,int seconds,ExpiringBonusTimerObserver obs)
    {
        super(interval, seconds);
        this.bonusStrategy = bs;
        this.setExpiringBonusObserver(obs);
    }
    private static boolean isBlinkingBonus(BonusStrategy bs) {
        return bs.getClass().isAssignableFrom(BlinkingBonus.class);
    }
    @Override
    protected void onTick() {
        if(isBlinkingBonus(this.bonusStrategy)) {
            this.bonusStrategy.ball.handleBlinking();
        }
        System.out.println(getRemainingTime());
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
