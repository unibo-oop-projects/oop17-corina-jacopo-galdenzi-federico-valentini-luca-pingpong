package model;
import view.BallView;
public class BallAgent extends Thread {
    private boolean hasStopped;
    private BallImpl ballModel;
    private BallView ballView;
    
    public BallAgent(BallImpl ballModel, BallView ballView) {
        this.ballModel = ballModel;
        this.ballView = ballView;
        this.hasStopped = false;
    }
    
    public void run() {
        
        hasStopped = false;
        while(!hasStopped) {
            if(!ballModel.getHasScore()) {
                System.out.println("Model pallina: " + ballModel.getX() + ";" + ballModel.getY());
                ballModel.move();
                this.ballView.drawBall(ballModel.getX(), ballModel.getY(), 25);
                
            }
            else {
                hasStopped = true; 
            }
            try {
                Thread.sleep(500);
            } catch(Exception ex) {}
        }
    }
}
