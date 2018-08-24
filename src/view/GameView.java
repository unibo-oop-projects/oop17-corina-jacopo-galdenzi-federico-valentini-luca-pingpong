package view;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.Toolkit;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.imageio.ImageIO;
import javax.swing.*;
import controller.GameController;
import model.OptionsValues;
import model.ScoreImpl;
import resources.ResourcesManagement;
import utilities.ImageTool;
import utilities.Utility;
import java.awt.geom.AffineTransform;
import java.awt.geom.Ellipse2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
/**
 * 
 * @author Jacopo Corina
 *
 */
public class GameView extends JPanel {

    private static final long serialVersionUID = 1L;
    private JLabel time=new JLabel("");
    private JLabel score = new JLabel("");
    private int width;
    private int height;
    private Rectangle racket1;
    private BallView ball;
    private boolean start = true;
    private Rectangle racket2;
    private OptionsValues opt;
    private double angle = 0.0;
    public GameView() {
        this.add(time);
        this.add(score);
        this.ball = new BallView(this);
    }

    @Override
    public void paintComponent(Graphics g) {	
        this.setFocusable(true);
        this.requestFocus();
        Graphics2D g2 = (Graphics2D) g;
        super.paintComponent(g2);
        if(start) {
            width = this.getWidth();
            height = this.getHeight();
            racket1 = DrawRect.drawRacket((width * 2) / 100, (height * 30) / 100,(width * 1)/100 , (height*10)/100);
            start=false;
            this.racket2=DrawRect.drawRacket((width*98)/100,(height*30)/100,(width*1)/100 , (height*10)/100);
        }

        setBackground(opt.getBackgroundColor());
        g2.setColor(opt.getRacket1Color());
        g2.fill(racket1);
        g2.setColor(opt.getRacket2Color());
        g2.fill(racket2);
        if(opt.getBallImage() == null) {
            g2.setColor(opt.getBallColor());
            g2.fill(this.ball.getInstance());
        }
        else {
            angle = ((angle+30.0)%360);
            java.awt.Image m = ImageTool.rotate(opt.getBallImage(),angle);
            AffineTransform t = new AffineTransform();
            t.translate(this.ball.getInstance().getX(), this.ball.getInstance().getY());
            t.scale(1, 1);
            g2.drawImage(m, t, null);
        }   
        if(opt.getMaxScore() == ScoreImpl.NOT_SET_MAX) {
            time.setVisible(true);
        }
        else {
            time.setVisible(false);
        }
    }
    public Rectangle getRacket2() {
        return racket2;
    }

    public void addMovePlayerListener(KeyListener l) {
        this.addKeyListener(l);
    }
    public void movePlayer(Point p,int pl) {
        repaint();
        if(pl == 1) {
            this.racket1.setLocation(p);
        }else if(pl == 2) {
            if(this.racket2 != null) {
                this.racket2.setLocation(p);
            }
        }
        repaint();
        Toolkit.getDefaultToolkit().sync();
    }

    public BallView getBall() {
        return this.ball;
    }
    public Rectangle getRacket1() {
        return racket1;
    }
    public void showRemainingTime(int n) {
        time.setText(String.valueOf(n));
    }
    public void setScore(int p1, int p2) {
        score.setText(String.valueOf(p1)+" - "+String.valueOf(p2));
    }
    public void moveBall() {
        repaint();
        Toolkit.getDefaultToolkit().sync();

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
            return -1;
        }
    }
    public String showPlayerNameBox(int playerNumber) {
        String name = JOptionPane.showInputDialog("Choose Player "+playerNumber+" name:");
        if(name == null || name.equals("")) {
            if(playerNumber == 1) {
                name = ScoreImpl.DEFAULT_P1_NAME;
            }
            else if(playerNumber == 2) {
                name = ScoreImpl.DEFAULT_P2_NAME;
            }
            else {
                name = "";
            }

        }
        return name;

    }

}


