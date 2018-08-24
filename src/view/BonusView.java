package view;

import java.awt.Point;
import java.awt.geom.Ellipse2D;
import model.GameCostant;
public class BonusView {
    private Ellipse2D bonus;

    
    public BonusView(Point p, int r) {
        this.bonus = new Ellipse2D.Double();
        this.drawBonus(p.x, p.y, r);
    }
    public BonusView(Point p) {
        this.bonus = new Ellipse2D.Double();
        this.drawBonus(p.x, p.y, GameCostant.BONUS_RADIUS);
    }
    
    private void drawBonus(int bonusX,int bonusY, int radius) {
        this.bonus.setFrame(bonusX, bonusY, radius, radius);
    }
    
    public Ellipse2D getInstance() {
        return this.bonus;
    }
    @Override
    public boolean equals(Object obj) {
        return (((int)this.bonus.getX() == (int)((BonusView)obj).getInstance().getX())
                && ((int)this.bonus.getY() == (int)((BonusView)obj).getInstance().getY()));
    }
}
