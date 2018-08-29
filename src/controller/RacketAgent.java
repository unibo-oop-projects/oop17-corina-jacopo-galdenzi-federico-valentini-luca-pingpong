package controller;

import java.awt.Point;

import model.Ball;
import model.Racket;
import utilities.Direction;
import view.View;

public class RacketAgent extends Thread{
    private boolean stopped;
    private Ball b;
    private Racket player2;
    private View theView;
    private Direction lastDirection;
    public RacketAgent(Ball ballModel,Racket player2,View v) {
        this.b = ballModel;
        this.player2 = player2;
        this.theView = v;
        this.lastDirection = Direction.UP;
    }
    public final boolean hasStopped() {
        return stopped;
    }
    public void run() {
        Point p;
        while (true) {
            try {
                if(b.getYDirection() == Direction.DOWN && Direction.DOWN == this.lastDirection && b.getY() - ((player2.getYDown() + player2.getYUp()) / 2) < 0) {}
                else if(b.getYDirection() == Direction.UP && Direction.UP== this.lastDirection && b.getY() - ((player2.getYDown() + player2.getYUp()) / 2) > 0) {}
                else if (b.getY() - ((player2.getYDown() + player2.getYUp()) / 2) > 0 ) {             //vai in una direzione, se hai  superato la pallina verifica se la direzione della pallina e' uguale all'ultimo movimento della racchetta
                    p = player2.move(Direction.DOWN);
                    this.lastDirection = Direction.DOWN;
                    theView.getMatchZone().movePlayer(p, 2);
                } else if (b.getY() - ((player2.getYDown() + player2.getYUp()) / 2) < 0){
                    p = player2.move(Direction.UP);
                    this.lastDirection = Direction.UP;
                    theView.getMatchZone().movePlayer(p, 2);
                }
                sleep(35);
            } catch (java.lang.NullPointerException e) {
                e.printStackTrace();
            }
            catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
