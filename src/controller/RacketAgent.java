package controller;

import java.awt.Point;

import model.Ball;
import model.Racket;
import utilities.Direction;
import view.View;
/**
 * 
 */
public class RacketAgent extends Thread implements ThreadManagement{
    private Ball b;
    private Racket player2;
    private View theView;
    private Direction lastDirection;
    private int waitingTime;
    private boolean stop;
    /**
     * 
     * @param ballModel 
     * @param player2 
     * @param v 
     */
    public RacketAgent(final Ball ballModel, final Racket player2, final View v,final int waitingTime) {
        this.b = ballModel;
        this.player2 = player2;
        this.theView = v;
        this.lastDirection = Direction.UP;
        this.waitingTime = waitingTime;
        this.stop = false;
    }
    @Override
    public final void run() {
        Point p = null;
        while (!stop) {
            try {
                if (b.getYDirection() == Direction.DOWN && Direction.DOWN == this.lastDirection && b.getY() - ((player2.getYDown() + player2.getYUp()) / 2) < 0) {}
                else if (b.getYDirection() == Direction.UP && Direction.UP == this.lastDirection && b.getY() - ((player2.getYDown() + player2.getYUp()) / 2) > 0) {}
                else if (b.getY() - ((player2.getYDown() + player2.getYUp()) / 2) > 0) {
                    p = player2.move(Direction.DOWN);
                    this.lastDirection = Direction.DOWN;
                    theView.getMatchZone().movePlayer(p, 2);
                } else if (b.getY() - ((player2.getYDown() + player2.getYUp()) / 2) < 0){
                    p = player2.move(Direction.UP);
                    this.lastDirection = Direction.UP;
                    theView.getMatchZone().movePlayer(p, 2);
                }
                p = null;
                sleep(waitingTime);
            } catch (java.lang.NullPointerException e) {
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
    @SuppressWarnings("deprecation")
    @Override
    public void resumeThread() {
        this.resume();
    }
    @SuppressWarnings("deprecation")
    @Override
    public void pauseThread() {
        this.suspend();
    }
    @SuppressWarnings("deprecation")
    @Override
    public void stopThread() {
        this.stop = true;
        this.resume();
        
    }
}
