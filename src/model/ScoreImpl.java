package model;

import java.util.Optional;

public class ScoreImpl implements Score {
	private int score1;
	private int score2;
	Optional<Integer> max;
	public ScoreImpl() {
		max = Optional.empty();
	}
	public ScoreImpl(int n) {
		max = Optional.of(n);
	}
	public int getScore1() {
		return score1;
	}
	public int getScore2() {
		return score2;
	}
	@Override
	public void addScorePlayer1() {
		score1++;
	}

	@Override
	public void addScorePlayer2() {
		score2++;
	}

	@Override
	public int getWinner() {
		if(score1 > score2) {
			return 1;
		}
		else if(score1 < score2) {
			return 2;
		}
		else {
			return 0;
		}
	}

	@Override
	/**
	 * if maximum score limit is set,checks if somebody has reached it
	 */
	public int getWinnerWithMaximum() {
		if(max.isPresent()) {
			if(score1 == max.get() || score2 == max.get()) {
				return getWinner();
			}
		}
		return -1;
	}

	@Override
	public void setMaximumScore(int n) {
		if(!max.isPresent()) {
			max = Optional.of(n);
		}
	}

	@Override
	public void reset() {
		score1 = 0;
		score2 = 0;
	}

}
