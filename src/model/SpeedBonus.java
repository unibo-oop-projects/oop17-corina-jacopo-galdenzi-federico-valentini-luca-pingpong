package model;
public class SpeedBonus extends BonusStrategy {
    
    @Override
    protected void applyBonus(Ball ball,int seconds) {
        super.applyBonus(ball, seconds);
        System.out.println("velocità auemntata per secondi "+seconds);
        ball.getState().setSpeed(ball.getState().getSpeed().get(0) * 2, ball.getState().getSpeed().get(1));
       /* ball.getActualSpeed().set(0,ball.getActualSpeed().get(0) * 2);
        ball.getActualSpeed().set(1,ball.getActualSpeed().get(1));*/
    }
    
    @Override
    protected void resetBonus() {
       /* ball.getActualSpeed().set(0,ball.getActualSpeed().get(0) / 2);
        ball.getActualSpeed().set(1,ball.getActualSpeed().get(1));*/
        System.out.println("velocità ridotta");
        ball.getState().setSpeed(ball.getState().getSpeed().get(0) / 2, ball.getState().getSpeed().get(1));   
    }
    
}
