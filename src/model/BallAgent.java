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
    private ScoreUpdateObserver obs;
    private List<Collision> collisionList;

    
    public BallAgent(BallImpl ballModel, BallView ballView,Racket racketOne, Racket racketTwo,ScoreUpdateObserver obs) {
        collisionList = new ArrayList<>();
        collisionList.add(new CollisionBorder(ballModel));
        collisionList.add(new CollisionShape(ballModel,racketOne,racketTwo));
        this.ballModel = ballModel;
        this.ballView = ballView;
        this.stopped = false;
        this.obs = obs;
        System.out.println(racketTwo.getXUp());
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
                this.ballView.drawBall(ballModel.getX(), ballModel.getY(), ballModel.getRadius());
            }
            else {
                notifyScoreUpdate(ballModel.getNewPointTo());
                ballModel.resetHasScore();
                ballModel.restoreOriginalPosition();
                //stopped = true; 
            }
            try {
                Thread.sleep(70);
            } catch(Exception ex) {}

        }
    }

    @Override
    public void addObserver(ScoreUpdateObserver s) {
        this.obs = s;
    }

    @Override
    public void notifyScoreUpdate(int playerNumber) {
        obs.executeOnScoreUpdate(playerNumber);
    }
	
}
