package src.utilities;

import java.awt.Font;
import java.awt.FontFormatException;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Random;

/**
 * This class contains some utility functions.
 * @author Jacopo Corina
 *
 */
public class Utility {
    private Utility() {

    }
    public static final int MSEC_CONST = 1000;
    /**
     * Allows to load a font from file
     * @param inputStream The path of the font to load
     * @return The font object
     */
    public static Font fontLoader(InputStream inputStream) {
        Font font = null;
        try {
        
            font = Font.createFont(Font.TRUETYPE_FONT,inputStream);
            font = font.deriveFont(Font.PLAIN,50);

        } catch (IOException|FontFormatException e) {
            //JOptionPane.showMessageDialog(null,e.getMessage());
        }
        return font;
    }
    /**
     * Generates a random integer between min (inclusive) and max (inclusive).
     * @param min
     * @param max
     * @return a random number included in the given range
     */
    public static int getRandomNumberInRange(int min, int max) {

        if (min >= max) {
            throw new IllegalArgumentException("max must be greater than min");
        }

        Random r = new Random();
        return r.nextInt((max - min) + 1) + min;
    }


}
