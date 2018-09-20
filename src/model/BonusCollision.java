package src.model;

import java.awt.Point;
import java.awt.Rectangle;
import java.awt.geom.Ellipse2D;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import src.utilities.BonusType;
import src.utilities.Utility;

/**
 * 
 * @author Federico Galdenzi This class provide methods explained in Collision
 *         interface.
 */
public class BonusCollision implements CollisionStrategy {
    private Ball ball;
    private BonusManager bonusManager;
    private Optional<Bonus> hitBonus;

    /**
     * This is the constructor of the BonusCollision class.
     * 
     * @param ball
     *            the Ball object
     * @param bm
     *            the BonusManager object
     */
    public BonusCollision(final Ball ball, final BonusManager bm) {
        this.ball = ball;
        this.bonusManager = bm;
        this.hitBonus = Optional.empty();
    }

    @Override
    public final boolean hasCollision() {
        Rectangle ballBound = new Rectangle(this.ball.getProprierty().getX(), this.ball.getProprierty().getY(),
                this.ball.getProprierty().getDiameter(), this.ball.getProprierty().getDiameter());
        List<Bonus> copyList = new ArrayList<>(this.bonusManager.getGeneratedBonusList());
        this.hitBonus = copyList.stream()
                .filter(bonus -> getBounds(bonus.getPosition(), bonus.getDiameter()).intersects(ballBound)).findFirst();
        if (hitBonus.isPresent()) {
            this.applyBonusStrategy(hitBonus.get().getType());
            this.bonusManager.deleteGeneratedBonus(hitBonus.get().getPosition());
            Optional.of(hitBonus.get().getPosition());
            return true;
        }
        this.hitBonus = Optional.empty();
        return false;
    }

    private void applyBonusStrategy(final BonusType bt) {
        boolean appliable = false;
        BonusTimer bs = null;
        if (bt == BonusType.SPEED) {
            bs = new SpeedBonus(this.ball, this.bonusManager,
                    GameConstant.SPEED_BONUS_TIMER_INTERVAL * Utility.MSEC_CONST,
                    GameConstant.SPEED_BONUS_TIMER_DURATION * Utility.MSEC_CONST);
        } else if (bt == BonusType.BLINK) {
            bs = new BlinkingBonus(this.ball, this.bonusManager,
                    (int) Math.round(GameConstant.BLINKING_BONUS_TIMER_INTERVAL * Utility.MSEC_CONST),
                    GameConstant.BLINKING_BONUS_TIMER_DURATION * Utility.MSEC_CONST);
        } else if (bt == BonusType.SIZE) {
            bs = new SizeBonus(this.ball, this.bonusManager,
                    (int) Math.round(GameConstant.SIZE_BONUS_TIMER_INTERVAL * Utility.MSEC_CONST),
                    GameConstant.SIZE_BONUS_TIMER_DURATION * Utility.MSEC_CONST);
        }
        if (bs != null) {

            if (bs.getClass().isAssignableFrom(SpeedBonus.class)) {
                if ((this.bonusManager.getAppliedBonus().stream()
                        .filter(x -> x.getClass().isAssignableFrom(SpeedBonus.class)).count() < 2)) {
                    appliable = true;
                } /*else {
                    System.out.println("Speed bonus limit number reached");
                }*/
            } else if (bs.getClass().isAssignableFrom(BlinkingBonus.class)) {
                if (this.bonusManager.getAppliedBonus().stream()
                        .noneMatch(x -> x.getClass().isAssignableFrom(BlinkingBonus.class))) {
                    appliable = true;
                } /*else {
                    System.out.println("blinking bonus already applied");
                }*/
            } else if (bs.getClass().isAssignableFrom(SizeBonus.class)) {
                if (this.bonusManager.getAppliedBonus().stream()
                        .noneMatch(x -> x.getClass().isAssignableFrom(SizeBonus.class))) {
                    appliable = true;
                } /*else {
                    System.out.println("sizebonus already applied");
                }*/
            }
            if (appliable) {
                bs.applyStrategy();
                this.bonusManager.addAppliedBonus(bs);
            }
        }
    }

    private Ellipse2D getBounds(final Point p, final int diameter) {
        return new Ellipse2D.Double(p.x, p.y, diameter, diameter);
    }

    @Override
    public final Optional<Point> getCollisionPoint() {
        return (this.hitBonus.isPresent()) ? Optional.of(this.hitBonus.get().getPosition()) : Optional.empty();
    }

    @Override
    public final boolean canBallMove() {
        return true;
    }

    /**
     * This method return the Bonus type of the bonus took.
     * 
     * @return Optional<BonusType> empty if there isn't collision, the BonusType if
     *         there is the collision.
     */
    public Optional<BonusType> getHitBonusType() {
        if (this.hitBonus.isPresent()) {
            return Optional.of(hitBonus.get().getType());
        }
        return Optional.empty();
    }
}
