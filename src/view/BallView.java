package src.view;

import java.awt.geom.Ellipse2D;

public class BallView {
    private Ellipse2D ball;
    private MatchZone game;

    public BallView(MatchZone matchZone) {
        this.ball = new Ellipse2D.Double();
        this.game = matchZone;
    }

    public void drawBall(int ballX,int ballY, int diameter) {
        this.ball.setFrame(ballX, ballY, diameter, diameter);
        game.moveBall();


    }

    public Ellipse2D getInstance() {
        return this.ball;
    }
}

