package model;

import java.awt.event.KeyListener;

import controller.GameController;

public class MyKeyEvent implements KeyListener {
	GameController controller;
	public MyKeyEvent(GameController c) {
		controller = c;
	}
	@Override
	public void keyPressed(java.awt.event.KeyEvent e) {
		controller.movePlayer(e.getKeyCode());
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
