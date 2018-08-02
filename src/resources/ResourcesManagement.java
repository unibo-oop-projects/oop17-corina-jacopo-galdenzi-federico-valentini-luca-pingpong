package resources;

import java.io.File;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

public class ResourcesManagement {
	private ResourcesManagement() {
		
	}
	
	private final static String CUSTOM_FONT= "Capture_it.ttf";
	private final static String menuButtonsSound = "menuButtons.wav";
	private final static String resourcesDirectory = "resources";
	private final static String mainDirectory = System.getProperty("user.dir");
	private final static String fileSeparator = System.getProperty("file.separator");
	
	
	
	public static String getCustomFont() {
		return mainDirectory+
			   fileSeparator+
			   resourcesDirectory+
			   fileSeparator+
			   CUSTOM_FONT;
	}
	public static String getMenuButtonSound() {
		return mainDirectory+
			   fileSeparator+
			   resourcesDirectory+
			   fileSeparator+
			   menuButtonsSound;
	}
	
	
					
	public static void playSound(String path){
		try {
		
		// Open an audio input stream.           
		File soundFile = new File(path); //you could also get the sound file with an URL
		AudioInputStream audioIn = AudioSystem.getAudioInputStream(soundFile);              
		// Get a sound clip resource.
		Clip clip = AudioSystem.getClip();
		// Open audio clip and load samples from the audio input stream.
		clip.open(audioIn);
		clip.start();
		} catch (Exception e) {
		
		}
	}
}
