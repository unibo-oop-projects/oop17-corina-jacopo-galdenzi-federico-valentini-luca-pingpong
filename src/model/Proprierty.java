package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Proprierty {
    private List<Integer> speed;
    private boolean blinking;
    private boolean randomPath;
    
    public Proprierty(int speedX, int speedY) {
        speed = IntStream.rangeClosed(1,2).boxed().collect(Collectors.toList());
        setSpeed(speedX,speedY);
    }
    
    public List<Integer> getSpeed() {
       // return Collections.unmodifiableList(this.speed);
        return new ArrayList<Integer>(speed);
    }
    
    public void setSpeed(int speedX, int speedY) {
        this.speed.set(0, speedX);
        this.speed.set(1, speedY);
    }
}
