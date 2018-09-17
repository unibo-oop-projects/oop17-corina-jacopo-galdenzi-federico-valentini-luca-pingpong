package src.controller;

import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.KeyEvent;
import java.util.Optional;
import javax.swing.JButton;

import src.model.Ball;
import src.model.BallImpl;
import src.model.Boundary;
import src.model.GameConstant;
import src.model.GameModel;
import src.model.MatchTimer;
import src.model.OptionsValues;
import src.model.Racket;
import src.model.RacketImpl;
import src.observerpattern.ExpiringMatchTimerObserver;
import src.observerpattern.ScoreUpdateObserver;
import src.observerpattern.TimerObserver;
import src.resources.ResourcesManagement;
import src.utilities.Utility;
import src.view.View;
import src.view.OptionsView.COLORSTRINGS;
/**
 * This class represents the game controller.
 * @author Jacopo Corina
 * 
 */
public class GameController implements TimerObserver, ExpiringMatchTimerObserver, ScoreUpdateObserver {
    private View theView;
    private GameModel theModel;
    private Ball ballModel;
    private BallAgent ball;
    private Move move;
    private MyKeyEvent event;
    private Racket player1;
    private Racket player2;
    private OptionsValues options;
    private OptionsManager optManager;
    private int result;
    private Boundary boundary;
    private PauseManager pm;
    private Optional<RacketAgent> rAgent;
    /**
     * it is the constructor method of GameController.
     * @param theView 
     */
    public GameController(final View theView) {
        this.theView = theView;
        this.options = new OptionsValues();
        this.optManager = new OptionsManager();
        this.theModel = new GameModel(this, this, options.getTimerSeconds(), options.getMaxScore());
        theView.getMatchZone().setOptionsValues(options);
        pm = new PauseManager();
        this.event = new MyKeyEvent(this);
        this.theView.getMatchZone().addMovePlayerListener(event);
        theView.getStartView().addPlayButtonListener(e -> {
            ResourcesManagement.playSound(ResourcesManagement.getMenuButtonSoundStream());
            this.boundary = new Boundary(new Dimension(theView.getMatchZone().getWidth(), theView.getMatchZone().getHeight()));
            this.player1 = new RacketImpl(GameConstant.RACKET_ONE_POSITION_X, GameConstant.RACKET_POSITION_Y, GameConstant.RACKET_WIDTH, GameConstant.RACKET_HEIGHT, this.boundary);
            this.player2 = new RacketImpl(GameConstant.RACKET_TWO_POSITION_X, GameConstant.RACKET_POSITION_Y, GameConstant.RACKET_WIDTH, GameConstant.RACKET_HEIGHT, this.boundary);
            this.ballModel = new BallImpl(new Dimension(this.theView.getMatchZone().getWidth(), this.theView.getMatchZone().getHeight()), GameConstant.BALL_DIAMETER);
            ball = new BallAgent(ballModel, theView.getMatchZone().getBall(), player1, player2, this, theView.getMatchZone());
            result = theView.getMatchZone().showGameModeBox();
            if (result != GameConstant.VALUE_NOT_SET) {
                theModel.setPlayer1Name(theView.getMatchZone().showPlayerNameBox(1));
                if (result == 0) {
                    theModel.setPlayer2Name(theView.getMatchZone().showPlayerNameBox(2));
                    this.rAgent = Optional.empty();
                    this.move = new MoveImpl(player1, player2, theView);
                } else {
                    result = theView.getMatchZone().showDifficultyBox(); 
                    if (result != GameConstant.VALUE_NOT_SET) {
                        theModel.setPlayer2Name(GameConstant.DEFAULT_P2_NAME);
                        this.move = new MoveImpl(player1, theView);
                        if (result == 0) {
                            this.rAgent = Optional.of(new RacketAgent(this.ballModel, this.player2, this.theView, GameConstant.WAITING_TIME_IA_NORMAL));
                        } else {
                            this.rAgent = Optional.of(new RacketAgent(this.ballModel, this.player2, this.theView, GameConstant.WAITING_TIME_IA_HARD));
                        }
                    }
                }
                theModel.resetScore();
                goToPanel(theView.getStartView().getName(), theView.getGameView().getName());
                theView.getMatchZone().initializeMatchGraphics();
                theView.getMatchZone().setScore(theModel.getScore1(), theModel.getScore2());
                theModel.startMatch(); /*timer*/
                ball.start();
                this.move.start();
                this.rAgent.ifPresent(x -> x.start());
            }
        });
        theView.getStartView().addStatisticsButtonListener(e -> {
            ResourcesManagement.playSound(ResourcesManagement.getMenuButtonSoundStream());
            theView.getStatisticsView().setColumnsName();
            theView.getStatisticsView().fillTableModel();
            theView.getStatisticsView().applyFilling();
            goToPanel(theView.getStartView().getName(), theView.getStatisticsView().getName());
        });
        theView.getStartView().addOptionsButtonListener(e -> {
            ResourcesManagement.playSound(ResourcesManagement.getMenuButtonSoundStream());
            goToPanel(theView.getStartView().getName(), theView.getOptionsView().getName());
        });
        theView.getOptionsView().addColorConfirmListener(e -> {
            optManager.applyColorOptions();
        });
        theView.getOptionsView().addSoundStateChangeListener(e -> {
            optManager.applySoundOptions();
        });
        theView.getOptionsView().addMaxScoreSwitchChangeListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                theView.getOptionsView().enableScoreSpinner();
                theView.getOptionsView().disableTimeSpinner();
                optManager.applyMatchOptions(theView.getOptionsView().getMaxScoreValue(), MatchTimer.DURATION_INFINITY);
            }
        });
        theView.getOptionsView().addMaxScoreValueChangeListener(e -> {
            optManager.applyMatchOptions(theView.getOptionsView().getMaxScoreValue(), MatchTimer.DURATION_INFINITY);
        });
        theView.getOptionsView().addTimerSwitchChangeListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                theView.getOptionsView().enableTimeSpinner();
                theView.getOptionsView().disableScoreSpinner();
                optManager.applyMatchOptions(GameConstant.VALUE_NOT_SET, theView.getOptionsView().getTimerValue());
            }
        });
        theView.getOptionsView().addTimerValueChangeListener(e -> {
            optManager.applyMatchOptions(GameConstant.VALUE_NOT_SET, theView.getOptionsView().getTimerValue());
        });




    }

    private void goToPanel(final String oldPanel, final String newPanel) {
        CardLayout cl = (CardLayout) (theView.getMainPane().getLayout());
        theModel.savePreviousPanelName(oldPanel);
        checkBarAndUpdateIt(newPanel);
        cl.show(theView.getMainPane(), newPanel);
    }
    private void goToPanel(final String newPanel) {
        CardLayout cl = (CardLayout) (theView.getMainPane().getLayout());
        checkBarAndUpdateIt(newPanel);
        cl.show(theView.getMainPane(), newPanel);
    }
    private void checkBarAndUpdateIt(final String newPanel) {
        if (newPanel.equals(theView.getStartView().getName())
                || newPanel.equals(theView.getGameView().getName())
                || newPanel.equals(theView.getPauseView().getName())) {
            theView.getMenuBar().setVisible(false);
        } else {
            JButton b = (JButton) theView.getMenuBar().getComponent(0);
            for (ActionListener al : b.getActionListeners()) {
                b.removeActionListener(al);
            }
            b.addActionListener(e -> {
                String s = theModel.getPreviousPanelName();
                if (newPanel.equals(theView.getStatisticsView().getName())) {
                    theView.getStatisticsView().removeTable();
                }
                //System.out.println("il precedente e' :"+s);
                ResourcesManagement.playSound(ResourcesManagement.getMenuButtonSoundStream());
                this.goToPanel(s);
            });
            theView.getMenuBar().setVisible(true);
        }
    }
    /**
     * this method pauses the game. 
     * @param key is the key pressed
     */
    public final void pauseGame(final int key) {
        if (key == KeyEvent.VK_ESCAPE) {
            pm.invokePauseMenu();
        }
    }
    /**
     * set upPlayer1 true or false.
     * @param b 
     */
    public final void setUpPlayer1(final boolean b) {
        this.move.setUpPlayer1(b);
    }
    /**
     * set downPlayer1 true or false.
     * @param b 
     */
    public final void setDownPlayer1(final boolean b) {
        this.move.setDownPlayer1(b);
    }
    /**
     * set upPlayer2 true or false.
     * @param b 
     */
    public final void setUpPlayer2(final boolean b) {
        this.move.setUpPlayer2(b);
    }
    /**
     * set downPlayer2 true or false.
     * @param b 
     */
    public final void setDownPlayer2(final boolean b) {
        this.move.setDownPlayer2(b);
    }

    /**
     * 
     * @author Jacopo Corina
     *
     */
    private final class PauseManager {
        private PauseManager() {
            theView.getPauseView().addQuitButtonListener(e -> {
                ResourcesManagement.playSound(ResourcesManagement.getMenuButtonSoundStream());
                quit();
            });
            theView.getPauseView().addResumeButtonListener(e -> {
                ResourcesManagement.playSound(ResourcesManagement.getMenuButtonSoundStream());
                resume();
            });
        }
        private void quit() {
            theModel.resetMatchTimer(); 
            ball.stopThread();
            move.stopThread();
            rAgent.ifPresent(x -> x.stopThread());
            goToPanel(theView.getStartView().getName());
        }
        private void pause() {
            theModel.pauseMatchTimer(); 
            ball.pauseThread();
            move.pauseThread();
            rAgent.ifPresent(x -> x.pauseThread());
            goToPanel(theView.getPauseView().getName());
        }
        private void resume() {
            theModel.resumeMatchTimer(); 
            ball.resumeThread();
            move.resumeThread();
            rAgent.ifPresent(x -> x.resumeThread());
            System.out.println("ripreso");
            goToPanel(theView.getGameView().getName());
        }
        public void invokePauseMenu() {
            if (!ball.hasStopped()) {
                pause();
            }
        }
    }

    private class OptionsManager {
        public void applyColorOptions() {
            COLORSTRINGS s = theView.getOptionsView().changingElement();
            System.out.println("Element combobox selected: " + s.toString());
            Color c = theView.getOptionsView().getChoosenColor();
            System.out.println("Color selected: " + c.toString());
            if (COLORSTRINGS.BallColor.equals(s)) {
                options.setBallColor(c);
            } else if (COLORSTRINGS.Player1Color.equals(s)) {
                options.setRacket1Color(c);
            } else if (COLORSTRINGS.Player2Color.equals(s)) {
                options.setRacket2Color(c);
            } else if (COLORSTRINGS.BackgroundColor.equals(s)) {
                options.setBackgroundColor(c);
            }
            theView.getMatchZone().setOptionsValues(options);
        }
        public void applySoundOptions() {
            options.setSoundEnabled(theView.getOptionsView().isSoundEnabled());
            ResourcesManagement.switchSound();
        }
        public void applyMatchOptions(final int score, final int time) {
            options.setMaxScore(score);
            options.setTimerSeconds(time);
            theModel.setMaximumScore(score);
            if (score == GameConstant.VALUE_NOT_SET) {
                theModel.setTimerObserver(GameController.this);
                theModel.setExpiringTimerObserver(GameController.this);
            } else {
                theModel.setTimerObserver(null);
                theModel.setExpiringTimerObserver(null);
            }
            theModel.setTimerValue(time);
            theView.getMatchZone().setOptionsValues(options);



        }
    }
    @Override
    public final void executeOnScoreUpdate(final int playerNumber) {
        int winner = GameConstant.VALUE_NOT_SET;
        if (playerNumber == 1) {
            theModel.addScorePlayer1();
        } else if (playerNumber == 2) {
            theModel.addScorePlayer2();
        }
        theView.getMatchZone().setScore(theModel.getScore1(), theModel.getScore2());
        winner = theModel.getWinnerScoreMode();
        if ((theModel.getWinnerScoreMode()) >= 0) {
            gameLoopEnd(winner);
        }
    }
    @Override
    public final void executeOnTimerUpdate(final long remainingTime) {
        theView.getMatchZone().showRemainingTime((int) (remainingTime / Utility.MSEC_CONST));
    }
    @Override
    public final void executeOnMatchTimerExpiration() {
        gameLoopEnd(theModel.getWinnerTimerMode());
    }
    private void gameLoopEnd(final int winner) {
        pm.quit();
        theView.getMatchZone().showWinner(winner);
        ResourcesManagement.saveScore(theModel.getScore());
    }
}
