package controller;

import java.awt.CardLayout;
import java.awt.Dimension;
import java.awt.Point;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.swing.*;

import model.Boundary;
import model.GameModel;
import model.Racket;
import model.RacketImpl;
import model.TimerObserver;
import resources.ResourcesManagement;
import utilities.Utility;
import view.Application;


public class GameController implements TimerObserver{
	private Application theView;
	private GameModel theModel;
	private MyKeyEvent event;
	private Racket player1;
	private Racket player2;
	private Boundary boundary;
	
	public GameController(Application theView) {
		this.theView = theView;
		this.theModel = new GameModel(this);
		theView.getStartView().addPlayButtonListener(e ->{
			ResourcesManagement.playSound(ResourcesManagement.getMenuButtonSoundPath());
			goToPanel(theView.getStartView().getName(),theView.getGameView().getName());
			this.event = new MyKeyEvent();
			this.theView.getGameView().addMovePlayerListener(event);
		    theModel.resetScore();
		    theModel.startMatch();
			theView.getGameView().setScore(theModel.getScore1(),theModel.getScore2());
			this.boundary = new Boundary(new Dimension(theView.getGameView().getWidth(),theView.getGameView().getHeight()));
			int width,height;
			width = this.theView.getGameView().getWidth();
			height = this.theView.getGameView().getHeight();
			this.player1 = new RacketImpl((width*2)/100, (height*30)/100,(width*1)/100,(height*30)/100,this.boundary);
			this.player2 = new RacketImpl((width*20)/100, (height*300)/100,(width*1)/100,(height*30)/100,this.boundary);
		});
		theView.getStartView().addStatisticsButtonListener(e ->{
			ResourcesManagement.playSound(ResourcesManagement.getMenuButtonSoundPath());
		    goToPanel(theView.getStartView().getName(),theView.getStatisticsView().getName());
		});
	}
	
	private void goToPanel(String oldPanel,String newPanel) {
		CardLayout cl = (CardLayout)(theView.getMainPane().getLayout());
		theModel.savePreviousPanelName(oldPanel);
		checkBarAndUpdateIt(newPanel);
	    cl.show(theView.getMainPane(),newPanel);
	   System.out.println(newPanel);
	}
	private void goToPanel(String newPanel) {
		CardLayout cl = (CardLayout)(theView.getMainPane().getLayout());
		checkBarAndUpdateIt(newPanel);
	    cl.show(theView.getMainPane(),newPanel);
	}
	private void checkBarAndUpdateIt(String newPanel) {
		if(newPanel.equals(theView.getStartView().getName()) || newPanel.equals(theView.getGameView().getName())) {
			theView.getMenuBar().setVisible(false);
		}
		else {	
				JButton b = (JButton)theView.getMenuBar().getComponent(0);
				 for( ActionListener al : b.getActionListeners() ) {
				       b.removeActionListener( al );
				    }
				b.addActionListener(e ->{
					String s = 	theModel.getPreviousPanelName();
					System.out.println("il precedente e' :"+s);
					this.goToPanel(s);
				});	
				theView.getMenuBar().setVisible(true);;
			
			
		}

	}
	public void movePlayer(int key) {
		if(key == KeyEvent.VK_S) {
			Point p = player1.move(-1);
			theView.getGameView().movePlayer(p);
		}else if(key == KeyEvent.VK_W) {
			Point p = player1.move(1);
			theView.getGameView().movePlayer(p);
		}
	}
	@Override
	public void update(long remainingTime) {
		theView.getGameView().showRemainingTime((int)(remainingTime/Utility.MSEC_CONST));
	}
	public class MyKeyEvent implements KeyListener {
		@Override
		public void keyPressed(java.awt.event.KeyEvent e) {
			movePlayer(e.getKeyCode());
		}

		@Override
		public void keyReleased(java.awt.event.KeyEvent e) {
		}

		@Override
		public void keyTyped(java.awt.event.KeyEvent e) {
		}
	}
}

	