package src.observerpattern;

import src.model.BonusStrategy;

public interface ExpiringBonusTimerObserver {
    void executeOnBonusExpiration(BonusStrategy bs);
}
