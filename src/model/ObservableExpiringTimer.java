package model;

public interface ObservableExpiringTimer {
    void addExpiringTimerObserver(ExpiringTimerObserver observer);
    void notifyExpiringTimerObserver();
}
