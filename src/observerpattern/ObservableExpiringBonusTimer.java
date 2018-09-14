package src.observerpattern;

public interface ObservableExpiringBonusTimer {
    void setExpiringBonusObserver(ExpiringBonusTimerObserver obs);
    void notifyExpiringBonusObserver();
}
