package view;
import java.awt.*;
import java.util.Collections;

import javax.swing.*;
import controller.GameController;
/**
 * 
 * @author Jacopo Corina
 *
 */
public class ViewManager implements View {

    @SuppressWarnings("unused")
    private static final long serialVersionUID = 2936225451510853838L;
    private static final double WIDTH_PERC = 1;
    private static final double HEIGHT_PERC = 0.9;
    private JFrame mainFrame;
    private StartView startView;
    private GameView gameView;
    private StatisticsView statisticsView;
    private OptionsView optionsView;
    private PauseView pauseView;
    /**
     * 
     */
    public ViewManager() {
        final Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        mainFrame = new JFrame("PingPongGame");
        mainFrame.setSize((int) (screenSize.getWidth() * WIDTH_PERC), (int) (screenSize.getHeight() * HEIGHT_PERC));
        mainFrame.setLocationRelativeTo(null);
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.setResizable(false);
        JMenuBar bar = new JMenuBar();
        bar.add(new JButton("Go back"));
        bar.setVisible(false);
        mainFrame.setJMenuBar(bar);
        JPanel mainPane = this.getMainPane();
        mainPane.setLayout(new CardLayout());
        startView = new StartView();
        startView.setName("STARTVIEW");
        mainPane.add(startView, startView.getName());
        gameView = new GameView();
        gameView.setName("GAMEVIEW");
        mainPane.add(gameView, gameView.getName());
        statisticsView = new StatisticsView();
        statisticsView.setName("STATISTICSVIEW");
        mainPane.add(statisticsView, statisticsView.getName());
        pauseView = new PauseView();
        pauseView.setName("PAUSEVIEW");
        mainPane.add(pauseView, pauseView.getName());
        optionsView = new OptionsView();
        optionsView.setName("OPTIONSVIEW");
        mainPane.add(optionsView, optionsView.getName());
        new GameController(this);
        mainFrame.setVisible(true);
    }
    /**
     * 
     * @param args
     */
    public static void main(final String[] args) {
        final Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        final int sw = (int) screen.getWidth();
        final int sh = (int) screen.getHeight();
        for (final Object key: Collections.list(UIManager.getDefaults().keys())) {
            Object value = UIManager.get(key);
            if (value instanceof Font) {
                final Font origin = (Font) value;
                final float originalSize = origin.getSize();
                final float newSize = originalSize * sh / 800;
                final Font desired = origin.deriveFont(newSize);
                System.out.println(desired);
                UIManager.put(key, desired);
            }
        }
        new ViewManager();

    }
    @Override
    public final JPanel getMainPane() {
        return (JPanel) mainFrame.getContentPane();
    }
    @Override
    public final JMenuBar getMenuBar() {
        return this.mainFrame.getJMenuBar();
    }
    @Override
    public final StartView getStartView() {
        return startView;
    }
    @Override
    public final GameView getGameView() {
        return gameView;
    }
    @Override
    public final MatchZone getMatchZone() {
        return gameView.getMatchZone();
    }
    @Override
    public final StatisticsView getStatisticsView() {
        return statisticsView;
    }
    @Override
    public final PauseView getPauseView() {
        return pauseView;
    }
    @Override
    public final OptionsView getOptionsView() {
        return optionsView;
    }


}
