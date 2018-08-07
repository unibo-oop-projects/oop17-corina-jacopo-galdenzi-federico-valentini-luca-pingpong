package controller;

import java.awt.CardLayout;
import java.awt.Dimension;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.Optional;

import javax.swing.*;
import model.GameModel;
import model.OptionsValues;
import model.Racket;
import model.RacketImpl;
import model.TimerObserver;
import resources.ResourcesManagement;
import utilities.Utility;
import view.Application;
import view.BallView;
import model.BallAgent;
import model.BallImpl;

public class GameController implements TimerObserver{
	private Application theView;
	private GameModel theModel;
	private BallImpl ballModel;
    private boolean hasStopped;
    private BallAgent ball;
	private MyKeyEvent event;
	private Racket player1;
	private OptionsValues options;
	public GameController(Application theView) {
		this.theView = theView;
		this.theModel = new GameModel(this);
		this.options = new OptionsValues();
		theView.getGameView().setOptionsValues(options);
		theView.getStartView().addPlayButtonListener(e ->{
			ResourcesManagement.playSound(ResourcesManagement.getMenuButtonSoundPath());
			this.event = new MyKeyEvent();
			this.theView.getGameView().addMovePlayerListener(event);
		    theModel.resetScore();
			this.ballModel = new BallImpl(new Dimension(800,600),450,250);
		    ball = new BallAgent(ballModel,theView.getGameView().getBall());
		    goToPanel(theView.getStartView().getName(),theView.getGameView().getName());
            ball.start();
			theModel.startMatch();
			theView.getGameView().setScore(theModel.getScore1(),theModel.getScore2());
		});
		theView.getStartView().addStatisticsButtonListener(e ->{
			ResourcesManagement.playSound(ResourcesManagement.getMenuButtonSoundPath());
			theView.getStatisticsView().setColumnsName();
			theView.getStatisticsView().fillTableModel();
			theView.getStatisticsView().applyFilling();
		    goToPanel(theView.getStartView().getName(),theView.getStatisticsView().getName());
		});
		theView.getStartView().addOptionsButtonListener(e ->{
			 goToPanel(theView.getStartView().getName(),theView.getOptionsView().getName());
		});
		theView.getOptionsView().addChangeListener(e ->{
			options.setRacket1Color(theView.getOptionsView().getChoosenColor());
			theView.getGameView().setOptionsValues(options);
		});
		
		
	}
	
	private void goToPanel(String oldPanel,String newPanel) {
		CardLayout cl = (CardLayout)(theView.getMainPane().getLayout());
		theModel.savePreviousPanelName(oldPanel);
		checkBarAndUpdateIt(newPanel);
		if(newPanel.equals(theView.getGameView().getName())) {
			this.player1 = new RacketImpl(this.theView.getGameView().getWidth()/100,(this.theView.getGameView().getHeight()*30)/100);
		}
	    cl.show(theView.getMainPane(),newPanel);
	   System.out.println(newPanel);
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
					System.out.println("il precedente e' :"+s);
					this.goToPanel(s);
				});	
				theView.getMenuBar().setVisible(true);;
			
			
		}

	}
	@Override
	public void update(long remainingTime) {
		theView.getGameView().showRemainingTime((int)(remainingTime/Utility.MSEC_CONST));
	}
	
	private void movePlayer(int key) {
		if(key == KeyEvent.VK_DOWN) {
			theView.getGameView().movePlayer(-1);
		}else if(key == KeyEvent.VK_UP) {
			theView.getGameView().movePlayer(1);
		}
		
	}
	private class PauseManager{
		private PauseManager() {
			theView.getPauseView().addQuitButtonListener(e ->{
				quit();
			});
			theView.getPauseView().addResumeButtonListener(e ->{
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
		public void invokePauseMenu(int key) {
			if(key == KeyEvent.VK_ESCAPE) {
				if(!ball.hasStopped()) {
					pause();
				}
			}
		}
	}
	
	private class MyKeyEvent implements KeyListener {
		PauseManager pm = new PauseManager();
		@Override
		public void keyPressed(java.awt.event.KeyEvent e) {
			pm.invokePauseMenu(e.getKeyCode());
			movePlayer(e.getKeyCode());
		}


		@Override
		public void keyReleased(java.awt.event.KeyEvent e) {
			
		}

		@Override
		public void keyTyped(java.awt.event.KeyEvent e) {
			
		}
	}
	private class OptionsManager{
		private OptionsManager() {
			
		}
	}

}
