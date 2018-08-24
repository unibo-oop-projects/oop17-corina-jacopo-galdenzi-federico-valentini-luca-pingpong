package model;

public class HidingBonus extends BonusStrategy {

    @Override
    protected void resetBonus() {
        this.ball.makeBallVisible();
    }
    
    @Override
    protected void applyBonus(Ball ball,int seconds) {
        super.applyBonus(ball,seconds);
        this.ball.makeBallInvisible();
    }

}
