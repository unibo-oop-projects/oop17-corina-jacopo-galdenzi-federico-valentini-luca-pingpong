package src.resources;
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;

import src.model.Score;
/**
 * 
 * @author Jacopo Corina
 * This class allows to manage resources(audio files,ecc...).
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
    private final static String FILE_SEPARATOR = "/";
    private final static String HOME_DIRECTORY = System.getProperty("user.home");
    private final static String MATCH_SCORES = "matchScores.obj";
   
    public static void switchSound() {
        if(soundOn == false) {
            soundOn = true;
        }
        else {
            soundOn = false; 
        }
    }
    private static InputStream buildResourceStream(String str) {
      
        InputStream s = ResourcesManagement.class.getClassLoader().getResourceAsStream("resources"+FILE_SEPARATOR+str);
      //  System.out.println(ResourcesManagement.class.getResource(FILE_SEPARATOR+"resources"+FILE_SEPARATOR+str).getPath());
        return s;
    }
    /**
     * 
     * @return The path of the choosen font
     */
    public static InputStream getCustomFontStream() {
        return buildResourceStream(CUSTOM_FONT);
                
    }
    /**
     * 
     * @return The path of the button click sound
     */
    public static InputStream getMenuButtonSoundStream() {
        return buildResourceStream(MENU_BUTTONS_SOUND);
                
    }
    /**
     * 
     * @return The path of the racket hit sound
     */
    public static InputStream getRacketHitSoundStream() {
        return buildResourceStream(RACKET_HIT_SOUND);
                
    }
    /**
     * 
     * @return The path of the border hit sound
     */
    public static InputStream getBorderHitSoundStream() {
        return buildResourceStream(BORDER_HIT_SOUND);
               
    }
    /**
     * 
     * @return The path of the border hit sound
     */
    public static InputStream getBonusHitSoundStream() {
        return buildResourceStream(BONUS_HIT_SOUND);
             
    }
    /**
     * 
     * @return The path of the player gol sound
     */
    public static InputStream getPlayerGoalSoundStream() {
        return buildResourceStream(PLAYER_GOAL_SOUND);
               
    }
    /**
     * 
     * @return The path of the score history file
     */
    public static InputStream getScoreHistoryInputStream() { 
        try {
            return new FileInputStream(HOME_DIRECTORY+FILE_SEPARATOR+MATCH_SCORES);
        } catch (FileNotFoundException e) {
            return null;
        }
        
     //   return buildResourceStream(MATCH_SCORES);
               
    }
    public static OutputStream getScoreHistoryOutputStream() { 
        try {
            return new FileOutputStream(HOME_DIRECTORY+FILE_SEPARATOR+MATCH_SCORES);
        } catch (FileNotFoundException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
            return null;
        }
        
     //   return buildResourceStream(MATCH_SCORES);
               
    }
    /**
     * 
     * @param obj The object which has to be saved
     */
    public static void saveScore(Score obj) {
        new Serializer().saveScore(obj, getScoreHistoryInputStream());
    }
    /**
     * 
     * @return The scores saved previously
     */
    public static List<Score> getScoreHistory(){
        return new Serializer().getScoreHistory(getScoreHistoryInputStream());
    }

    /**
     * 				
     * @param path The path of the file to be played
     */
    public static void playSound(InputStream stream){
        if(soundOn) {
            new SoundPlayer(SoundPlayer.loadSound(stream));
        }
    }
}
