package model;

import java.awt.Point;

public interface GraphicBonusShowObserver {
    void removeBonus(Point bonus);
    void clearBonus();
    void addBonus(Bonus bonus);
    void applyBallVisibility(boolean state);
    void showHitBonusDescription(BonusType bt);
}
