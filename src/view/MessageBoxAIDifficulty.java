package view;

import javax.swing.ButtonGroup;
import javax.swing.JPanel;
import javax.swing.JRadioButton;

public class MessageBoxAIDifficulty extends JPanel {
    /**
     * 
     */
    private static final long serialVersionUID = 8211769363878744535L;
    /**
     * 
     */
   
    private JRadioButton radio1;
    private JRadioButton radio2;
    private ButtonGroup group;

    public MessageBoxAIDifficulty() {
        radio1 = new JRadioButton("COM normal",true);
        radio2 = new JRadioButton("COM hard");
        group = new ButtonGroup();
        group.add(radio1);
        group.add(radio2);
        this.add(radio1);
        this.add(radio2);
    }
    public int getSelected() {
        if(radio1.isSelected()) {
            return 0;
        }
        else {
            return 1;
        }
    }
}
