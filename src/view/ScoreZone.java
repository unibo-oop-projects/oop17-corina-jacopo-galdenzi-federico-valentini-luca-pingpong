package src.view;

import javax.swing.JLabel;
import javax.swing.JPanel;
/**
 * 
 * @author Jacopo Corina
 *
 */
public class ScoreZone extends JPanel {
    private static final long serialVersionUID = 3320235583194051295L;
    private JLabel time = new JLabel("");
    private JLabel score = new JLabel("");
    private JLabel hitBonusDescription = new JLabel("");

    /**
     * this is the constructor method of ScoreZone class.
     */
    public ScoreZone() {
        this.add(time);
        this.add(score);
        this.add(hitBonusDescription);
    }

    /**
     * 
     * @return the time that is missing
     */
    public final JLabel getTime() {
        return time;
    }

    /**
     * 
     * @return the score of the match
     */
    public final JLabel getScore() {
        return score;
    }

    /**
     * 
     * @return the description of the bonus taken
     */
    public final JLabel getHitBonusDescription() {
        return hitBonusDescription;
    }
}
