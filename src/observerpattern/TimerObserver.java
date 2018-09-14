package src.observerpattern;
/**
 * 
 * @author Jacopo Corina
 *
 */
public interface TimerObserver {
    public void executeOnTimerUpdate(long remainingTime);
}
