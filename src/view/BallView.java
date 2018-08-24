package view;

import java.awt.geom.Ellipse2D;
import java.lang.reflect.InvocationTargetException;

import javax.swing.SwingUtilities;

public class BallView {
    private Ellipse2D ball;
    private MatchZone game;
    
    public BallView(MatchZone matchZone) {
        this.ball = new Ellipse2D.Double();
        this.game = matchZone;
    }
    
    public void drawBall(int ballX,int ballY, int radius) {
        this.ball.setFrame(ballX, ballY, radius, radius);
        game.moveBall();
     
      
    }
    
    public Ellipse2D getInstance() {
        return this.ball;
    }
}

