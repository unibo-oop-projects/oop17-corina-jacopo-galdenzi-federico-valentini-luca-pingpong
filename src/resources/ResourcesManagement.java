package resources;
import java.util.List;
import model.Score;
/**
 * 
 * @author Jacopo Corina
 * This class allows to manage resources(audio files,images,ecc...).
 *
 */
public class ResourcesManagement {
    private static boolean soundOn;;
    private ResourcesManagement() {
        soundOn = false;
    }

    private final static String CUSTOM_FONT= "Capture_it.ttf";
    private final static String MENU_BUTTONS_SOUND = "menuButtons.wav";
    private final static String PLAYER_GOAL_SOUND = "playerScore.wav";
    private final static String RACKET_HIT_SOUND = "racketHit.wav";
    private final static String BORDER_HIT_SOUND = "borderHit.wav";
    private final static String BONUS_HIT_SOUND = "bonusHit.wav";
    private final static String RESOURCES_DIRECTORY = "resources";
    private final static String MAIN_DIRECTORY = System.getProperty("user.dir");
    private final static String FILE_SEPARATOR = System.getProperty("file.separator");
    private final static String MATCH_SCORES = "matchScores.obj";
    private final static String POOL_BALL = "pool-ball.png";
    private final static String TENNIS_BALL = "tennis-ball.png";		
    private final static String BEACH_BALL = "beach-ball.png";
    /**
     * 
     * @return The path of the resource directory
     */
    public static void switchSound() {
        if(soundOn == false) {
            soundOn = true;
        }
        else {
            soundOn = false; 
        }
    }
    private static String getResourceDirectoryPath() {
        return MAIN_DIRECTORY+
                FILE_SEPARATOR+
                RESOURCES_DIRECTORY+
                FILE_SEPARATOR;
    }
    /**
     * 
     * @return The path of the choosen font
     */
    public static String getCustomFontPath() {
        return getResourceDirectoryPath()+
                CUSTOM_FONT;
    }
    /**
     * 
     * @return The path of the pool ball image
     */
    public static String getPoolBallImagePath() {
        return getResourceDirectoryPath() + 
                POOL_BALL;
    }
    /**
     * 
     * @return The path of the tennis ball image
     */
    public static String getTennisBallImagePath() {
        return getResourceDirectoryPath() + 
                TENNIS_BALL;
    }
    /**
     * 
     * @return The path of the beach ball image
     */
    public static String getBeachBallImagePath() {
        return getResourceDirectoryPath() + 
                BEACH_BALL;
    }
    /**
     * 
     * @return The path of the button click sound
     */
    public static String getMenuButtonSoundPath() {
        return getResourceDirectoryPath()+
                MENU_BUTTONS_SOUND;
    }
    /**
     * 
     * @return The path of the racket hit sound
     */
    public static String getRacketHitSoundPath() {
        return getResourceDirectoryPath()+
                RACKET_HIT_SOUND;
    }
    /**
     * 
     * @return The path of the border hit sound
     */
    public static String getBorderHitSoundPath() {
        return getResourceDirectoryPath()+
                BORDER_HIT_SOUND;
    }
    /**
     * 
     * @return The path of the border hit sound
     */
    public static String getBonusHitSoundPath() {
        return getResourceDirectoryPath()+
                BONUS_HIT_SOUND;
    }
    /**
     * 
     * @return The path of the player gol sound
     */
    public static String getPlayerGoalSoundPath() {
        return getResourceDirectoryPath()+
                PLAYER_GOAL_SOUND;
    }
    /**
     * 
     * @return The path of the score history file
     */
    public static String getScoreHistoryPath() {
        return getResourceDirectoryPath()+
                MATCH_SCORES;
    }
    /**
     * 
     * @param obj The object which has to be saved
     */
    public static void saveScore(Score obj) {
        new Serializer().saveScore(obj, getScoreHistoryPath());
    }
    /**
     * 
     * @return The scores saved previously
     */
    public static List<Score> getScoreHistory(){
        return new Serializer().getScoreHistory(getScoreHistoryPath());
    }

    /**
     * 				
     * @param path The path of the file to be played
     */
    public static void playSound(String path){
        if(soundOn) {
            new SoundPlayer(SoundPlayer.loadSound(path));
        }
    }
}
