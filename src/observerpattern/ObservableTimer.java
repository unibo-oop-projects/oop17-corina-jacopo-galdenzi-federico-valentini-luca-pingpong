package src.observerpattern;

public interface ObservableTimer{
    public void addTimerObserver(TimerObserver observer);
    public void notifyTimerObservers();
}
