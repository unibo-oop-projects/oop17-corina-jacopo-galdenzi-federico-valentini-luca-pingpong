package observerpattern;

import java.awt.Point;

import model.Bonus;
import model.BonusType;

public interface GraphicBonusShowObserver {
    void removeBonus(Point bonus);
    void clearBonus();
    void addBonus(Bonus bonus);
    void applyBallVisibility(boolean state);
    void showHitBonusDescription(BonusType bt);
}
