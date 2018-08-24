package model;

import java.awt.Point;

import utilities.Direction;

public interface Racket {
    public Point move(Direction dir);
    public int getXUp();
    public int getYUp();
    public int getYDown();
    public int getXDown();
    public int getHeight();
}
