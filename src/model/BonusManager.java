package model;

import java.awt.Dimension;
import java.awt.Point;
import java.awt.Rectangle;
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
        generateBonus();
    }
    
    public List<Bonus> getListBonus() {
        return this.listBonus;
    }
    
    private void setField(Boundary bound) {
        int quarter = bound.getXBoundLaneRight() / 4;
        int middle = bound.getXBoundLaneRight() / 2;
        int start = middle - quarter;
        int end = middle + quarter;
        this.field = new Rectangle(start, bound.getYBoundLaneUp(), end - start, bound.getYBoundLaneDown());
    }
    
    public void generateBonus() {
        Random rnd = new Random();
        //int x;
        //int y;
        int i = this.listBonus.size();
        while(i < this.numberOfBonus) {
            x = rnd.nextInt((int) this.field.getMaxX() - (int) this.field.getMinX()) + (int) this.field.getMinX();
            y = rnd.nextInt((int)this.field.getMaxY());
            if(listBonus.stream().anyMatch(bonus -> comparePosition(bonus.getPosition(), new Point(x,y)))) {
                System.out.println("Bonus generati troppo vicini");
                System.out.println("BONUS IN LIST: " + test);
                System.out.println("BONUS GENERATE: " + new Point(x,y));
            }
            else {
                listBonus.add(new BonusImpl(new Point(x,y),BonusType.SPEED,28));
                i++;
            }
            
           // listBonus.add(new BonusImpl(new Point(x,y),BonusType.SPEED,28));
            //i++;
        }
    }
    
    public Bonus getLastBonusCreated() {
        return this.listBonus.get(this.listBonus.size() - 1);
    }
    
    private boolean comparePosition(Point a, Point b) {
        this.test = a;
        return ((int) Math.abs(a.distance(b)) >= 0 && (int) Math.abs(a.distance(b)) <= 6);
    }
    
    public boolean removeBonus(Point bonusPoint) {
        return this.listBonus.remove(new BonusImpl(bonusPoint));
    }
    
    public static void main(String args[])
    {
        BonusManager bm = new BonusManager(30,new Boundary(new Dimension(100,50)));
        System.out.println(bm.getListBonus().size());
        bm.generateBonus();
        
    }
}
