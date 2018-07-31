package view;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.swing.*;

import controller.GameController;
import sun.java2d.loops.FillRect;
import utilities.Utility;

public class GameView extends JPanel {
	private int width;
	private int height;
	private Rectangle racket1;
	private boolean start = true;
	@Override
	public void paintComponent(Graphics g) {
		this.setFocusable(true);
		this.requestFocus();
		Graphics2D g2 = (Graphics2D) g;
		super.paintComponent(g2);
		if(start) {
		    width=(int) Utility.getFrameDimension(this).getWidth();
			height=(int) Utility.getFrameDimension(this).getHeight();
			racket1=DrawRect.drawRacket((width*2)/100, (height*30)/100,(width*1)/100 , (height*30)/100);
			start=false;
		}
		g2.setColor(Color.blue);
		g2.fill(racket1);
	}

	public String getName() {
		return "GAMEVIEW";
	}
	public void addMovePlayerListener(KeyListener l) {
        this.addKeyListener(l);
    }
	public void movePlayer() {
		Point p = new Point();
		p.setLocation(racket1.getX(), racket1.getY()+height/100);
		this.racket1.setLocation(p);
		//this.racket1.translate((int)racket1.getX(), (int)racket1.getY()+1);
		repaint();
	}
}

