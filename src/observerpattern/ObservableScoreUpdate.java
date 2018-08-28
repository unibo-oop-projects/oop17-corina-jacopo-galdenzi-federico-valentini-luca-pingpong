package observerpattern;

public interface ObservableScoreUpdate {
    public void addObserver(ScoreUpdateObserver s);
    public void notifyScoreUpdate(int playerNumber);
}
