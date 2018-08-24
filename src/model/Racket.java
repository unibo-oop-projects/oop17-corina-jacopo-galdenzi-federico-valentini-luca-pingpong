package model;

import java.awt.Point;

public interface Racket {
    public Point move(int dir);
    public int getXUp();
    public int getYUp();
    public int getYDown();
    public int getXDown();
    public int getHeight();
}
