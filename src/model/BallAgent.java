package model;
import controller.GameController;
import view.BallView;
public class BallAgent extends Thread {
    private boolean stopped;
    private BallImpl ballModel;
    private BallView ballView;
  
    
    public BallAgent(BallImpl ballModel, BallView ballView) {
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
        synchronized(this) {
	        stopped = false;
	        while(!hasStopped()) {
	            if(!ballModel.hasScore()) {
	              //  System.out.println("Model pallina: " + ballModel.getX() + ";" + ballModel.getY());
	                ballModel.move();
	                this.ballView.drawBall(ballModel.getX(), ballModel.getY(), 24);
	                
	            }
	            else {
	            
		               
		            
	            }
		        try {
		           Thread.sleep(5);
		         } catch(Exception ex) {}
	          }
        }
    }
	
}
