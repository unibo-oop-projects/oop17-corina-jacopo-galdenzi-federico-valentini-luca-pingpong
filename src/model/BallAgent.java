package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.stream.Stream;

import javax.swing.JOptionPane;

import controller.GameController;
import resources.ResourcesManagement;
import utilities.Utility;
import view.BallView;
public class BallAgent extends Thread implements ObservableScoreUpdate,ObservableGraphicBonusShow{
    private boolean stopped;
    private Ball ballModel;
    private BallView ballView;
    private ScoreUpdateObserver obs;
    private List<Collision> collisionList;
    private BonusManager bm;
    private GraphicBonusShowObserver graphicObs;
    private List<Bonus> bonus;
    private List<BonusGenerationTimer> bonusGenerationTimers;
    
    public BallAgent(Ball ballModel, BallView ballView,Racket racketOne, Racket racketTwo,ScoreUpdateObserver obs,GraphicBonusShowObserver obs2) {
        
        this.ballModel = ballModel;
        this.ballView = ballView;
        this.stopped = false;
        this.obs = obs;
        this.graphicObs = obs2;
        
        bm = new BonusManager(5,this.ballModel.getBound());
        this.bm.generateExpectedMaximumBonus();
        this.bm.getListBonus().forEach(x -> this.graphicObs.addBonus(x));
        
        collisionList = new ArrayList<>();
        collisionList.add(new CollisionBorder(ballModel));
        collisionList.add(new CollisionShape(ballModel,racketOne,racketTwo));
        collisionList.add(new CollisionBonus(ballModel,this.bm.getListBonus()));
        
        bonusGenerationTimers = new ArrayList<>();
    }
   
	public void pauseAgent() {
    	stopped = true;
    	this.ballModel.pauseBonusApplied();
    	this.pauseBonusGeneratorTimers();
    	this.suspend();
    }
    public void resumeAgent() {
    	stopped = false;
    	this.ballModel.resumeBonusApplied();
    	this.resumeBonusGeneratorTimers();
    	this.resume();
    }
    public void stopAgent() {
    	stopped = true;
    	this.stopBonusGeneratorTimers();
    	this.ballModel.resumeBonusApplied(); /*they will destroy automatically*/
    	this.graphicObs.clearBonus();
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
                
                
                
                if (collisionList.stream().allMatch(c -> c.canMove())) 
                    this.ballModel.move(); 
                
                if(!collisionList.get(0).getCollisionPoint().isPresent())
                   ResourcesManagement.playSound(ResourcesManagement.getBorderHitSoundPath());
                if(!collisionList.get(1).getCollisionPoint().isPresent())
                        ResourcesManagement.playSound(ResourcesManagement.getRacketHitSoundPath());
                    if(collisionList.get(2).getCollisionPoint().isPresent()) {
                        Random rnd = new Random();
                        graphicObs.removeBonus(collisionList.get(2).getCollisionPoint().get());
                        this.bm.removeBonus(collisionList.get(2).getCollisionPoint().get());
                        int n =   rnd.nextInt(15)+1;
                        System.out.println(n);
                        this.bonusGenerationTimers.add(new BonusGenerationTimer(Utility.MSEC_CONST,
                                                       n * Utility.MSEC_CONST, bm,graphicObs));
                        
                       // this.bm.generateBonus();
                       // this.graphicObs.addBonus(this.bm.getLastBonusCreated());
                    }
                
                this.ballView.drawBall(ballModel.getX(), ballModel.getY(), ballModel.getRadius());
               
            }
            else {
                ResourcesManagement.playSound(ResourcesManagement.getPlayerGoalSoundPath());
                notifyScoreUpdate(ballModel.getNewPointTo());
                ballModel.resetHasScore();
                ballModel.restoreOriginalPosition();
            }
            try {
                Thread.sleep(20);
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

    @Override
    public void addGraphicBonusShowObserver(GraphicBonusShowObserver obs) {
        this.graphicObs = obs;
    }
    private void resumeBonusGeneratorTimers() {
        this.bonusGenerationTimers.forEach(x -> x.resume());
    }
    private void pauseBonusGeneratorTimers() {
        this.bonusGenerationTimers.forEach(x -> x.pause());
    }
    private void stopBonusGeneratorTimers() {
        this.bonusGenerationTimers.forEach(x -> x.cancel());
    }
	
}
