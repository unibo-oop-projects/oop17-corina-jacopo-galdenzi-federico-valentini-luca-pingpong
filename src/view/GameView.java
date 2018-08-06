package view;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.swing.*;

import controller.GameController;
import utilities.Utility;

public class GameView extends JPanel {
    private static final long serialVersionUID = 1L;
    private int width;
    private int height;
    private Rectangle racket1;
    private boolean start = true;
    private Rectangle hitbox;
	
	@Override
	public void paintComponent(Graphics g) {
            this.setFocusable(true);
            this.requestFocus();
            Graphics2D g2 = (Graphics2D) g;
            super.paintComponent(g2);
            if(start) {
                  width = this.getWidth();
                  height = this.getHeight();
                    racket1=DrawRect.drawRacket((width*2)/100, (height*30)/100,(width*1)/100 , (height*30)/100);
                    start=false;
                    System.out.println(height);
                    this.hitbox = new Rectangle(0, height, width, height);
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
	        public void movePlayer(int dir) {
	                Point p = new Point();
	                if(dir == -1) {
	                        if(this.hitbox.intersects(this.racket1)) {
	                                //p.setLocation(racket1.getX(), height-((height*30)/100));
	                        	System.out.println("ci entra");
	                        }else {
	                                p.setLocation(racket1.getX(), racket1.getY()+height/100);
	                                this.racket1.setLocation(p);
	                        }
	                }else {
	                        if(racket1.getY()-height/100 < 0) {
	                                //p.setLocation(racket1.getX(), 0);
	                        }else {
	                                p.setLocation(racket1.getX(), racket1.getY()-height/100);
	                                this.racket1.setLocation(p);
	                        }
	                }
	                //this.racket1.setLocation(p);
	                repaint();
	        }
}


