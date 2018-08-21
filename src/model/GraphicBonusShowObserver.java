package model;

import java.awt.Point;

public interface GraphicBonusShowObserver {
    void removeBonus(Point bonus);
    void addBonus(Bonus bonus);
}
