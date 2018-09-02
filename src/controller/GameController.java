package controller;

import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.KeyEvent;
import java.util.Optional;
import javax.swing.JButton;
import model.Ball;
import model.BallImpl;
import model.Boundary;
import model.GameConstant;
import model.GameModel;
import model.MatchTimer;
import model.OptionsValues;
import model.Racket;
import model.RacketImpl;
import observerpattern.ExpiringMatchTimerObserver;
import observerpattern.ScoreUpdateObserver;
import observerpattern.TimerObserver;
import utilities.Utility;
import view.OptionsView.COLORSTRINGS;
import view.OptionsView.IMAGESSTRINGS;
import view.View;
import resources.ResourcesManagement;
/**
 * This class represents the game controller
 * @author Jacopo Corina
 * 
 */
public class GameController implements TimerObserver,ExpiringMatchTimerObserver,ScoreUpdateObserver{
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
    public GameController(View theView) {
        this.theView = theView;
        this.options = new OptionsValues();
        this.optManager = new OptionsManager();
        this.theModel = new GameModel(this,this,options.getTimerSeconds(),options.getMaxScore());
        theView.getMatchZone().setOptionsValues(options);
        pm = new PauseManager();
        this.event = new MyKeyEvent(this);
        this.theView.getMatchZone().addMovePlayerListener(event);
        theView.getStartView().addPlayButtonListener(e ->{
            ResourcesManagement.playSound(ResourcesManagement.getMenuButtonSoundPath());
            this.boundary = new Boundary(new Dimension(theView.getMatchZone().getWidth(),theView.getMatchZone().getHeight()));
            this.player1 = new RacketImpl(GameConstant.RACKET_ONE_POSITION_X, GameConstant.RACKET_POSITION_Y, GameConstant.RACKET_WIDTH, GameConstant.RACKET_HEIGHT,this.boundary);
            this.player2 = new RacketImpl(GameConstant.RACKET_TWO_POSITION_X, GameConstant.RACKET_POSITION_Y, GameConstant.RACKET_WIDTH, GameConstant.RACKET_HEIGHT,this.boundary);
            
            this.ballModel = new BallImpl(new Dimension(this.theView.getMatchZone().getWidth(),this.theView.getMatchZone().getHeight()),GameConstant.BALL_RADIUS);
            ball = new BallAgent(ballModel,theView.getMatchZone().getBall(),player1,player2,this,theView.getMatchZone());
            if((result=theView.getMatchZone().showGameModeBox()) != GameConstant.VALUE_NOT_SET) {
                theModel.setPlayer1Name(theView.getMatchZone().showPlayerNameBox(1));
                if(result == 0) {
                    theModel.setPlayer2Name(theView.getMatchZone().showPlayerNameBox(2));
                    this.rAgent = Optional.empty();
                    this.move = new Move(player1, player2, theView);
                }
                else {
                    if((result=theView.getMatchZone().showDifficultyBox()) != GameConstant.VALUE_NOT_SET) {
                        theModel.setPlayer2Name(GameConstant.DEFAULT_P2_NAME);
                        this.move = new Move(player1,theView);
                        if(result == 0) {
                            this.rAgent=Optional.of(new RacketAgent(this.ballModel,this.player2,this.theView,GameConstant.WAITING_TIME_IA_NORMAL));
                        }
                        else {
                            this.rAgent=Optional.of(new RacketAgent(this.ballModel,this.player2,this.theView,GameConstant.WAITING_TIME_IA_HARD));  
                        }
                    }   
                }
                theModel.resetScore();
                goToPanel(theView.getStartView().getName(),theView.getGameView().getName());
                theView.getMatchZone().initializeMatchGraphics();
                theView.getMatchZone().setScore(theModel.getScore1(),theModel.getScore2());
                theModel.startMatch(); /*timer*/
                ball.start();
                this.move.start();
                this.rAgent.ifPresent(x -> x.start());
            }
        });
        theView.getStartView().addStatisticsButtonListener(e ->{
            ResourcesManagement.playSound(ResourcesManagement.getMenuButtonSoundPath());
            theView.getStatisticsView().setColumnsName();
            theView.getStatisticsView().fillTableModel();
            theView.getStatisticsView().applyFilling();
            goToPanel(theView.getStartView().getName(),theView.getStatisticsView().getName());
        });
        theView.getStartView().addOptionsButtonListener(e ->{
            ResourcesManagement.playSound(ResourcesManagement.getMenuButtonSoundPath());
            goToPanel(theView.getStartView().getName(),theView.getOptionsView().getName());
        });
        theView.getOptionsView().addColorChangeListener(e ->{
            optManager.applyColorOptions();
        });
        theView.getOptionsView().addSoundStateChangeListener(e ->{
            optManager.applySoundOptions();
        });
        theView.getOptionsView().addImageChangeListener(e ->{
            optManager.applyImagesOptions();
        });
        theView.getOptionsView().addMaxScoreSwitchChangeListener(e ->{
            if(e.getStateChange() == ItemEvent.SELECTED) {
                theView.getOptionsView().enableScoreSpinner();
                theView.getOptionsView().disableTimeSpinner();
                optManager.applyMatchOptions(theView.getOptionsView().getMaxScoreValue(),MatchTimer.DURATION_INFINITY);
            }
        });
        theView.getOptionsView().addMaxScoreValueChangeListener(e ->{
            optManager.applyMatchOptions(theView.getOptionsView().getMaxScoreValue(),MatchTimer.DURATION_INFINITY);
        });
        theView.getOptionsView().addTimerSwitchChangeListener(e ->{
            if(e.getStateChange() == ItemEvent.SELECTED) {
                theView.getOptionsView().enableTimeSpinner();
                theView.getOptionsView().disableScoreSpinner();
                optManager.applyMatchOptions(GameConstant.VALUE_NOT_SET, theView.getOptionsView().getTimerValue());
            }
        });
        theView.getOptionsView().addTimerValueChangeListener(e ->{
            optManager.applyMatchOptions(GameConstant.VALUE_NOT_SET, theView.getOptionsView().getTimerValue());
        });




    }

