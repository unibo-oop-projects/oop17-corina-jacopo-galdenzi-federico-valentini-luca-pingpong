package view;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.Toolkit;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.*;
import javax.swing.border.Border;

import controller.GameController;
import model.Bonus;
import model.BonusImpl;
import model.BonusType;
import model.GraphicBonusShowObserver;
import model.OptionsValues;
import model.ScoreImpl;
import resources.ResourcesManagement;
import utilities.ImageTool;
import utilities.Utility;
import java.awt.geom.AffineTransform;
import java.awt.geom.Ellipse2D;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import java.util.ListResourceBundle;
/**
 * 
 * @author Jacopo Corina
 *
 */
public class GameView extends JPanel  {

    private static final long serialVersionUID = 1L;
    private ScoreZone scoreZone;
    private JPanel matchZone;

    public GameView() {
                scoreZone = new ScoreZone();
                matchZone = new MatchZone(scoreZone.getScore(),scoreZone.getTime());
                matchZone.setBorder(BorderFactory.createEmptyBorder(0,10,10,10)); 
                this.setLayout(new BorderLayout());
                this.add(scoreZone,BorderLayout.NORTH);
                this.add(matchZone,BorderLayout.CENTER);
		
	}
    public MatchZone getMatchZone() {
        return (MatchZone)matchZone;
    }
	
}


