package model;

import utilities.Utility;

public class BonusTimer extends Timer {
    BonusStrategy bonusStrategy;
    public BonusTimer (BonusStrategy bs,int interval,int seconds)
    {
        super(interval, seconds * Utility.MSEC_CONST);
        this.bonusStrategy = bs;
    }
    private static boolean isHidingBonus(BonusStrategy bs) {
        return bs.getClass().isAssignableFrom(HidingBonus.class);
    }
    @Override
    protected void onTick() {
        // TODO Auto-generated method stub
        if(isHidingBonus(this.bonusStrategy)) {
            this.bonusStrategy.ball.handleHiding();
        }
    }

    @Override
    protected void onFinish() {
        this.bonusStrategy.resetBonus();
        this.bonusStrategy.ball.deleteAppliedBonus(this.bonusStrategy);
    }
    
}