    private void goToPanel(String oldPanel,String newPanel) {
        CardLayout cl = (CardLayout)(theView.getMainPane().getLayout());
        theModel.savePreviousPanelName(oldPanel);
        checkBarAndUpdateIt(newPanel);
        cl.show(theView.getMainPane(),newPanel);
    }
    private void goToPanel(String newPanel) {
        CardLayout cl = (CardLayout)(theView.getMainPane().getLayout());
        checkBarAndUpdateIt(newPanel);
        cl.show(theView.getMainPane(),newPanel);
    }
    private void checkBarAndUpdateIt(String newPanel) {
        if(newPanel.equals(theView.getStartView().getName())
                || newPanel.equals(theView.getGameView().getName())
                || newPanel.equals(theView.getPauseView().getName())) {
            theView.getMenuBar().setVisible(false);
        }
        else {
            JButton b = (JButton)theView.getMenuBar().getComponent(0);
            for( ActionListener al : b.getActionListeners() ) {
                b.removeActionListener( al );
            }
            b.addActionListener(e ->{
                String s = 	theModel.getPreviousPanelName();
                if(newPanel.equals(theView.getStatisticsView().getName())) {
                    theView.getStatisticsView().removeTable();
                }
                //System.out.println("il precedente e' :"+s);
                ResourcesManagement.playSound(ResourcesManagement.getMenuButtonSoundPath());
                this.goToPanel(s);
            });	
            theView.getMenuBar().setVisible(true);
        }
    }


    public void pauseGame(int key) {
        if(key == KeyEvent.VK_ESCAPE) {
            pm.invokePauseMenu();
        }
    }
    public void setUpPlayer1(boolean b) {
        this.move.setUpPlayer1(b);
    }
    public void setDownPlayer1(boolean b) {
        this.move.setDownPlayer1(b);
    }
    public void setUpPlayer2(boolean b) {
        this.move.setUpPlayer2(b);
    }
    public void setDownPlayer2(boolean b) {
        this.move.setDownPlayer2(b);
    }

