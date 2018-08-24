package model;

import java.awt.Dimension;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Rectangle2D;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import org.omg.Messaging.SyncScopeHelper;

public class BonusManager {
    private final List<Bonus> listBonus;
    private final int numberOfBonus;
    private Rectangle field;
    private int x;
    private int y;
    private Point test;
    
    public BonusManager(int numberOfBonus, Boundary bound) {
        listBonus = new ArrayList<>();
        this.setField(bound);
        this.numberOfBonus = numberOfBonus;
        generateExpectedMaximumBonus();
    }
    
    public List<Bonus> getListBonus() {
        return this.listBonus;
    }
    
    private void setField(Boundary bound) {
        int quarter = bound.getXBoundLaneRight() / 4;
        int middle = bound.getXBoundLaneRight() / 2;
        int start = middle - quarter;
        int end = middle + quarter;
        this.field = new Rectangle(start, 
                                   bound.getYBoundLaneUp(),
                                   end - start,
                                   bound.getYBoundLaneDown() - 2*GameCostant.BALL_RADIUS);
    }
    
    public void generateExpectedMaximumBonus() {
        int i = this.listBonus.size();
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
        if(listBonus.stream().anyMatch(bonus -> comparePosition(bonus.getPosition(), new Point(x,y)))) {
            /*System.out.println("Bonus generati troppo vicini");
            System.out.println("BONUS IN LIST: " + test);
            System.out.println("BONUS GENERATE: " + new Point(x,y));*/
            return false;
        }
        else {
            Bonus b;
            if((rnd.nextInt(10)+1) % 2 == 0) {
                b = new BonusImpl(new Point(x,y),BonusType.SPEED,GameCostant.BONUS_RADIUS);
            }
            else {
                b = new BonusImpl(new Point(x,y),BonusType.HIDE,GameCostant.BONUS_RADIUS); 
            }
            listBonus.add(b);
            return true;
        }
    }
    
    public Bonus getLastBonusCreated() {
        if(this.listBonus.size() > 0) {
            return this.listBonus.get(this.listBonus.size() - 1);
        }
        return null;
   
    }
    
    private boolean comparePosition(Point a, Point b) {
        Rectangle e1, e2;
        e1 = new Rectangle(a.x, a.y, GameCostant.BONUS_RADIUS, GameCostant.BONUS_RADIUS);
        e2 = new Rectangle(b.x, b.y, GameCostant.BONUS_RADIUS, GameCostant.BONUS_RADIUS);
        return e1.intersects(e2);
      //  return ((int) Math.abs(a.distance(b)) >= 0 && (int) Math.abs(a.distance(b)) <= 6);
    }
    
    public boolean removeBonus(Point bonusPoint) {
        return this.listBonus.remove(new BonusImpl(bonusPoint));
    }
}
