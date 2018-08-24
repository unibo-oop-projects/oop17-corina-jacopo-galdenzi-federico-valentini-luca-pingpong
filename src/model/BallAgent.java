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
    private List<BonusGenerationTimer> bonusGenerationTimers;
    
    public BallAgent(final Ball ballModel, final BallView ballView,final Racket racketOne, final Racket racketTwo,final ScoreUpdateObserver obs,final GraphicBonusShowObserver obs2) {
        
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
   
	public final void pauseAgent() {
    	stopped = true;
    	this.ballModel.pauseAppliedBonus();
    	this.pauseBonusGeneratorTimers();
    	this.suspend();
    }
    public final void resumeAgent() {
    	stopped = false;
    	this.ballModel.resumeAppliedBonus();
    	this.resumeBonusGeneratorTimers();
    	this.resume();
    }
    public final void stopAgent() {
    	stopped = true;
    	this.stopBonusGeneratorTimers();
    	this.ballModel.deleteAllAppliedBonus();
    	this.graphicObs.clearBonus();
    	this.resume();
    }
    public final boolean hasStopped() {
		return stopped;
	}
    public final void run() {
        
        stopped = false;
        while(!hasStopped()) {
         
            if(!ballModel.hasScore()) {
                try {
                    collisionList.forEach(c -> c.hasCollision());
                }catch (Exception ex ) {
                    ex.printStackTrace();
                }
                
                
                
                
                if (collisionList.stream().allMatch(c -> c.canMove())) {
                    this.ballModel.move();
                } 
                
                if(collisionList.get(0).getCollisionPoint().isPresent()) {
                    ResourcesManagement.playSound(ResourcesManagement.getBorderHitSoundPath());
                }
                if(collisionList.get(1).getCollisionPoint().isPresent()) {
                    ResourcesManagement.playSound(ResourcesManagement.getRacketHitSoundPath());
                }
                    if(collisionList.get(2).getCollisionPoint().isPresent()) {
                        Random rnd = new Random();
                        graphicObs.removeBonus(collisionList.get(2).getCollisionPoint().get());
                        this.bm.removeBonus(collisionList.get(2).getCollisionPoint().get());
                        int n =   rnd.nextInt(15)+1;
                        this.bonusGenerationTimers.add(new BonusGenerationTimer(Utility.MSEC_CONST,
                                                       n * Utility.MSEC_CONST, bm,graphicObs));
                    }
                graphicObs.applyBallVisibility(this.ballModel.getBallVisibility());
                this.ballView.drawBall(ballModel.getX(), ballModel.getY(), ballModel.getRadius());
               
            }
            else {
                ResourcesManagement.playSound(ResourcesManagement.getPlayerGoalSoundPath());
                notifyScoreUpdate(ballModel.getNewPointTo());
                ballModel.resetHasScore();
                ballModel.deleteAllAppliedBonus();
                ballModel.changeXDirection();
                ballModel.restoreOriginalPosition();
            }
            try {
                Thread.sleep(20);
            } catch(Exception ex) {}

        }
    }

    @Override
    public final void addObserver(final ScoreUpdateObserver s) {
        this.obs = s;
    }

    @Override
    public final void notifyScoreUpdate(final int playerNumber) {
        obs.executeOnScoreUpdate(playerNumber);
    }

    @Override
    public final void addGraphicBonusShowObserver(final GraphicBonusShowObserver obs) {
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
