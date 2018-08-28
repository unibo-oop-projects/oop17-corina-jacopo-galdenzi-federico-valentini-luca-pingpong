package view;

import javax.swing.ButtonGroup;
import javax.swing.JPanel;
import javax.swing.JRadioButton;

public class MessageBoxGameMode extends JPanel {
    /**
     * 
     */
    private static final long serialVersionUID = -3476143999897356227L;
    private JRadioButton radio1;
    private JRadioButton radio2;
    private ButtonGroup group;

    public MessageBoxGameMode() {
        radio1 = new JRadioButton("Player vs Player",true);
        radio2 = new JRadioButton("Player vs COM");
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
