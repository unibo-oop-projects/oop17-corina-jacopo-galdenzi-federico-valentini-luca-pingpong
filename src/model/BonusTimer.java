package model;

import utilities.Utility;

public class BonusTimer extends Timer {
    private static final int SECONDS = 5;
    BonusStrategy bonusStrategy;
    public BonusTimer (BonusStrategy bs)
    {
        super(Utility.MSEC_CONST, Utility.MSEC_CONST * SECONDS);
        this.bonusStrategy = bs;
    }
    
    @Override
    protected void onTick() {
        // TODO Auto-generated method stub
        
    }

    @Override
    protected void onFinish() {
       System.out.println(bonusStrategy.ball.getActualSpeed());
        this.bonusStrategy.resetBonus();
       System.out.println(bonusStrategy.ball.getActualSpeed());
    }
    
}
