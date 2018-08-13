package model;

import java.awt.Point;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class RacketImpl implements Racket {
	private int width;		// properties of the paddle
	private int height;
	private Boundary boundary;
    private int xUp,xDown;
    private int yUp,yDown;
    public RacketImpl(int x,int y,int width,int height,Boundary b) {
    	this.width = width;
    	this.height = height;
    	this.xUp = x;
    	this.yUp = y;
    	this.xDown = this.xUp+width;
    	this.yDown = this.yUp+height;
    	this.boundary = b;
    }
    public Point move(int dir) {
        if (dir == -1) {        // up equivale al pulsante freccia in su
        	if(this.yUp+this.height +this.height/50 >= this.boundary.getYBoundLaneDown()) {
        		this.yUp = this.boundary.getYBoundLaneDown()-this.height;
        	}
        	else{
        		this.yUp = this.yUp +this.height/50;
        	}
            return new Point(this.xUp, this.yUp);
        } else if (dir == 1) {
        	if(this.yUp - this.height/50 <= 0) {
        		this.yUp = 0;
        	}else {
        		this.yUp = this.yUp - this.height/50;
        	}
            return new Point(this.xUp, this.yUp);
        }
        return new Point(0, 0);		// this is an error
    }

    public int getXUp() {
	return xUp;
    }
    public int getYUp() {
        return yUp;
    }
    public int getYDown() {
        return this.yDown;
    }
    public int getXDown() {
        return this.xDown;
    }
}
