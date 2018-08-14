package model;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;


import controller.GameController;

import view.BallView;
public class BallAgent extends Thread implements ObservableScoreUpdate{
    private boolean stopped;
    private BallImpl ballModel;
    private BallView ballView;
    private RacketImpl racket;
    private ScoreUpdateObserver obs;
    private List<Collision> collisionList;

    
    public BallAgent(BallImpl ballModel, BallView ballView,Racket racket,ScoreUpdateObserver obs) {
        collisionList = new ArrayList<>();
        collisionList.add(new CollisionBorder(ballModel));
        collisionList.add(new CollisionShape(ballModel,racket));
        this.ballModel = ballModel;
        this.ballView = ballView;
        this.stopped = false;
        this.obs = obs;
    }
   
	public void pauseAgent() {
    	stopped = true;
    	this.suspend();
    }
    public void resumeAgent() {
    	stopped = false;
    	this.resume();
    }
    public void stopAgent() {
    	stopped = true;
    	this.resume();
    }
    public boolean hasStopped() {
		return stopped;
	}
    public void run() {
        
        stopped = false;
        while(!hasStopped()) {
            if(!ballModel.hasScore()) {
                collisionList.forEach(c -> c.hasCollision());
                
                if (collisionList.stream().allMatch(c -> c.canMove())) {
                    this.ballModel.move(); 
                }
                
                
             //   System.out.println("BallModel: " + this.ballModel.getX() + ";" + this.ballModel.getY());
                
                
                this.ballView.drawBall(ballModel.getX(), ballModel.getY(), ballModel.getRadius());
            }
            else {
                notifyScoreUpdate(ballModel.getNewPointTo());
                ballModel.resetHasScore();
                ballModel.restoreOriginalPosition();
                //stopped = true; 
            }
            try {
                Thread.sleep(500);
            } catch(Exception ex) {}

        }
    }

    @Override
    public void addObserver(ScoreUpdateObserver s) {
        this.obs = s;
    }

    @Override
    public void notifyScoreUpdate(int playerNumber) {
        obs.updateScore(playerNumber);
    }
	
}
