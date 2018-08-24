package view;

import javax.swing.JMenuBar;
import javax.swing.JPanel;
/**
 * 
 * @author Jacopo Corina
 *
 */
public interface View {
    public JPanel getMainPane();
    public JMenuBar getMenuBar();
    public StartView getStartView();
    public GameView getGameView();
    public MatchZone getMatchZone();
    public StatisticsView getStatisticsView();
    public PauseView getPauseView();
    public OptionsView getOptionsView();
}
