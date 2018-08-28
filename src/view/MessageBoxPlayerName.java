package view;

import javax.swing.JPanel;
import javax.swing.JTextField;
import model.GameConstant;

public class MessageBoxPlayerName extends JPanel{
    /**
     * 
     */
    private static final long serialVersionUID = -5111861968646557931L;
    private JTextField name1Field = new JTextField(GameConstant.DEFAULT_P1_NAME, 10);
    private JTextField name2Field = new JTextField(GameConstant.DEFAULT_P2_NAME, 10);
    public MessageBoxPlayerName() {
        this.add(name1Field);
        this.add(name2Field);
    }
    public JTextField getName1Field() {
        return name1Field;
    }
    public JTextField getName2Field() {
        return name2Field;
    }


}
