package model;

import java.awt.Rectangle;
import model.Ball;
import model.BonusStrategy;
import model.GameConstant;
import observerpattern.ExpiringBonusTimerObserver;
import utilities.Direction;
/**
 * 
 * @author Federico Galdenzi
 * This class rappresents the Size bonus.
 * The player who take the bonus has the right to have the Giant ball when the ball pass into his lane
 * when the ball pass into the enemy's lane then it becomes a dwarf ball.
 */
public class SizeBonus extends BonusStrategy {
    private Rectangle leftLane;
    private int bonusTo;
    private static final int DWARF_DIAMETER = 15;
    private static final int GIANT_DIAMETER = 80;
    @Override
    protected final void resetBonus() {
        this.getBall().getProprierty().setDiameter(GameConstant.BALL_DIAMETER);
    }

    @Override
    protected final void applyBonus(final Ball ball, final int interval, final int duration, final ExpiringBonusTimerObserver observer) {
        super.applyBonus(ball, interval, duration, observer);
        leftLane = new Rectangle(0, 0, this.getBall().getProprierty().getBoundaryWindow().getXBoundLaneRight() / 2, this.getBall().getProprierty().getBoundaryWindow().getYBoundLaneDown());
        if (this.getBall().getProprierty().getXDirection() == Direction.RIGHT) {
            bonusTo = 1;
        } else {
            bonusTo = 2;
        }
        this.startTimer();

    }

    private void setGiantBall() {
        this.getBall().getProprierty().setDiameter((int) (DWARF_DIAMETER * GameConstant.CONSTANT_OF_PROPORTION_X));
    }

    private void setDwarfBall() {
        this.getBall().getProprierty().setDiameter((int) (GIANT_DIAMETER * GameConstant.CONSTANT_OF_PROPORTION_X));
    }


    @Override
    protected final void handleBehaviour() {
        if (this.bonusTo == 1) {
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
