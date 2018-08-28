package model;

public interface ExpiringBonusTimerObserver {
    void executeOnBonusExpiration(BonusStrategy bs);
}
