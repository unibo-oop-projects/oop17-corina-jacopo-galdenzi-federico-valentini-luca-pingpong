package model;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;


import controller.GameController;

import view.BallView;
public class BallAgent extends Thread {
    private boolean stopped;
    private BallImpl ballModel;
    private BallView ballView;
    private RacketImpl racket;
    private List<Collision> collisionList;

    
    public BallAgent(BallImpl ballModel, BallView ballView,Racket racket) {
        collisionList = new ArrayList<>();
        collisionList.add(new CollisionBorder(ballModel));
        collisionList.add(new CollisionShape(ballModel,racket));
        this.ballModel = ballModel;
        this.ballView = ballView;
        this.stopped = false;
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
    	stopped = false;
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
                
                
                //System.out.println("BallModel: " + this.ballModel.getX() + ";" + this.ballModel.getY());
                
                
                this.ballView.drawBall(ballModel.getX(), ballModel.getY(), ballModel.getRadius());
            }
            else {
                stopped = true; 
            }
            try {
                Thread.sleep(200);
            } catch(Exception ex) {}

        }
    }
	
}
