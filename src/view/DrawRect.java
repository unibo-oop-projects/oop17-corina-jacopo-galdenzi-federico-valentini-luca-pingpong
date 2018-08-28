package view;

import java.awt.Rectangle;

public class DrawRect {
    public static Rectangle drawRacket(int RECT_X,int RECT_Y,int RECT_WIDTH,int RECT_HEIGHT) {
        Rectangle r = new Rectangle(RECT_X, RECT_Y, RECT_WIDTH, RECT_HEIGHT);
        return r;
    }
}