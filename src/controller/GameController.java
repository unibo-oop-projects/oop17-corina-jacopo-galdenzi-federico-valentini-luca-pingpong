package controller;

import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Image;
import java.awt.Point;
import java.awt.Toolkit;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.KeyStroke;

import model.Ball;
import model.BallAgent;
import model.BallImpl;
import model.Boundary;
import model.ExpiringTimerObserver;
import model.GameModel;
import model.MatchTimer;
import model.OptionsValues;
import model.Racket;
import model.RacketImpl;
import model.ScoreImpl;
import model.ScoreUpdateObserver;
import model.TimerObserver;
import utilities.Direction;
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
//commento di luca, aggiungere nel metodo costruttore di gameview le proprieta' della racchetta da disegnare
public class GameController implements TimerObserver,ExpiringTimerObserver,ScoreUpdateObserver{
    private View theView;
    private GameModel theModel;
    private BallImpl ballModel;
    private boolean hasStopped;
    private BallAgent ball;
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
        theView.getGameView().setOptionsValues(options);
        pm = new PauseManager();
        theView.getStartView().addPlayButtonListener(e ->{
            ResourcesManagement.playSound(ResourcesManagement.getMenuButtonSoundPath());
            if((result=theView.getGameView().showGameModeBox()) != -1) {
                theModel.setPlayer1Name(theView.getGameView().showPlayerNameBox(1));
                int width,height;
                width = this.theView.getGameView().getWidth();
                height = this.theView.getGameView().getHeight();
                this.boundary = new Boundary(new Dimension(theView.getGameView().getWidth(),theView.getGameView().getHeight()));
                this.player2 = new RacketImpl((width*98)/100,(height*30)/100,(width*1)/100 , (height*8)/100,this.boundary);
                this.ballModel = new BallImpl(new Dimension(this.theView.getGameView().getWidth(),this.theView.getGameView().getHeight()),20);
                this.event = new MyKeyEvent();
                this.theView.getGameView().addMovePlayerListener(event);
                if(result == 0) {
                    theModel.setPlayer2Name(theView.getGameView().showPlayerNameBox(2));
                    this.rAgent=Optional.empty();
                }
                else {
                    theModel.setPlayer2Name(ScoreImpl.DEFAULT_P2_NAME);
                    this.rAgent=Optional.of(new RacketAgent(this.ballModel,this.player2,this.theView));
                }
                this.player1 = new RacketImpl((width*2)/100, (height*30)/100,(width*1)/100 , (height*8)/100,this.boundary);
                //this.theView.getGameView().addMovePlayerListener(event2);
                theModel.resetScore();
                ball = new BallAgent(ballModel,theView.getGameView().getBall(),player1,player2,this);
                goToPanel(theView.getStartView().getName(),theView.getGameView().getName());
                ball.start();
                theModel.startMatch();
                if(this.rAgent.isPresent()) {
                    this.rAgent.get().start();
                }
                theView.getGameView().setScore(theModel.getScore1(),theModel.getScore2());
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
                optManager.applyMatchOptions(ScoreImpl.NOT_SET_MAX, theView.getOptionsView().getTimerValue());
            }
        });
        theView.getOptionsView().addTimerValueChangeListener(e ->{
            optManager.applyMatchOptions(ScoreImpl.NOT_SET_MAX, theView.getOptionsView().getTimerValue());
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


    private void manageKey(int key) {
        movePlayer(key);
        pauseGame(key);

    }
    private void pauseGame(int key) {
        if(key == KeyEvent.VK_ESCAPE || key == KeyEvent.VK_ENTER) {
            pm.invokePauseMenu();
        }
    }

    private void movePlayer(int key) {
        Point p;
        switch (key) {
        case KeyEvent.VK_S:
            p = player1.move(Direction.down);
            theView.getGameView().movePlayer(p,1);
            break;
        case KeyEvent.VK_W:
            p = player1.move(Direction.up);
            theView.getGameView().movePlayer(p,1);
            break;
        case KeyEvent.VK_DOWN:
            if(!rAgent.isPresent()) {
                p = player2.move(Direction.down);
                theView.getGameView().movePlayer(p,2);
            }
            break;
        case KeyEvent.VK_UP:
            if(!rAgent.isPresent()) {
                p = player2.move(Direction.up);
                theView.getGameView().movePlayer(p,2);
            }
            break;
        default:
            break;
        }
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
            ball.stopAgent();
            theModel.resetMatchTimer();
            goToPanel(theView.getStartView().getName());
        }
        private void pause() {
            ball.pauseAgent();
            theModel.pauseMatchTimer();
            goToPanel(theView.getPauseView().getName());
        }
        private void resume() {
            goToPanel(theView.getGameView().getName());
            ball.resumeAgent();	
            theModel.resumeMatchTimer();
        }
        public void invokePauseMenu() {
            if(!ball.hasStopped()) {
                pause();
            }

        }
    }

    private class MyKeyEvent extends KeyAdapter {
        private Set<Integer> l = new HashSet<Integer>();
        public synchronized void keyPressed(KeyEvent e){
            l.add(e.getKeyCode());
            Iterator<Integer> it = l.iterator();
            while(it.hasNext()) {
                int el = it.next();
                if(el != KeyEvent.VK_ESCAPE && el!=KeyEvent.VK_ENTER)
                    manageKey(el);
            }

        }
        @Override
        public synchronized void keyReleased(KeyEvent e) {
            l.remove(e.getKeyCode());
            manageKey(e.getKeyCode());

        }

        @Override
        public void keyTyped(java.awt.event.KeyEvent e) {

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
            theView.getGameView().setOptionsValues(options);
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
            theView.getGameView().setOptionsValues(options);
        }
        public void applySoundOptions() {
            options.setSoundEnabled(theView.getOptionsView().isSoundEnabled());
            ResourcesManagement.switchSound();
            theView.getGameView().setOptionsValues(options);
        }
        public void applyMatchOptions(int score,int time) {
            options.setMaxScore(score);
            options.setTimerSeconds(time);
            theModel.setMaximumScore(score);
            if(score == ScoreImpl.NOT_SET_MAX) {
                theModel.setTimerObserver(GameController.this);
                theModel.setExpiringTimerObserver(GameController.this);
            }
            else {
                theModel.setTimerObserver(null);
                theModel.setExpiringTimerObserver(null);
            }
            theModel.setTimerValue(time);
            theView.getGameView().setOptionsValues(options);



        }
        private Image getImage(String path) {
            return Toolkit.getDefaultToolkit().getImage(path);
        }
    }
	
	

    @Override
    public void executeOnScoreUpdate(int playerNumber) {
        if(playerNumber == 1) {
            theModel.addScorePlayer1();
        }
        else if(playerNumber == 2) {
            theModel.addScorePlayer2();
        }
        theView.getGameView().setScore(theModel.getScore1(),theModel.getScore2());
        if(theModel.getWinnerScoreMode() >= 0) {
            gameLoopEnd();
        }
    }
    @Override
    public void executeOnTimerUpdate(long remainingTime) {
            theView.getGameView().showRemainingTime((int)(remainingTime/Utility.MSEC_CONST));
    }
    @Override
    public void executeOnTimerExpiration() {
        gameLoopEnd();
        JOptionPane.showMessageDialog(null, theModel.getWinnerTimerMode());
        
    }
    private void gameLoopEnd() {
        ball.stopAgent();
        ResourcesManagement.saveScore(theModel.getScore());
        goToPanel(theView.getStartView().getName());
    }

}