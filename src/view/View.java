package src.view;

import javax.swing.JMenuBar;
import javax.swing.JPanel;

/**
 * 
 * @author Jacopo Corina
 *
 */
public interface View {
    /**
     * 
     * @return
     */
    JPanel getMainPane();

    /**
     * 
     * @return
     */
    JMenuBar getMenuBar();

    /**
     * 
     * @return
     */
    StartView getStartView();

    /**
     * 
     * @return
     */
    GameView getGameView();

    /**
     * 
     * @return
     */
    MatchZone getMatchZone();

    /**
     * 
     * @return
     */
    StatisticsView getStatisticsView();

    /**
     * 
     * @return
     */
    PauseView getPauseView();

    /**
     * 
     * @return
     */
    OptionsView getOptionsView();
}
