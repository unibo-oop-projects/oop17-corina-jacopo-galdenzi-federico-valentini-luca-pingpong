package model;

import java.util.Optional;

import memento.MementoPanelChange;
import utilities.Utility;


public class GameModel {
	private MementoPanelChange memento;
	private model.Timer timer;
	private Score score;
	private Optional<TimerObserver> obs;
	public GameModel() {
		this.memento = new MementoPanelChange();
		this.obs = Optional.empty();
		score = new ScoreImpl();
	}
	public GameModel(TimerObserver obs) {
		this();
		this.obs = Optional.of(obs);
	}
	public GameModel(int max) {
		this();
		score = new ScoreImpl(max);
		
	}
	
	public void savePreviousPanelName(String panelName) {
		memento.savePanelName(new String(panelName));
	}
	public String getPreviousPanelName() {
		return new String(memento.getPreviousPanelName());
	}
	public int getScore1() {
		return score.getScore1();
	}
	public int getScore2() {
		return score.getScore2();
	}
	public void resetScore() {
		score.reset();
	}
	public void startMatch() {
		if(obs.isPresent()) {
			startMatchTimer(5);
			score.addScorePlayer1();
			score.addScorePlayer1();
			score.addScorePlayer2();
		}
	}
	public void startMatchTimer(int seconds) {
			timer = new MatchTimer(Utility.MSEC_CONST,Utility.MSEC_CONST*seconds,obs.get());
			timer.start();		
	}
	public void pauseMatchTimer() {
		if(timer!=null) {
			timer.pause();
		}
	}
	public void resumeMatchTimer() {
		if(timer!=null) {
			timer.resume();
		}
	}
	public void resetMatchTimer() {
		if(timer!=null) {
			timer.cancel();
		}
	}
	
		
}

