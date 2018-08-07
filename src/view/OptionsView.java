package view;

import java.awt.Color;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

import javax.swing.JColorChooser;
import javax.swing.JComboBox;
import javax.swing.JPanel;
import javax.swing.colorchooser.AbstractColorChooserPanel;
import javax.swing.event.ChangeListener;

public class OptionsView extends JPanel{
	public enum STRINGS{
		Player1Color,Player2Color,BallColor;
	}
	private myJColorChooser chooser;
	private JComboBox<String> cboxColor;
	
	public OptionsView() {
		List<String> list = new LinkedList<>();
		list.add(STRINGS.Player1Color.toString());
		list.add(STRINGS.Player2Color.toString());
		list.add(STRINGS.BallColor.toString());
		chooser = new myJColorChooser(Color.BLUE);
		chooser.hideOtherTabs();
		cboxColor = new JComboBox<String>();
		list.forEach(e -> cboxColor.addItem(e));
		cboxColor.setEditable(false);
		this.add(cboxColor);
		this.add(chooser);
	}
	
	public void addChangeListener(ChangeListener l) {
		chooser.getSelectionModel().addChangeListener(l);
	}
	public Color getChoosenColor() {
		return chooser.getColor();
	}
	private class myJColorChooser extends JColorChooser{
		public myJColorChooser(Color c) {
			super(c);
			this.setPreviewPanel(new JPanel());
			
		}
		public void hideOtherTabs() {
			AbstractColorChooserPanel[] oldPanels = this.getChooserPanels();
		    for (int i = 0; i < oldPanels.length; i++) {
		      String clsName = oldPanels[i].getClass().getName();
		      if (!clsName.equals("javax.swing.colorchooser.DefaultSwatchChooserPanel")) {
		        this.removeChooserPanel(oldPanels[i]);
		      }
		    }
		}
		
	}
}
