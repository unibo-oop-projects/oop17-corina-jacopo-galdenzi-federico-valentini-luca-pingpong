package model;

import java.awt.Point;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class RacketImpl implements Racket {
	private int width;		// properties of the paddle
	private int height;
	
    private int x;
    private int y;
    public RacketImpl(int x,int y,int width,int height) {
    	this.width = width;
    	this.height = height;
    	this.x = x;
    	this.y = y;
    }
    public Point move(int dir) {
        if (dir == -1) {        // up equivale al pulsante freccia in su
        	this.y = this.y +this.height/50;
            return new Point(this.x, this.y);
        } else if (dir == 1) {
        	this.y = this.y - this.height/50;
            return new Point(this.x, this.y);
        }
        return new Point(-1, -1);
    }
}
