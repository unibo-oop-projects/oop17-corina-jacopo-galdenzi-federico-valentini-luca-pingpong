package src.model;

import java.awt.Rectangle;

import src.observerpattern.ExpiringBonusTimerObserver;
import src.utilities.Direction;
/**
 * 
 * @author Federico Galdenzi
 * This class rappresents the Size bonus.
 * The player who take the bonus has the right to have the Giant ball when the ball pass into his lane
 * when the ball pass into the enemy's lane then it becomes a dwarf ball.
 */
public class SizeBonus extends BonusStrategy {
    private Rectangle leftLane;
    private int bonusTo = -1;
    private static final int DWARF_DIAMETER = 15;
    private static final int GIANT_DIAMETER = 80;
    /**
     * This is the constructor of SizeBonus, we initialize the Timer class extended by BonusStrategy
     * @param interval the interval of the timer
     * @param duration the duration of the timer
     */
    public SizeBonus(int interval, int duration) {
        super(interval, duration);
    }
    @Override
    protected final void resetBonus() {
        this.getBall().getProprierty().setDiameter(GameConstant.BALL_DIAMETER);
    }

    @Override
    protected final void applyBonus(final Ball ball, final ExpiringBonusTimerObserver observer) {
        super.applyBonus(ball, observer);
        leftLane = new Rectangle(0, 0, this.getBall().getProprierty().getBoundaryWindow().getXBoundLaneRight() / 2, this.getBall().getProprierty().getBoundaryWindow().getYBoundLaneDown());
        if (this.getBall().getProprierty().getXDirection() == Direction.RIGHT) {
            bonusTo = 1;
            System.out.println("BONUS PRESO DA RACKET1 : SINISTRA");
        } else {
            bonusTo = 2;
            System.out.println("BONUS PRESO DA RACKET2 : DESTRA");
        }
        this.startTimer();
        
    }

    private void setGiantBall() {
        this.getBall().getProprierty().setDiameter((int) (GIANT_DIAMETER * GameConstant.CONSTANT_OF_PROPORTION_X));
    }

    private void setDwarfBall() {
        this.getBall().getProprierty().setDiameter((int) (DWARF_DIAMETER * GameConstant.CONSTANT_OF_PROPORTION_X));
    }


    @Override
    protected final void handleBehaviour() {
        if (this.bonusTo == 1) {
            System.out.println();
            if (leftLane.contains(this.getBall().getShape())) {
                this.setGiantBall();
            } else {
                this.setDwarfBall();
            }
        } else {
            if (leftLane.contains(this.getBall().getShape())) {
                this.setDwarfBall();
            } else {
                this.setGiantBall();
            }
        }

    }

}
