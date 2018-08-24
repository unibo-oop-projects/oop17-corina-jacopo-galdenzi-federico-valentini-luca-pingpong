package view;

import javax.swing.JLabel;
import javax.swing.JPanel;

public class ScoreZone extends JPanel{
    private JLabel time=new JLabel("");
    private JLabel score = new JLabel("");
    
    public ScoreZone() {
        this.add(time);
        this.add(score);
    }

    public JLabel getTime() {
        return time;
    }

    public JLabel getScore() {
        return score;
    }
}
