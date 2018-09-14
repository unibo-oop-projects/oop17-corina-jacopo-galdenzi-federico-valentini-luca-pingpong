package src.observerpattern;

public interface ObservableExpiringMatchTimer {
    void addExpiringTimerObserver(ExpiringMatchTimerObserver observer);
    void notifyExpiringTimerObserver();
}
