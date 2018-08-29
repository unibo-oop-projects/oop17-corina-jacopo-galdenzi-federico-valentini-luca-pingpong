package controller;

import java.awt.Point;
import java.util.Optional;

import model.Racket;
import utilities.Direction;
import view.View;

public class Move extends Thread{
    private Racket player1;
    private Optional<Racket> player2;
    private View theView;
    private boolean upPlayer1;
    private boolean downPlayer1;
    private boolean upPlayer2;
    private boolean downPlayer2;
    
    public Move(Racket player1,View theView) {
        this.player1 = player1;
        this.theView = theView;
        this.upPlayer1 = false;
        this.downPlayer1 = false;
        this.downPlayer2 = false;
        this.upPlayer2 = false;
        this.player2 = Optional.empty();
    }
    public Move(Racket player1,Racket player2, View theView) {
        this.player1 = player1;
        this.theView = theView;
        this.upPlayer1 = false;
        this.downPlayer1 = false;
        this.downPlayer2 = false;
        this.upPlayer2 = false;
        this.player2 = Optional.of(player2);
    }
    public void setUpPlayer1(boolean upPlayer1) {
        this.upPlayer1 = upPlayer1;
    }
    public void setDownPlayer1(boolean downPlayer1) {
        this.downPlayer1 = downPlayer1;
    }
    public void setDownPlayer2(boolean downPlayer2) {
        this.downPlayer2 = downPlayer2;
    }
    public void setUpPlayer2(boolean upPlayer2) {
        this.upPlayer2 = upPlayer2;
    }
    public void run() {
        while(true) {
            try {
                if(this.downPlayer1) {
                    Point p;
                    p = player1.move(Direction.DOWN);
                    theView.getMatchZone().movePlayer(p, 1);
                }
                if(this.upPlayer1) {
                    Point p;
                    p = player1.move(Direction.UP);
                    theView.getMatchZone().movePlayer(p, 1);
                }
                if(this.player2.isPresent() && this.downPlayer2) {
                    Point p;
                    Racket pl2 = player2.get();
                    p = pl2.move(Direction.DOWN);
                    theView.getMatchZone().movePlayer(p, 2);
                }
                if(this.player2.isPresent() && this.upPlayer2) {
                    Point p;
                    Racket pl2 = player2.get();
                    p = pl2.move(Direction.UP);
                    theView.getMatchZone().movePlayer(p, 2);
                }
                sleep(70);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
