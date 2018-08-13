package view;

import javax.swing.JPanel;
import javax.swing.JTextField;

import model.ScoreImpl;

public class MessageBoxPlayerName extends JPanel{
   private JTextField name1Field = new JTextField(ScoreImpl.DEFAULT_P1_NAME, 10);
   private JTextField name2Field = new JTextField(ScoreImpl.DEFAULT_P2_NAME, 10);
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
