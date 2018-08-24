package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Proprierty {
    private List<Integer> speed;
    private int x;
    private int y;
    private boolean visibility;
    
    public Proprierty(int speedX, int speedY) {
        speed = IntStream.rangeClosed(1,2).boxed().collect(Collectors.toList());
        setSpeed(speedX,speedY);
        visibility = true;
    }
    
    public List<Integer> getSpeed() {
       // return Collections.unmodifiableList(this.speed);
        return new ArrayList<Integer>(speed);
    }
    
    public void setSpeed(int speedX, int speedY) {
        this.speed.set(0, speedX);
        this.speed.set(1, speedY);
    }
    public void makeBallVisible() {
        this.visibility = true;
    }
    public void makeBallInvisible() {
        this.visibility = false;
    }
    public boolean getVisibility() {
        return visibility;
    }
}
