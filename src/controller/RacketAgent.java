package controller;

import java.awt.Point;

import model.Ball;
import model.BallImpl;
import model.Racket;
import utilities.Direction;
import view.View;

public class RacketAgent extends Thread{
    private Ball b;
    private Racket player2;
    private View theView;
    public RacketAgent(Ball ballModel,Racket player2,View v) {
        this.b = ballModel;
        this.player2 = player2;
        this.theView = v;
    }
    public void run() {
        Point p = new Point(1, 1);
        while (true) {
            try {
                if (b.getY() - player2.getYUp() > 0) {
                    p = player2.move(Direction.down);
                    theView.getMatchZone().movePlayer(p, 2);
                } else {
                    p = player2.move(Direction.up);
                    theView.getMatchZone().movePlayer(p, 2);
                }
                try {
                    sleep(50);
                } catch(Exception ex) {}
            } catch (java.lang.NullPointerException e) {
                e.printStackTrace();
            }
        }
    }
}
