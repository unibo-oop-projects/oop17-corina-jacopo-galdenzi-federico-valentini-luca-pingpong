package view;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.swing.*;

import controller.GameController;
import utilities.Utility;
import java.awt.geom.Ellipse2D;
public class GameView extends JPanel {
	private GameController controllerGame;

	private Rectangle racket1;
	private BallView ball;
	int width;
	int height;
	boolean primo = true;
	public GameView() {
	    this.ball = new BallView(this);
	}
	@Override
	public void paintComponent(Graphics g) {
	    
		Graphics2D g2 = (Graphics2D) g;
		super.paintComponent(g2);
		width = (int) Utility.getFrameDimension(this).getWidth();
		height = (int) Utility.getFrameDimension(this).getHeight();
		this.racket1 = DrawRect.drawRacket((width*2)/100, (height*30)/100,(width*1)/100 , (height*30)/100);
		if(primo) { 
		    this.ball.drawBall((width/2) - (28 / 2), (height/2) - (28 / 2), 28);
		    primo = false;
		}
		g2.fill(racket1);
		g2.fill(ball.getInstance());
	}

	public String getName() {
		return "GAMEVIEW";
	}
	public void moveRacket(){
		
	}
	public void moveBall() {
	    System.out.println("REPAINT DAL MOVEBALL");
	    repaint();
        }
	public BallView getBall() {
	    return this.ball;
	}
}

