package model;

public interface Racket {
    public void pressed(int dir);
    public void released();
    public int getX();
    public int getY();
    public int getWidth();
    public int getHeight();
}
