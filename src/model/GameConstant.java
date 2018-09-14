package src.model;

import java.awt.Toolkit;

/**.
 * This class contains constants about the game
 * @author Jacopo Corina
 *
 */
/**
 * @author Luca Valentini
 *
 */

public final class GameConstant {
    private GameConstant() { }
    private static final int WIDTH = 1366;
    private static final int HEIGHT = 768;
    /**
     * 
     */
    public static final int GAME_LOOP_SLEEP_TIME = 20;

    public static final double CONSTANT_OF_PROPORTION_X = (Toolkit.getDefaultToolkit().getScreenSize().getWidth() / WIDTH);

    public static final double CONSTANT_OF_PROPORTION_Y = (Toolkit.getDefaultToolkit().getScreenSize().getHeight() / HEIGHT);

    public static final int RACKET_ONE_POSITION_X = (int) ((Toolkit.getDefaultToolkit().getScreenSize().getWidth() * 2) / 100);

    public static final int RACKET_TWO_POSITION_X = (int) ((Toolkit.getDefaultToolkit().getScreenSize().getWidth() * 98) /100);

    public static final int RACKET_POSITION_Y = (int) ((Toolkit.getDefaultToolkit().getScreenSize().getHeight() * 30) /100);

    public static final int RACKET_WIDTH = (int) ((Toolkit.getDefaultToolkit().getScreenSize().getWidth() / 100));

    public static final int RACKET_HEIGHT = (int) ((Toolkit.getDefaultToolkit().getScreenSize().getHeight() * 10) /100);


    /**
     * 
     */
    public static final int VALUE_NOT_SET = -1;
    /**
     * 
     */
    public static final String DEFAULT_P1_NAME = "P1";
    /**
     * 
     */
    public static final String DEFAULT_P2_NAME = "P2";
    /**
     * 
     */
    public static final int SPEED_BONUS_TIMER_INTERVAL = 1;
    /**
     * 
     */
    public static final int SPEED_BONUS_TIMER_DURATION = 5;
    /**
     * 
     */
    public static final double BLINKING_BONUS_TIMER_INTERVAL = 0.1;
    /**
     * 
     */
    public static final int BLINKING_BONUS_TIMER_DURATION = 2;

    public static final double SIZE_BONUS_TIMER_INTERVAL = 0.2; 

    public static final int SIZE_BONUS_TIMER_DURATION = 10; 

    public static final int MAX_TIME_BONUS_GENERATION = 15;

    public static final int DEFAULT_MATCH_TIMER_VALUE = 60;

    public static final int BALL_MAX_SPEED_X = (int) (10 * CONSTANT_OF_PROPORTION_X);

    public static final int BALL_MEDIUM_SPEED_X = (int) (7 * CONSTANT_OF_PROPORTION_X);

    public static final int BALL_MIN_SPEED_X = (int) (5 * CONSTANT_OF_PROPORTION_X);

    public static final int BALL_MIN_SPEED_Y = 0;

    public static final int BALL_MAX_SPEED_Y = (int) (15 * CONSTANT_OF_PROPORTION_Y);

    public static final int BONUS_SPEED_X = (int) (10 * CONSTANT_OF_PROPORTION_X);

    public static final int NUMBER_OF_SECTION_BAR = 3;

    public static final int MAX_ANGLE_BALL = (int) (17 * CONSTANT_OF_PROPORTION_X);

    public static final int MEDIUM_ANGLE_BALL = (int) (12 * CONSTANT_OF_PROPORTION_X);

    public static final int MIN_ANGLE_BALL = (int) (8 * CONSTANT_OF_PROPORTION_X);

    public static final int BALL_DIAMETER = (int) (28 * CONSTANT_OF_PROPORTION_X);
    /**
     * 
     */
    public static final int BONUS_DIAMETER = (int) (28 * CONSTANT_OF_PROPORTION_X);
    /**
     * 
     */
    public static final int SLIDING_CONSTANT = 4;

    public static final int MAX_BONUS = 7;

    /**
     * 
     */
    public static final int WAITING_TIME_PLAYER = 60;
    /**
     * 
     */
    public static final int WAITING_TIME_IA_NORMAL = GameConstant.WAITING_TIME_PLAYER - 15;

    public static final int WAITING_TIME_IA_HARD = GameConstant.WAITING_TIME_PLAYER/2;

    public static final int JOPTIONPANE_WIDTH = (int) ((Toolkit.getDefaultToolkit().getScreenSize().getWidth() * 20) / 100);

    public static final int JOPTIONPANE_HEIGHT = (int) ((Toolkit.getDefaultToolkit().getScreenSize().getHeight() * 5) / 100);

    
}
