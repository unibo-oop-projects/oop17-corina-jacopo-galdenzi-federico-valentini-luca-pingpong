package src.observerpattern;
/**
 * 
 * @author Jacopo Corina
 *
 */
public interface ObservableScoreUpdate {
    /**
     * 
     * @param s the observer which receives match score updates
     */
    void addObserver(ScoreUpdateObserver s);
    /**
     * 
     * @param playerNumber the number of the player which makes goal
     */
    void notifyScoreUpdate(int playerNumber);
}
