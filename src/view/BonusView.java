package src.view;

import java.awt.Point;
import java.awt.geom.Ellipse2D;

import src.model.BonusType;
import src.model.GameConstant;
public class BonusView {
    private Ellipse2D bonus;
    private BonusType type;
    
    public BonusView(Point p) {
        this.bonus = new Ellipse2D.Double();
        this.drawBonus(p.x, p.y, GameConstant.BONUS_DIAMETER);
    }
    
    public BonusView(Point p, BonusType bt) {
        this.bonus = new Ellipse2D.Double();
        this.type = bt;
        this.drawBonus(p.x, p.y, GameConstant.BONUS_DIAMETER);
    }

    private void drawBonus(int bonusX, int bonusY, int radius) {
        this.bonus.setFrame(bonusX, bonusY, radius, radius);
    }

    public Ellipse2D getInstance() {
        return this.bonus;
    }
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((bonus == null) ? 0 : bonus.hashCode());
        return result;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (!(obj instanceof BonusView)) {
            return false;
        }
        BonusView other = (BonusView) obj;
        if (bonus == null) {
            if (other.bonus != null) {
                return false;
            }
        } else if (!bonus.equals(other.bonus)) {
            return false;
        }
        /* else {
           return (((int)this.bonus.getX() == (int)other.getInstance().getX())
                  && ((int)this.bonus.getY() == (int)other.getInstance().getY()));      
        }*/

        return true;
    }

    /**
     * @return the type
     */
    public BonusType getType() {
        return this.type;
    }
}
