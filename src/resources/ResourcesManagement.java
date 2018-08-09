package resources;
import java.util.List;
import model.Score;

public class ResourcesManagement {
	private ResourcesManagement() {
		
	}
	
	private final static String CUSTOM_FONT= "Capture_it.ttf";
	private final static String MENU_BUTTONS_SOUND = "menuButtons.wav";
	private final static String RESOURCES_DIRECTORY = "resources";
	private final static String MAIN_DIRECTORY = System.getProperty("user.dir");
	private final static String FILE_SEPARATOR = System.getProperty("file.separator");
	private final static String MATCH_SCORES = "matchScores.obj";
	private final static String POOL_BALL = "pool-ball.png";
	private final static String TENNIS_BALL = "tennis-ball.png";		
	private final static String BEACH_BALL = "beach-ball.png";
	private static String getResourceDirectoryPath() {
		return MAIN_DIRECTORY+
			   FILE_SEPARATOR+
			   RESOURCES_DIRECTORY+
			   FILE_SEPARATOR;
	}
	
	public static String getCustomFontPath() {
		return getResourceDirectoryPath()+
			   CUSTOM_FONT;
	}
	public static String getPoolBallImagePath() {
		return getResourceDirectoryPath() + 
			   POOL_BALL;
	}
	public static String getTennisBallImagePath() {
		return getResourceDirectoryPath() + 
			   TENNIS_BALL;
	}
	public static String getBeachBallImagePath() {
		return getResourceDirectoryPath() + 
			   BEACH_BALL;
	}
	public static String getMenuButtonSoundPath() {
		return getResourceDirectoryPath()+
			   MENU_BUTTONS_SOUND;
	}
	public static String getScoreHistoryPath() {
		return getResourceDirectoryPath()+
			   MATCH_SCORES;
	}
	public static void saveScore(Score obj) {
		new Serializer().saveScore(obj, getScoreHistoryPath());
	}
	
	public static List<Score> getScoreHistory(){
		return new Serializer().getScoreHistory(getScoreHistoryPath());
	}
	
					
	public static void playSound(String path){
		new SoundPlayer(SoundPlayer.loadSound(path));
	}
}
