package src.resources;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

import src.model.Score;
/**
 * This class contains functions useful to save match scores
 * @author Jacopo Corina
 *
 */
public class Serializer {
    /**
     * Saves the score in the specified file.If already exists, the content is loaded,new score
     * is added an then saved.Otherwise,a new file is created with the score argument.
     * @param object The score to be saved
     * @param inputStream the path of the file
     * @param outputStream2 
     */
    public void saveScore(Score object,InputStream inputStream) {
        List<Score> list = null;
        ObjectOutputStream mainOutputStream = null;
        if(inputStream == null) {
            list = new ArrayList<>();
        }
        else {
            list = getScoreHistory(inputStream); 
            try {
                inputStream.close();
            } catch (IOException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
         }
        list.add(object);

        
      
        
        try {
            
            mainOutputStream = new ObjectOutputStream(ResourcesManagement.getScoreHistoryOutputStream());
            mainOutputStream.writeObject(list);          
            mainOutputStream.close();
            System.out.println("Object has been serialized");
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
       
    }

    @SuppressWarnings("unchecked")
    /**
     * 
     * @param filename Path of the file
     * @return List of scores saved
     */
    public List<Score> getScoreHistory(InputStream inputStream) {
        List<Score>list = null;
        if(inputStream != null) {
            try
            {  
                ObjectInputStream in = new ObjectInputStream(inputStream);          
                list = (List<Score>)in.readObject();	             
            }
    
            catch(IOException ex)
            {
                System.out.println(ex.getMessage());
                return null;
            }
    
            catch(ClassNotFoundException ex)
            {
                System.out.println(ex.getMessage());
            }
        
        }
        return list;
    }

}
