package view;
import java.awt.*;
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
        mainPane.add(startView,startView.getName());
        gameView = new GameView();
        gameView.setName("GAMEVIEW");
        mainPane.add(gameView,gameView.getName());
        statisticsView = new StatisticsView();
        statisticsView.setName("STATISTICSVIEW");
        mainPane.add(statisticsView,statisticsView.getName());
        pauseView = new PauseView();
        pauseView.setName("PAUSEVIEW");
        mainPane.add(pauseView,pauseView.getName());
        optionsView = new OptionsView();
        optionsView.setName("OPTIONSVIEW");
        mainPane.add(optionsView,optionsView.getName());
        new GameController(this);
        mainFrame.setVisible(true);
    }
    public static void main(String[] args) {
        new ViewManager();

    }
    public JPanel getMainPane() {
        return (JPanel) mainFrame.getContentPane();
    }
    public JMenuBar getMenuBar() {
        return this.mainFrame.getJMenuBar();
    }
    public StartView getStartView() {
        return startView;
    }
    public GameView getGameView() {
        return gameView;
    }
    public MatchZone getMatchZone() {
        return gameView.getMatchZone();
    }
    public StatisticsView getStatisticsView() {
        return statisticsView;
    }
    public PauseView getPauseView() {
        return pauseView;
    }
    public OptionsView getOptionsView() {
        return optionsView;
    }


}
