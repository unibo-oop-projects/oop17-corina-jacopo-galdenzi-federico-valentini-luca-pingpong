package model;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import utilities.Utility;

public class BallProprierty {
    private List<Integer> speed;
    private boolean visibility;

    public BallProprierty() {
        speed = IntStream.rangeClosed(1,2).boxed().collect(Collectors.toList());
        visibility = true;
        randomizeSpeed();
    }
    public BallProprierty(int speedX, int speedY) {
        this();
        setSpeed(speedX,speedY);
    }

    public List<Integer> getSpeed() {
        // return Collections.unmodifiableList(this.speed);
        return this.speed;
    }

    public void setSpeed(int speedX, int speedY) {
        this.speed.set(0, speedX);
        this.speed.set(1, speedY);
    }
    public void randomizeSpeed() {
        setSpeed( Utility.getRandomNumberInRange(GameConstant.BALL_MIN_SPEED_X, 
                GameConstant.BALL_MAX_SPEED_X), Utility.getRandomNumberInRange(GameConstant.BALL_MIN_SPEED_Y, 
                        GameConstant.BALL_MAX_SPEED_Y));
        System.out.println(speed);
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