    /**
     * 
     * @author Jacopo Corina
     *
     */
    private class PauseManager{
        private PauseManager() {
            theView.getPauseView().addQuitButtonListener(e ->{
                ResourcesManagement.playSound(ResourcesManagement.getMenuButtonSoundPath());
                quit();
            });
            theView.getPauseView().addResumeButtonListener(e ->{
                ResourcesManagement.playSound(ResourcesManagement.getMenuButtonSoundPath());
                resume();
            });
        }
        private void quit() {
           /* ball.stopAgent();
            theModel.resetMatchTimer();*/
            theModel.resetMatchTimer(); /*timer*/
            ball.stopThread();
            move.stopThread();
            rAgent.ifPresent(x -> x.stopThread());
            goToPanel(theView.getStartView().getName());
        }
        private void pause() {
           /* ball.pauseThread();
            theModel.pauseMatchTimer();*/
            theModel.pauseMatchTimer();; /*timer*/
            ball.pauseThread();
            move.pauseThread();
            rAgent.ifPresent(x -> x.pauseThread());
            goToPanel(theView.getPauseView().getName());
        }
        private void resume() {
           /* goToPanel(theView.getGameView().getName());
            ball.resume();	
            theModel.resumeMatchTimer();*/
            theModel.resumeMatchTimer();; /*timer*/
            ball.resumeThread();
            move.resumeThread();
            rAgent.ifPresent(x -> x.resumeThread());
            goToPanel(theView.getGameView().getName());
        }
        public void invokePauseMenu() {
            if(!ball.hasStopped()) {
                pause();
            }

        }
    }

    private class OptionsManager {
        public void applyColorOptions() {
            COLORSTRINGS s = theView.getOptionsView().changingColor();
            Color c = theView.getOptionsView().getChoosenColor();
            if(COLORSTRINGS.BallColor.equals(s)){
                options.setBallColor(c);
            }else if(COLORSTRINGS.Player1Color.equals(s)){
                options.setRacket1Color(c);
            }
            else if(COLORSTRINGS.Player2Color.equals(s)) {
                options.setRacket2Color(c);
            }
            else if(COLORSTRINGS.BackgroundColor.equals(s)) {
                options.setBackgroundColor(c);
            }
            theView.getMatchZone().setOptionsValues(options);
        }
        public void applyImagesOptions() {
            IMAGESSTRINGS s = theView.getOptionsView().changingImage();
            Image m = null;
            if(IMAGESSTRINGS.BeachBall.equals(s)) {
                m = getImage(ResourcesManagement.getBeachBallImagePath());
            }else if(IMAGESSTRINGS.PoolBall.equals(s)){
                m = getImage(ResourcesManagement.getPoolBallImagePath());
            }
            else if(IMAGESSTRINGS.TennisBall.equals(s)) {
                m = getImage(ResourcesManagement.getTennisBallImagePath());
            }
            else {
                m = null;
            }
            options.setBallImage(m);
            theView.getMatchZone().setOptionsValues(options);
        }
        public void applySoundOptions() {
            options.setSoundEnabled(theView.getOptionsView().isSoundEnabled());
            ResourcesManagement.switchSound();
        }
        public void applyMatchOptions(int score,int time) {
            options.setMaxScore(score);
            options.setTimerSeconds(time);
            theModel.setMaximumScore(score);
            if(score == GameConstant.VALUE_NOT_SET) {
                theModel.setTimerObserver(GameController.this);
                theModel.setExpiringTimerObserver(GameController.this);
            }
            else {
                theModel.setTimerObserver(null);
                theModel.setExpiringTimerObserver(null);
            }
            theModel.setTimerValue(time);
            theView.getMatchZone().setOptionsValues(options);



        }
        private Image getImage(String path) {
            return Toolkit.getDefaultToolkit().getImage(path);
        }
    }
    @Override
    public void executeOnScoreUpdate(int playerNumber) {
        int winner = GameConstant.VALUE_NOT_SET;
        if(playerNumber == 1) {
            theModel.addScorePlayer1();
        }
        else if(playerNumber == 2) {
            theModel.addScorePlayer2();
        }
        theView.getMatchZone().setScore(theModel.getScore1(),theModel.getScore2());
        if((winner = theModel.getWinnerScoreMode()) >= 0) {
            gameLoopEnd(winner);
        }
    }
    @Override
    public void executeOnTimerUpdate(long remainingTime) {
        theView.getMatchZone().showRemainingTime((int)(remainingTime/Utility.MSEC_CONST));
    }
    @Override
    public void executeOnTimerExpiration() {
        gameLoopEnd(theModel.getWinnerTimerMode());
    }
    private void gameLoopEnd(int winner) {
        pm.quit();
        theView.getMatchZone().showWinner(winner);
        ResourcesManagement.saveScore(theModel.getScore());
    }
}
