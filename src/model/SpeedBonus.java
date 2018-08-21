package model;
public class SpeedBonus extends BonusStrategy {
    
    @Override
    protected void applyBonus(Ball ball) {
        super.applyBonus(ball);
        ball.getActualSpeed().set(0,ball.getActualSpeed().get(0) * 2);
        ball.getActualSpeed().set(1,ball.getActualSpeed().get(1));
    }
    
    protected void resetBonus() {
        ball.getActualSpeed().set(0,ball.getActualSpeed().get(0) / 2);
        ball.getActualSpeed().set(1,ball.getActualSpeed().get(1));
    }
    
}
