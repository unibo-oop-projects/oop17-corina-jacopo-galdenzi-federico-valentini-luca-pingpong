package controller;

import java.util.ArrayList;
import java.util.List;
import model.Ball;
import model.BonusCollision;
import model.BonusManager;
import model.BonusType;
import model.BorderCollision;
import model.Collision;
import model.GameConstant;
import model.ShapeCollision;
import observerpattern.GraphicBonusShowObserver;
import observerpattern.ObservableGraphicBonusShow;
import observerpattern.ObservableScoreUpdate;
import observerpattern.ScoreUpdateObserver;
import model.Racket;
import resources.ResourcesManagement;
import view.BallView;
public class BallAgent extends Thread implements ObservableScoreUpdate,ObservableGraphicBonusShow,ThreadManagement{
    private boolean stopped;
    private Ball ballModel;
    private BallView ballView;
    private ScoreUpdateObserver obs;
    private List<Collision> collisionList;

    private BonusManager bm;
    private GraphicBonusShowObserver graphicObs;
    private boolean suspended;

    public BallAgent(final Ball ballModel, final BallView ballView,final Racket racketOne, final Racket racketTwo,final ScoreUpdateObserver obs,final GraphicBonusShowObserver obs2) {
        this.suspended = false;
        this.stopped = false;
        this.ballModel = ballModel;
        this.ballView = ballView;
        this.obs = obs;
        this.graphicObs = obs2;

        bm = new BonusManager(GameConstant.MAX_BONUS,this.ballModel.getProprierties().getBoundaryWindow(),graphicObs);
        this.bm.generateExpectedMaximumBonus();
        this.bm.getGeneratedBonusList().forEach(x -> this.graphicObs.addBonus(x));

        collisionList = new ArrayList<>();
        collisionList.add(new BorderCollision(ballModel));
        collisionList.add(new ShapeCollision(ballModel,bm,racketOne,racketTwo));
        collisionList.add(new BonusCollision(ballModel,bm));

    }

    public final void pauseThread() {
        suspended = true;
        this.bm.pauseAppliedBonus();
        this.bm.pauseBonusGeneratorTimers();
    }
    public final synchronized void resumeThread() {
        suspended = false;
        this.bm.resumeAppliedBonus();
        this.bm.resumeBonusGeneratorTimers();
        notify();
    }
    public final synchronized void stopThread() {
        stopped = true;
        this.bm.stopBonusGeneratorTimers();
        this.bm.deleteAllAppliedBonus();
        this.graphicObs.clearBonus();
        notify();
    }
    public final boolean hasStopped() {
        return stopped;
    }
    public final void run() {
  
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
                    ResourcesManagement.playSound(ResourcesManagement.getBonusHitSoundPath());
                    graphicObs.showHitBonusDescription(((BonusCollision) collisionList.get(2)).getHitBonusType().get());
                    graphicObs.removeBonus(collisionList.get(2).getCollisionPoint().get());
                    this.bm.deleteGeneratedBonus(collisionList.get(2).getCollisionPoint().get());
                    this.bm.startNewBonusGeneration();
                }
                graphicObs.applyBallVisibility(this.ballModel.getProprierties().getVisibility());
                this.ballView.drawBall(ballModel.getProprierties().getX(), ballModel.getProprierties().getY(), ballModel.getProprierties().getDiameter());

            }
            else {
                ResourcesManagement.playSound(ResourcesManagement.getPlayerGoalSoundPath());
                this.bm.deleteAllAppliedBonus();
                this.graphicObs.showHitBonusDescription(BonusType.NONE);
                notifyScoreUpdate(ballModel.getNewPointTo());
                ballModel.resetHasScore();
                ballModel.getProprierties().changeXDirection();
                ballModel.getProprierties().restoreOriginalPosition();
                ballModel.getProprierties().randomizeSpeed();
            }
            try {
                Thread.sleep(20);
                synchronized(this) {
                    if(suspended) {
                       wait();
                    }
                 }
            } catch(InterruptedException ex) {}
            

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


}
