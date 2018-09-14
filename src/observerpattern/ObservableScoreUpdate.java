package src.observerpattern;
/**
 * 
 * @author Jacopo Corina
 *
 */
public interface ObservableScoreUpdate {
    /**
     * 
     * @param s the observer
     */
    public void addObserver(ScoreUpdateObserver s);
    public void notifyScoreUpdate(int playerNumber);
}
