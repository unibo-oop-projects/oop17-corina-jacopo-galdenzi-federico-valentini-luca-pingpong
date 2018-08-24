package model;

import java.awt.Point;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import utilities.Direction;

public class RacketImpl implements Racket {
	private int width;		// properties of the paddle
	private int height;
	private Boundary boundary;
    private int xUp;
    private int yUp;
    public RacketImpl(int x,int y,int width,int height,Boundary b) {
    	this.width = width;
    	this.height = height;
    	this.xUp = x;
    	this.yUp = y;
    	this.boundary = b;
    }
    public Point move(Direction dir) {
        if (dir == Direction.down) {        // up equivale al pulsante freccia in su
        	if (this.yUp + this.height + this.height / 4 >= this.boundary.getYBoundLaneDown()) {
        	    this.yUp = this.boundary.getYBoundLaneDown()-this.height;
        	} else {
        	    this.yUp = this.yUp + this.height/4;
        	}
            return new Point(this.xUp, this.yUp);
        } else if (dir == Direction.up) {
        	if (this.yUp - this.height / 4 <= 0) {
        		this.yUp = 0;
        	}else {
        		this.yUp = this.yUp - this.height/3;
        	}
            return new Point(this.xUp, this.yUp);
        }
        return new Point(-1, -1);		// this is an error
    }

    public int getXUp() {
	return xUp;
    }
    public int getYUp() {
        return yUp;
    }
    public int getYDown() {
        return this.yUp+this.height;
    }
    public int getXDown() {
        return this.xUp+this.width;
    }
    public int getHeight() {
        return this.height;
    }
}
