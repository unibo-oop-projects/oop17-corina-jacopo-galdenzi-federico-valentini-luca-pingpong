package model;

public interface Score {
	public void addScorePlayer1();
	public void addScorePlayer2();
	public void reset();
	public int getWinner();
	public int getWinnerWithMaximum();
	public int getScore1();
	public int getScore2();
	public void setMaximumScore(int n);
}
