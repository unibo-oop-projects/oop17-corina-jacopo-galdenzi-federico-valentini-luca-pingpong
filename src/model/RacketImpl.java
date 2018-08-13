package model;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class RacketImpl implements Racket {
	private int width;		// properties of the paddle
	private int height;		
	
    private int yMove;  // y == 1 upward movement ; y == -1 downward movement
    private int up;
    private int down;
    private int x;
    private int y;
    public RacketImpl(int width,int height) {
    	this.width = width;
    	this.height = height;
    	this.yMove = 0;
    }
    /*public RacketImpl(int x,int y) {
    	this.yMove = 0;
    	this.x = x;
    	this.y = y;
    }*/
    public void pressed(int dir) {
        if (dir == up) {        // up equivale al pulsante freccia in su
            this.yMove = 1;
        } else if (dir == down) {
            this.yMove = -1;
        }
    }
    public void released() {
        this.yMove = 0;
    }
    
    public int getX() {
        return this.x;
    }
    public int getY() {
        return this.y;
    }
    public int getWidth() {
        return this.width;
    }
    public int getHeight() {
        return this.height;
    }
    
    public void setPoint(int x, int y) {
        this.x = x;
        this.y = y;
    }
}
