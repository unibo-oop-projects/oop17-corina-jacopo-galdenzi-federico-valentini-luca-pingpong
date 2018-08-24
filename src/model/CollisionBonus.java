package model;

import java.awt.Dimension;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.geom.Ellipse2D;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

public class CollisionBonus implements Collision {
    private Ball ball;
    private List<Bonus> listBonus;
    private Optional<Bonus> hitBonus;
    private Optional<Point> collisionPoint;
    
    public CollisionBonus(Ball ball, List<Bonus> listBonus) {
        this.listBonus = new ArrayList<>();
        this.ball = ball;
        this.listBonus = listBonus;
    }
    
    public boolean hasCollision() {
        Rectangle ballBound = new Rectangle(this.ball.getX(), this.ball.getY(), this.ball.getRadius(), this.ball.getRadius());
        List<Bonus> copyList = new ArrayList<>(listBonus);
        this.hitBonus = copyList.stream()
            .filter(bonus -> getBounds(bonus.getPosition(), bonus.getRadius()).intersects(ballBound))
            .findFirst();
        if (hitBonus.isPresent()) {
            createBonus(hitBonus.get().getType());
            listBonus.remove(hitBonus.get());
            collisionPoint = Optional.of(hitBonus.get().getPosition());
            return true;
        }
        collisionPoint = Optional.empty();
        return false;
    }
    private void createBonus(BonusType bt) {
        
        BonusStrategy bs = null;
        int bonusSeconds = 0;
        int interval = 0;
        if(bt == BonusType.SPEED) {
            bs = new SpeedBonus();
            interval = GameCostant.SPEED_BONUS_TIMER_INTERVAL;
            bonusSeconds = GameCostant.SPEED_BONUS_TIMER_DURATION;
        }
        else if(bt == BonusType.HIDE) {
            bs = new HidingBonus();
            interval = GameCostant.VISIBILITY_BONUS_TIMER_INTERVAL;
            bonusSeconds = GameCostant.VISIBILITY_BONUS_TIMER_DURATION;
        }
        bs.applyBonus(this.ball,interval,bonusSeconds);
        if(bs.getClass().isAssignableFrom(SpeedBonus.class)) {
            if (((SpeedBonus) bs).getCanApplyBonus()) {
                this.ball.addAppliedBonus(bs);
            }
        }
        else {
            this.ball.addAppliedBonus(bs);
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
}
