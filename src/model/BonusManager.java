package src.model;

import java.awt.Point;
import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

import src.observerpattern.ExpiringBonusTimerObserver;
import src.observerpattern.GraphicBonusShowObserver;
import src.utilities.Utility;
/**
 * 
 * @author Federico Galdenzi
 *
 */
public class BonusManager implements ExpiringBonusTimerObserver{
    private final List<Bonus> generatedBonusList;
    private final List<BonusStrategy> appliedBonusList;
    private List<BonusGenerationTimer> bonusGenerationTimers;
    private GraphicBonusShowObserver graphicObs;
    private final int numberOfBonus;
    private Rectangle field;
    private int x;
    private int y;
    /**
     * 
     * @param numberOfBonus
     * @param bound
     * @param obs
     */
    public BonusManager(int numberOfBonus, Boundary bound, GraphicBonusShowObserver obs) {
        generatedBonusList = new ArrayList<>();
        appliedBonusList = new ArrayList<>();
        bonusGenerationTimers = new ArrayList<>();
        this.setField(bound);
        this.numberOfBonus = numberOfBonus;       
        this.graphicObs = obs;
    }

    public List<Bonus> getGeneratedBonusList() {
        return this.generatedBonusList;
    }

    private void setField(Boundary bound) {
        int quarter = bound.getXBoundLaneRight() / 4;
        int middle = bound.getXBoundLaneRight() / 2;
        int start = middle - quarter;
        int end = middle + quarter;

        this.field = new Rectangle(start, 
                bound.getYBoundLaneUp(),
                end - start,
                bound.getYBoundLaneDown() - 2*GameConstant.BALL_DIAMETER);
    }

    public void generateExpectedMaximumBonus() { 
        int i = this.generatedBonusList.size();
        while(i < this.numberOfBonus) {
            if(generateBonus()) {
                i++;
            }
        }
    }
    public boolean generateBonus() {
        Random rnd = new Random();
        x = rnd.nextInt((int) this.field.getMaxX() - (int) this.field.getMinX()) + (int) this.field.getMinX();
        y = rnd.nextInt((int)this.field.getMaxY());

        if (this.generatedBonusList.size() == this.numberOfBonus || generatedBonusList.stream().anyMatch(bonus -> comparePosition(bonus.getPosition(), new Point(x,y)) == true)) {
            return false;
        }
        else {
            Bonus b;
            int random = Utility.getRandomNumberInRange(1, 10);
            if(random >= 1 && random <= 3) {
                b = new BonusImpl(new Point(x,y),BonusType.SPEED,GameConstant.BONUS_DIAMETER);
            }
            else if(random >= 4 && random <= 7)  {
                b = new BonusImpl(new Point(x,y),BonusType.BLINK,GameConstant.BONUS_DIAMETER); 
            }
            else { //if(random >= 8 && random <= 10) {
                b = new BonusImpl(new Point(x,y),BonusType.SIZE,GameConstant.BONUS_DIAMETER); 
            }
            generatedBonusList.add(b);
            return true;
        }
    }

    public Bonus getLastBonusCreated() {
        if(this.generatedBonusList.size() > 0) {
            return this.generatedBonusList.get(this.generatedBonusList.size() - 1);
        }
        return null;

    }

    private boolean comparePosition(Point a, Point b) {
        Rectangle e1, e2;
        e1 = new Rectangle(a.x, a.y, GameConstant.BONUS_DIAMETER, GameConstant.BONUS_DIAMETER);
        e2 = new Rectangle(b.x, b.y, GameConstant.BONUS_DIAMETER, GameConstant.BONUS_DIAMETER);
        return e1.intersects(e2);
        //  return ((int) Math.abs(a.distance(b)) >= 0 && (int) Math.abs(a.distance(b)) <= 6);
    }

    public boolean deleteGeneratedBonus(Point bonusPoint) {
        return this.generatedBonusList.remove(new BonusImpl(bonusPoint));
    }
    public void startNewBonusGeneration() {
        this.bonusGenerationTimers.add(new BonusGenerationTimer(Utility.MSEC_CONST,
                Utility.getRandomNumberInRange(1, GameConstant.MAX_TIME_BONUS_GENERATION) * Utility.MSEC_CONST, this,graphicObs));
    }

    public void addAppliedBonus(BonusStrategy bs) {
        this.appliedBonusList.add(bs);
    }

    public void deleteAppliedBonus(BonusStrategy bs) {
        this.appliedBonusList.remove(bs);
    }


    public void deleteAllAppliedBonus() {
        List<BonusStrategy> copyList = new ArrayList<>(this.appliedBonusList);
        copyList.forEach(x -> {
            x.cancelTimerBonus();
            x.resetBonus();
            this.deleteAppliedBonus(x);
        });
    }

    public void pauseAppliedBonus() {
        this.appliedBonusList.forEach(bonus -> bonus.pauseTimerBonus());
    }

    public void resumeAppliedBonus() {
        this.appliedBonusList.forEach(bonus -> bonus.resumeTimerBonus());
    }
    public List<BonusStrategy> getAppliedBonus() {
        return Collections.unmodifiableList(this.appliedBonusList);
    }
    public void resumeBonusGeneratorTimers() {
        this.bonusGenerationTimers.forEach(x -> x.resume());
    }
    public void pauseBonusGeneratorTimers() {
        this.bonusGenerationTimers.forEach(x -> x.pause());
    }
    public void stopBonusGeneratorTimers() {
        this.bonusGenerationTimers.forEach(x -> x.cancel());
    }

    @Override
    public void executeOnBonusExpiration(BonusStrategy bs) {
        this.deleteAppliedBonus(bs);
        this.graphicObs.showHitBonusDescription(BonusType.NONE);
    }




}
