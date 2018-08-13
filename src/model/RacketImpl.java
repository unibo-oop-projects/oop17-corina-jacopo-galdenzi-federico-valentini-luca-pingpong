package model;

import java.awt.Point;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class RacketImpl implements Racket {
	private int width;		// properties of the paddle
	private int height;
	private Boundary boundary;
    private int x;
    private int y;
    public RacketImpl(int x,int y,int width,int height,Boundary b) {
    	this.width = width;
    	this.height = height;
    	this.x = x;
    	this.y = y;
    	this.boundary = b;
    	System.out.println(this.boundary.getYBoundLaneDown());
    }
    public Point move(int dir) {
        if (dir == -1) {        // up equivale al pulsante freccia in su
        	System.out.println(this.y+this.height);
        	if(this.y+this.height +this.height/50 >= this.boundary.getYBoundLaneDown()) {
        		this.y = this.boundary.getYBoundLaneDown()-this.height;
        	}
        	else{
        		this.y = this.y +this.height/50;
        	}
            return new Point(this.x, this.y);
        } else if (dir == 1) {
        	if(this.y - this.height/50 <= 0) {
        		this.y = 0;
        	}else {
        		this.y = this.y - this.height/50;
        	}
            return new Point(this.x, this.y);
        }
        return new Point(0, 0);		// this is an error
    }
	public int getX() {
		return x;
	}
	public int getY() {
		return y;
	}
}
