package controller;

import java.awt.CardLayout;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;

import javax.swing.*;

import model.GameModel;
import model.MyKeyEvent;
import model.Racket;
import model.RacketImpl;
import view.Application;


public class GameController {
	private Application theView;
	private GameModel theModel;
	private model.MyKeyEvent event;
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
		this.event = new MyKeyEvent(this);
		this.theView.getGameView().addMovePlayerListener(event);
		this.player1 = new RacketImpl();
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
	public void movePlayer(int key) {
		
		if(key == KeyEvent.VK_DOWN) {
			theView.getGameView().movePlayer();
			System.out.println("ooo");
		}
	}

}