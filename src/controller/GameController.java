package controller;

import java.awt.CardLayout;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.swing.*;

import model.GameModel;
import model.Racket;
import model.RacketImpl;
import utilities.Utility;
import view.Application;


public class GameController {
	private Application theView;
	private GameModel theModel;
	private MyKeyEvent event;
	private Racket player1;
	
	public GameController(Application theView) {
		this.theView = theView;
		this.theModel = new GameModel();
		theView.getStartView().addPlayButtonListener(e ->{
		    goToPanel(theView.getStartView().getName(),theView.getGameView().getName());
		});
		theView.getStartView().addStatisticsButtonListener(e ->{
		    goToPanel(theView.getStartView().getName(),theView.getStatisticsView().getName());
		});
		this.event = new MyKeyEvent();
		this.theView.getGameView().addMovePlayerListener(event);
		//this.player1 = new RacketImpl(this.theView.getGameView().getX(),this.theView.getGameView().getY());
	}
	
	private void goToPanel(String oldPanel,String newPanel) {
		CardLayout cl = (CardLayout)(theView.getMainPane().getLayout());
		theModel.savePreviousPanelName(oldPanel);
		checkBarAndUpdateIt(newPanel);
		if(newPanel.equals("GAMEVIEW")) {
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
		if(newPanel.equals(theView.getStartView().getName()) || newPanel.equals(theView.getGameView().getName())) {
			theView.getMenuBar().setVisible(false);
		}
		else {	
				JButton b = (JButton)theView.getMenuBar().getComponent(0);
				 for(ActionListener al : b.getActionListeners() ) {
				       b.removeActionListener( al );
				    }
				b.addActionListener(e ->{
					String s = 	theModel.getPreviousPanelName();
					System.out.println("il precedente e' :"+s);
					this.goToPanel(s);
				});	
				theView.getMenuBar().setVisible(true);
		}

	}
	public void movePlayer(int key) {
		if(key == KeyEvent.VK_DOWN) {
			theView.getGameView().movePlayer(-1);
		}else if(key == KeyEvent.VK_UP) {
			theView.getGameView().movePlayer(1);
		}
	}

	public class MyKeyEvent implements KeyListener {
		@Override
		public void keyPressed(java.awt.event.KeyEvent e) {
			movePlayer(e.getKeyCode());
			/*if(e.getKeyCode() == java.awt.event.KeyEvent.VK_UP){
		    }
		    if(e.getKeyCode() == java.awt.event.KeyEvent.VK_DOWN){ 
		    }*/
		}

		@Override
		public void keyReleased(java.awt.event.KeyEvent e) {
			System.out.println("released");
		}

		@Override
		public void keyTyped(java.awt.event.KeyEvent e) {
			System.out.println("typed");
		}

	}
}