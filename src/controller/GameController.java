package controller;

import java.awt.CardLayout;
import java.awt.Dimension;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;

import javax.swing.*;

import model.GameModel;
import view.Application;
import view.BallView;
import model.BallAgent;
import model.BallImpl;

public class GameController extends Thread {
	private Application theView;
	private GameModel theModel;
	private BallImpl ballModel;
	private boolean hasStopped;
	private BallAgent ball;
	public GameController(Application theView) {
		this.theView = theView;
		this.theModel = new GameModel();
		this.ballModel = new BallImpl(new Dimension(800,600),450,250);
		
		
		theView.getStartView().addPlayButtonListener(e ->{
		    goToPanel(theView.getStartView().getName(),theView.getGameView().getName());
		    ball = new BallAgent(ballModel,theView.getGameView().getBall());
		    ball.start();
		});
		theView.getStartView().addStatisticsButtonListener(e ->{
		    goToPanel(theView.getStartView().getName(),theView.getStatisticsView().getName());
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
		if(newPanel.equals(theView.getStartView().getName())) {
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
	
	
	
	private void movePlayer(KeyEvent event) {
		if(event.getKeyChar() == KeyEvent.VK_UP) {	//UP
			
		}else if(event.getKeyChar() == KeyEvent.VK_DOWN) {	//DOWN
			
		}
	}
	
	
	
	
}