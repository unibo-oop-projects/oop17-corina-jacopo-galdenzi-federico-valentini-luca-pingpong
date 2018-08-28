package view;

import java.awt.BorderLayout;
import javax.swing.BorderFactory;
import javax.swing.JPanel;
/**
 * 
 * @author Jacopo Corina
 *
 */
public class GameView extends JPanel  {

    /**
     * 
     */
    private static final long serialVersionUID = 808562911658421239L;
    private ScoreZone scoreZone;
    private JPanel matchZone;

    public GameView() {
        scoreZone = new ScoreZone();
        matchZone = new MatchZone(scoreZone.getScore(),scoreZone.getTime(),scoreZone.getHitBonusDescription());
        matchZone.setBorder(BorderFactory.createEmptyBorder(0,10,10,10)); 
        this.setLayout(new BorderLayout());
        this.add(scoreZone,BorderLayout.NORTH);
        this.add(matchZone,BorderLayout.CENTER);

    }
    public MatchZone getMatchZone() {
        return (MatchZone)matchZone;
    }
}


