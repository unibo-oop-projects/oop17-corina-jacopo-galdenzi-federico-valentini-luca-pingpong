package resources;

public class ResourcesManagement {
	public static final String CUSTOM_FONT= "Capture_it.ttf";
	public static String getResourceDirectory() {
		return System.getProperty("user.dir");
	}
	public static String getCustomFont() {
		return ResourcesManagement.getResourceDirectory()+
			   System.getProperty("file.separator")+
			   "resources"+
			   System.getProperty("file.separator")+
			   ResourcesManagement.CUSTOM_FONT;
	}
}
