package observerpattern;

public interface ObservableExpiringBonusTimer {
    void setExpiringBonusObserver(ExpiringBonusTimerObserver obs);
    void notifyExpiringBonusObserver();
}
