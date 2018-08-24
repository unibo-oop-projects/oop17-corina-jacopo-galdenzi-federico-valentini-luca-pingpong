package view;
import java.awt.BorderLayout;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
/**
 * 
 * @author Jacopo Corina
 *
 */
public class GameView extends JPanel  {

    private static final long serialVersionUID = 1L;

    private JLabel time=new JLabel("");
    private JLabel score = new JLabel("");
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


