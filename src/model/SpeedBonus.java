package model;

import java.util.stream.Collectors;

import utilities.Utility;

public class SpeedBonus extends BonusStrategy {
    
    private boolean canApplyBonus = false;
    @Override
    protected void applyBonus(Ball ball,int interval,int duration) {
        super.applyBonus(ball,interval,duration);
        if(canApplyBonus()) {
            this.startTimer();
            ball.getStateSpeed().set(0,ball.getStateSpeed().get(0) + GameCostant.BONUS_SPEED_X);
        }
    }
    
    @Override
    protected void resetBonus() {
        if(this.canApplyBonus) {
            ball.getStateSpeed().set(0,ball.getStateSpeed().get(0) - GameCostant.BONUS_SPEED_X);
        }
    }

    private boolean canApplyBonus() {
        this.canApplyBonus = true;
        if (!this.ball.getAppliedBonus().isEmpty()) {
            
            if (this.ball.getAppliedBonus().stream().filter(x -> x.getClass().isAssignableFrom(SpeedBonus.class)).count() >= 2) {
                this.canApplyBonus = false;
            }
        }
        return this.canApplyBonus;
    }
    
    public boolean getCanApplyBonus() {
        return this.canApplyBonus;
    }
    
}
