package src.model;

import java.util.Optional;

import src.memento.MementoPanelChange;
import src.observerpattern.ExpiringMatchTimerObserver;
import src.observerpattern.TimerObserver;
import src.utilities.Utility;


public class GameModel {
    private MementoPanelChange memento;
    private src.model.Timer timer;
    private int timerValue;
    private Score score;
    private Optional<TimerObserver> obs;
    private Optional<ExpiringMatchTimerObserver> obs2;
    public GameModel(TimerObserver obs, ExpiringMatchTimerObserver obs2, int timerValue,int maxScore) {
        this.memento = new MementoPanelChange();
        setTimerObserver(obs);
        setExpiringTimerObserver(obs2);
        setTimerValue(timerValue);
        setMaximumScore(maxScore);
    }
    public void setExpiringTimerObserver(ExpiringMatchTimerObserver obs2) {
        this.obs2 = Optional.ofNullable(obs2);
    }
    public void setTimerValue(int timerValue) {
        this.timerValue = timerValue;
    }
    public void setTimerObserver(TimerObserver obs) {
        this.obs = Optional.ofNullable(obs);
    }
    public void setMaximumScore(int max) {
        score = new ScoreImpl(max);
    }
    public void setPlayer1Name(String s) {
        score.setPlayer1Name(s);
    }
    public void setPlayer2Name(String s) {
        score.setPlayer2Name(s);
    }
    public void savePreviousPanelName(String panelName) {
        memento.savePanelName(new String(panelName));
    }
    public String getPreviousPanelName() {
        return new String(memento.getPreviousPanelName());
    }
    public void addScorePlayer1() {
        this.score.addScorePlayer1();
    }
    public void addScorePlayer2() {
        this.score.addScorePlayer2();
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
        if(obs.isPresent() && obs2.isPresent()) {
            startMatchTimer(timerValue);
        }
    }
    private void startMatchTimer(int seconds) {
        timer = new MatchTimer(Utility.MSEC_CONST,Utility.MSEC_CONST*seconds,obs.get(), obs2.get());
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
    public int getWinnerScoreMode() {
        return score.getWinnerWithMaximum();
    }
    public int getWinnerTimerMode() {
        return score.getWinner();
    }
    public Score getScore() {
        return new ScoreImpl((ScoreImpl)score);
    }


}

