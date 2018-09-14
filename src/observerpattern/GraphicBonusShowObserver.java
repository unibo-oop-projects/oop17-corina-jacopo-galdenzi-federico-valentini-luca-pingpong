package src.observerpattern;

import java.awt.Point;

import src.model.Bonus;
import src.model.BonusType;

public interface GraphicBonusShowObserver {
    void removeBonus(Point bonus);
    void clearBonus();
    void addBonus(Bonus bonus);
    void applyBallVisibility(boolean state);
    void showHitBonusDescription(BonusType bt);
}
