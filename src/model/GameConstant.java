package model;

import java.awt.Toolkit;

/**
 * This class contains constants about the game
 * @author Jacopo Corina
 *
 */
public class GameConstant {
    private final static int WIDTH = 1366;
    
    public static final double COSTANT_OF_PROPORTION = (Toolkit.getDefaultToolkit().getScreenSize().getWidth() / WIDTH);
    
    public static final int VALUE_NOT_SET = -1;

    public static final String DEFAULT_P1_NAME = "P1";

    public static final String DEFAULT_P2_NAME = "P2";

    public static final int SPEED_BONUS_TIMER_INTERVAL = 1;

    public static final int SPEED_BONUS_TIMER_DURATION = 5;

    public static final double BLINKING_BONUS_TIMER_INTERVAL = 0.1;

    public static final int BLINKING_BONUS_TIMER_DURATION = 2;

    public final static int MAX_TIME_BONUS_GENERATION = 15;

    public final static int DEFAULT_MATCH_TIMER_VALUE = 60;

    public final static int BALL_MAX_SPEED_X = (int) (20 * COSTANT_OF_PROPORTION);

    public final static int BALL_MEDIUM_SPEED_X = (int) (15 * COSTANT_OF_PROPORTION);

    public final static int BALL_MIN_SPEED_X = (int) (10 * COSTANT_OF_PROPORTION);

    public final static int BALL_MIN_SPEED_Y = 0;

    public final static int BALL_MAX_SPEED_Y = (int) (20 * COSTANT_OF_PROPORTION);

    public final static int BONUS_SPEED_X = (int) (10 * COSTANT_OF_PROPORTION);

    public final static int NUMBER_OF_SECTION_BAR = 3;

    public final static int MAX_ANGLE_BALL = (int) (20 * COSTANT_OF_PROPORTION);

    public final static int MEDIUM_ANGLE_BALL = (int) (15 * COSTANT_OF_PROPORTION);

    public final static int MIN_ANGLE_BALL = (int) (10 * COSTANT_OF_PROPORTION);

    public static final int BALL_RADIUS = (int) (20 * COSTANT_OF_PROPORTION);

    public static final int BONUS_RADIUS = (int) (17 * COSTANT_OF_PROPORTION);

    public static final int SLIDING_CONSTANT = 4;

    public static final int WAITING_TIME_PLAYER = 70;
}
