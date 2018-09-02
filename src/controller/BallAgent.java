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

    public BallAgent(final Ball ballModel, final BallView ballView,final Racket racketOne, final Racket racketTwo,final ScoreUpdateObserver obs,final GraphicBonusShowObserver obs2) {

        this.ballModel = ballModel;
        this.ballView = ballView;
        this.stopped = false;
        this.obs = obs;
        this.graphicObs = obs2;

        bm = new BonusManager(GameConstant.MAX_BONUS,this.ballModel.getBound(),graphicObs);
        this.bm.generateExpectedMaximumBonus();
        this.bm.getGeneratedBonusList().forEach(x -> this.graphicObs.addBonus(x));

        collisionList = new ArrayList<>();
        collisionList.add(new BorderCollision(ballModel));
        collisionList.add(new ShapeCollision(ballModel,bm,racketOne,racketTwo));
        collisionList.add(new BonusCollision(ballModel,bm));

    }

    @SuppressWarnings("deprecation")
    public final void pauseThread() {
        stopped = true;
        this.bm.pauseAppliedBonus();
        this.bm.pauseBonusGeneratorTimers();
        this.suspend();
    }
    @SuppressWarnings("deprecation")
    public final void resumeThread() {
        stopped = false;
        this.bm.resumeAppliedBonus();
        this.bm.resumeBonusGeneratorTimers();
        this.resume();
    }
    @SuppressWarnings("deprecation")
    public final void stopThread() {
        stopped = true;
        this.bm.stopBonusGeneratorTimers();
        this.bm.deleteAllAppliedBonus();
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
                    ResourcesManagement.playSound(ResourcesManagement.getBonusHitSoundPath());
                    graphicObs.showHitBonusDescription(((BonusCollision) collisionList.get(2)).getHitBonusType().get());
                    graphicObs.removeBonus(collisionList.get(2).getCollisionPoint().get());
                    this.bm.deleteGeneratedBonus(collisionList.get(2).getCollisionPoint().get());
                    this.bm.startNewBonusGeneration();
                }
                graphicObs.applyBallVisibility(this.ballModel.getBallVisibility());
                this.ballView.drawBall(ballModel.getX(), ballModel.getY(), ballModel.getRadius());

            }
            else {
                ResourcesManagement.playSound(ResourcesManagement.getPlayerGoalSoundPath());
                this.bm.deleteAllAppliedBonus();
                this.graphicObs.showHitBonusDescription(BonusType.NONE);
                notifyScoreUpdate(ballModel.getNewPointTo());
                ballModel.resetHasScore();
                ballModel.changeXDirection();
                ballModel.restoreOriginalPosition();
                ballModel.randomizeSpeed();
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


}
