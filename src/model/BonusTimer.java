package model;

import utilities.Utility;

public class BonusTimer extends Timer {
    BonusStrategy bonusStrategy;
    public BonusTimer (BonusStrategy bs,int seconds)
    {
        super(Utility.MSEC_CONST, Utility.MSEC_CONST * seconds);
        this.bonusStrategy = bs;
    }
    
    @Override
    protected void onTick() {
        // TODO Auto-generated method stub
        
    }

    @Override
    protected void onFinish() {
        this.bonusStrategy.resetBonus();
    }
    
}
