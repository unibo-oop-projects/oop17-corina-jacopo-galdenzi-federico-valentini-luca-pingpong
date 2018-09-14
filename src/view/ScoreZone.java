package src.view;

import javax.swing.JLabel;
import javax.swing.JPanel;

public class ScoreZone extends JPanel{
    /**
     * 
     */
    private static final long serialVersionUID = 3320235583194051295L;
    private JLabel time=new JLabel("");
    private JLabel score = new JLabel("");
    private JLabel hitBonusDescription = new JLabel("");

    public ScoreZone() {
        this.add(time);
        this.add(score);
        this.add(hitBonusDescription);
    }

    public JLabel getTime() {
        return time;
    }

    public JLabel getScore() {
        return score;
    }
    public JLabel getHitBonusDescription() {
        return hitBonusDescription;
    }
}
