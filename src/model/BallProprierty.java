package model;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import utilities.Utility;
/**
 * The Class BallProprierty.
 */
public class BallProprierty {
    /** The speed. */
    private List<Integer> speed;
    /** The visibility. */
    private boolean visibility;

    /**
     * Instantiates a new ball proprierty.
     */
    public BallProprierty() {
        speed = IntStream.rangeClosed(1, 2).boxed().collect(Collectors.toList());
        visibility = true;
        randomizeSpeed();
    }
    /**
     * Instantiates a new ball proprierty.
     *
     * @param speedX the speed X
     * @param speedY the speed Y
     */
    public BallProprierty(final int speedX, final int speedY) {
        this();
        setSpeed(speedX, speedY);
    }

    /**
     * Gets the speed.
     *
     * @return the speed
     */
    public List<Integer> getSpeed() {
        // return Collections.unmodifiableList(this.speed);
        return this.speed;
    }

    /**
     * Sets the speed.
     *
     * @param speedX the speed X
     * @param speedY the speed Y
     */
    public void setSpeed(final int speedX, final int speedY) {
        this.speed.set(0, speedX);
        this.speed.set(1, speedY);
    }
    /**
     * Randomize speed.
     */
    public void randomizeSpeed() {
        setSpeed( Utility.getRandomNumberInRange(GameConstant.BALL_MIN_SPEED_X, 
                GameConstant.BALL_MAX_SPEED_X), Utility.getRandomNumberInRange(GameConstant.BALL_MIN_SPEED_Y, 
                        GameConstant.BALL_MAX_SPEED_Y));
        System.out.println(speed);
    }
    /**
     * Make ball visible.
     */
    public void makeBallVisible() {
        this.visibility = true;
    }
    /**
     * Make ball invisible.
     */
    public void makeBallInvisible() {
        this.visibility = false;
    }
    /**
     * Gets the visibility.
     *
     * @return the visibility
     */
    public boolean getVisibility() {
        return visibility;
    }
}
