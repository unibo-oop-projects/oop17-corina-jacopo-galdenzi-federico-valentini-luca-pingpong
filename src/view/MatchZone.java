package view;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.Toolkit;
import java.awt.event.KeyListener;
import java.awt.geom.AffineTransform;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import model.Bonus;
import model.BonusType;
import model.GameConstant;
import model.OptionsValues;
import observerpattern.GraphicBonusShowObserver;
import utilities.ImageTool;
public class MatchZone extends JPanel implements GraphicBonusShowObserver{

    /**
     * 
     */
    private static final long serialVersionUID = 5264834999364124998L;
    private JLabel time;
    private JLabel score;
    private JLabel bonusDescription;
    private Rectangle racket1;
    private BallView ball;
    private boolean start = true;
    private Rectangle racket2;
    private OptionsValues opt;
    private double angle = 0.0;
    private List<BonusView> bonusList;
    private boolean isBallVisible = true;

    public MatchZone(final JLabel score,JLabel time,JLabel bonusDescription) {
        this.score = score;
        this.time = time;
        this.bonusDescription = bonusDescription;
        this.ball = new BallView(this);
        this.bonusList = new ArrayList<>();
    }
    @Override
    public void paintComponent(Graphics g) {        
        this.setFocusable(true);
        this.requestFocus();

        Graphics2D g2 = (Graphics2D) g;
        super.paintComponent(g2);

        if (start) {
            this.racket1 = new Rectangle(GameConstant.RACKET_ONE_POSITION_X, GameConstant.RACKET_POSITION_Y, GameConstant.RACKET_WIDTH, GameConstant.RACKET_HEIGHT);
            start = false;
            this.racket2 = new Rectangle(GameConstant.RACKET_TWO_POSITION_X, GameConstant.RACKET_POSITION_Y, GameConstant.RACKET_WIDTH, GameConstant.RACKET_HEIGHT);
        }
        bonusList.forEach(e -> {
            switch (e.getType()) {
            case SPEED:
                g2.setColor(Color.GREEN);
                break;
            case BLINK:
                g2.setColor(Color.MAGENTA);
                break;
            case SIZE:
                g2.setColor(Color.CYAN);
                break;
            default:
                break;
            }
            g2.fill(e.getInstance());
        });
        setBackground(opt.getBackgroundColor());
        g2.setColor(opt.getRacket1Color());
        g2.fill(racket1);
        g2.setColor(opt.getRacket2Color());
        g2.fill(racket2);
        if(opt.getBallImage() == null) {
            g2.setColor(opt.getBallColor());
            if(isBallVisible)
                g2.fill(this.ball.getInstance());
        }
        else {
            angle = ((angle+30.0)%360);
            java.awt.Image m = ImageTool.rotate(opt.getBallImage(),angle);
            AffineTransform t = new AffineTransform();
            t.translate(this.ball.getInstance().getX(), this.ball.getInstance().getY());
            t.scale(1, 1);
            if(isBallVisible)
                g2.drawImage(m, t, null);
        }   
        if(opt.getMaxScore() == GameConstant.VALUE_NOT_SET) {
            time.setVisible(true);
        }
        else {
            time.setVisible(false);
        }
    }
    public Rectangle getRacket2() {
        return racket2;
    }

    public void addMovePlayerListener(final KeyListener l) {
        this.addKeyListener(l);
    }
    public void movePlayer(Point p,int pl) {
        if (pl == 1) {
            this.racket1.setLocation(p);   
        } else if (pl == 2) {
            this.racket2.setLocation(p);
        }
        refresh();
        Toolkit.getDefaultToolkit().sync();
    }
    public Rectangle getRacket1() {
        return racket1;
    }
    public void showRemainingTime(int n) {
        SwingUtilities.invokeLater(() -> {
            time.setText(String.valueOf(n));
        });
    }
    public void setScore(int p1, int p2) {
        score.setText(String.valueOf(p1)+" - "+String.valueOf(p2)); 
    }
    public void moveBall() {
        refresh();
        Toolkit.getDefaultToolkit().sync();

    }
    public void refresh() {
        repaint();
        Toolkit.getDefaultToolkit().sync();

    }
    public void initializeMatchGraphics() {
        start = true;
        refresh();
    }
    public BallView getBall() {
        return this.ball;
    }

    public void setOptionsValues(OptionsValues opt) {
        this.opt = opt;
    }
    public int showGameModeBox() {
        MessageBoxGameMode myPanel = new MessageBoxGameMode();
        int result = JOptionPane.showConfirmDialog(null, myPanel, 
                "Choose game mode", JOptionPane.OK_CANCEL_OPTION);
        if(result == JOptionPane.OK_OPTION) {
            return myPanel.getSelected();
        }
        else {
            return GameConstant.VALUE_NOT_SET;
        }
    }
    public String showPlayerNameBox(int playerNumber) {
        String name = JOptionPane.showInputDialog("Choose Player "+playerNumber+" name:");
        if(name == null || name.equals("")) {
            if(playerNumber == 1) {
                name = GameConstant.DEFAULT_P1_NAME;
            }
            else if(playerNumber == 2) {
                name = GameConstant.DEFAULT_P2_NAME;
            }
            else {
                name = "";
            }

        }
        return name;

    }
    public int showDifficultyBox() {
        MessageBoxAIDifficulty myPanel = new MessageBoxAIDifficulty();
        int result = JOptionPane.showConfirmDialog(null, myPanel, 
                "Choose COM skills", JOptionPane.DEFAULT_OPTION);
        if(result == JOptionPane.OK_OPTION) {
            return myPanel.getSelected();
        }
        else {
            return GameConstant.VALUE_NOT_SET;
        }
    }
    
   public void showWinner(int winner) {
       String s;
       if(winner == 0) {
           s = "Parity";
       }
       else {
           s = "Player "+winner+" wins";
       }
       JOptionPane.showMessageDialog(null, s);
   }
    @Override
    public void removeBonus(Point bonusPosition) {
        SwingUtilities.invokeLater(() -> {
            bonusList.remove(new BonusView(bonusPosition));
            refresh();
        });

    }

    @Override
    public void addBonus(Bonus bonus) {
        SwingUtilities.invokeLater(() -> {
            bonusList.add(new BonusView(bonus.getPosition(), bonus.getType()));
        });
    }

    @Override
    public void clearBonus() {
        SwingUtilities.invokeLater(() -> {
            bonusList.clear();
        });
    }

    @Override
    public void applyBallVisibility(boolean state) {
        SwingUtilities.invokeLater(()->{
            this.isBallVisible = state;
        });  
    }
    @Override
    public void showHitBonusDescription(BonusType bt) {
        SwingUtilities.invokeLater(()->{
            if(bt == BonusType.BLINK) {
                bonusDescription.setText(GameConstant.BLINKING_BONUS_TIMER_DURATION+" seconds blinking bonus applied");
            }
            else if(bt == BonusType.SPEED){
                bonusDescription.setText(GameConstant.SPEED_BONUS_TIMER_DURATION+" seconds speed bonus applied");
            }
            else if(bt == BonusType.SIZE) {
                bonusDescription.setText(GameConstant.SIZE_BONUS_TIMER_DURATION+" seconds size bonus applied"); 
            }
            else {
                bonusDescription.setText("");
            }
        }); 
    }

}
