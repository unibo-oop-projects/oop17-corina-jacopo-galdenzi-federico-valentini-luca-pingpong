package model;

public class HidingBonus extends BonusStrategy {

    @Override
    protected void resetBonus() {
        this.ball.makeBallVisible();
    }
    
    @Override
    protected void applyBonus(Ball ball,int interval,int duration) {
        super.applyBonus(ball,interval,duration);
        this.startTimer();
        this.ball.makeBallInvisible();
    }

}
