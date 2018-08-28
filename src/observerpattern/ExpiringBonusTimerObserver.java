package observerpattern;

import model.BonusStrategy;

public interface ExpiringBonusTimerObserver {
    void executeOnBonusExpiration(BonusStrategy bs);
}
