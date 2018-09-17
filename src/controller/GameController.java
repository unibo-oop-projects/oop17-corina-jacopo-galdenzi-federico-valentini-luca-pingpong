package src.controller;

/**
 * 
 * @author Luca Valentini
 *
 */

public interface GameController {
   /**
    * 
    * @param key key pressed
    */
   void pauseGame(int key);
   /**
    * 
    * @param b true or false;
    */
   void setUpPlayer1(boolean b);
   /**
    * 
    * @param b true or false;
    */
   void setDownPlayer1(boolean b);
   /**
    * 
    * @param b true or false;
    */
   void setUpPlayer2(boolean b);
   /**
    * 
    * @param b true or false;
    */
   void setDownPlayer2(boolean b);

}
