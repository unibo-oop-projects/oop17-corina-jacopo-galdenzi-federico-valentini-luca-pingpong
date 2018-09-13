package model;

import java.awt.Point;
import java.awt.Rectangle;
import java.awt.geom.Ellipse2D;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import utilities.Utility;

public class BonusCollision implements Collision {
    private Ball ball;
    private BonusManager bonusManager;
    private Optional<Bonus> hitBonus;
    
    public BonusCollision(Ball ball,BonusManager bm) {
        this.ball = ball;
        this.bonusManager = bm;
        this.hitBonus = Optional.empty();
    }

    public boolean hasCollision() {
        Rectangle ballBound = new Rectangle(this.ball.getProprierties().getX(), this.ball.getProprierties().getY(), this.ball.getProprierties().getDiameter(), this.ball.getProprierties().getDiameter());
        List<Bonus> copyList = new ArrayList<>(this.bonusManager.getGeneratedBonusList());
        this.hitBonus = copyList.stream()
                .filter(bonus -> getBounds(bonus.getPosition(), bonus.getRadius()).intersects(ballBound))
                .findFirst();
        if (hitBonus.isPresent()) {
            this.applyBonusStrategy(hitBonus.get().getType());
            this.bonusManager.deleteGeneratedBonus(hitBonus.get().getPosition());
            Optional.of(hitBonus.get().getPosition());
            return true;
        }
        this.hitBonus = Optional.empty();
        return false;
    }
    
    private void applyBonusStrategy(BonusType bt) {
        boolean appliable = false;
        BonusStrategy bs = null;
        int bonusSeconds = 0;
        int interval = 0;
        if(bt == BonusType.SPEED) {
            bs = new SpeedBonus();
            interval = GameConstant.SPEED_BONUS_TIMER_INTERVAL*Utility.MSEC_CONST;
            bonusSeconds = GameConstant.SPEED_BONUS_TIMER_DURATION*Utility.MSEC_CONST;
        }
        else if(bt == BonusType.BLINK) {
            bs = new BlinkingBonus();
            interval = (int) Math.round(GameConstant.BLINKING_BONUS_TIMER_INTERVAL*Utility.MSEC_CONST);
            //  interval = (int) GameCostant.BLINKING_BONUS_TIMER_INTERVAL*Utility.MSEC_CONST;
            // System.out.println("intervallo blinkin gdouble è"+GameCostant.BLINKING_BONUS_TIMER_INTERVAL*Utility.MSEC_CONST);
            // System.out.println("intervallo blinking int è "+interval);
            bonusSeconds = GameConstant.BLINKING_BONUS_TIMER_DURATION*Utility.MSEC_CONST;
        }
        else if(bt == BonusType.SIZE) {
            bs = new SizeBonus();
            interval = (int) Math.round(GameConstant.SIZE_BONUS_TIMER_INTERVAL*Utility.MSEC_CONST);
            bonusSeconds = GameConstant.SIZE_BONUS_TIMER_DURATION * Utility.MSEC_CONST;
        }
        if(bs != null) {

            if(bs.getClass().isAssignableFrom(SpeedBonus.class)) {
                if ((this.bonusManager.getAppliedBonus().stream().filter(x -> x.getClass().isAssignableFrom(SpeedBonus.class)).count() < 2)) {
                    appliable = true;
                }
                else {
                    System.out.println("Speed bonus limit number reached");
                }
            }
            else if(bs.getClass().isAssignableFrom(BlinkingBonus.class)){
                if(this.bonusManager.getAppliedBonus().stream().noneMatch(x -> x.getClass().isAssignableFrom(BlinkingBonus.class))) {
                    appliable = true;
                } 
                else {
                    System.out.println("blinking bonus already applied");
                }
            }
            else if(bs.getClass().isAssignableFrom(SizeBonus.class)){
                if(this.bonusManager.getAppliedBonus().stream().noneMatch(x -> x.getClass().isAssignableFrom(SizeBonus.class))) {
                    appliable = true;
                }
                else {
                    System.out.println("sizebonus already applied");
                }
            }
            if(appliable) {
                bs.applyBonus(this.ball,interval,bonusSeconds,bonusManager);
                this.bonusManager.addAppliedBonus(bs);
            }
        }    
    }

    private Ellipse2D getBounds(Point p, int radius) {
        return new Ellipse2D.Double(p.x,p.y,radius,radius);
    }

    @Override
    public Optional<Point> getCollisionPoint() {
        return (this.hitBonus.isPresent()) ? Optional.of(this.hitBonus.get().getPosition()) : Optional.empty();
    }

    @Override
    public boolean canMove() {
        return true;
    }
    
    public Optional<BonusType> getHitBonusType() {
        if(this.hitBonus.isPresent())
            return Optional.of(hitBonus.get().getType());
        else
            return Optional.empty();
    }
}
