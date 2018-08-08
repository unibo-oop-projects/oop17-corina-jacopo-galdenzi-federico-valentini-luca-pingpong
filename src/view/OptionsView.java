package view;

import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.ItemListener;
import java.util.LinkedList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JCheckBox;
import javax.swing.JColorChooser;
import javax.swing.JComboBox;
import javax.swing.JPanel;
import javax.swing.colorchooser.AbstractColorChooserPanel;
import javax.swing.event.ChangeListener;


public class OptionsView extends JPanel{
	public enum COLORSTRINGS{
		Player1Color,Player2Color,BallColor,BackgroundColor;
	}
	public enum IMAGESSTRINGS{
		NONE,BeachBall,TennisBall,PoolBall;
	}
	private myJColorChooser chooser;
	private JComboBox<String> cboxColor;
	private JComboBox<String> cBoxImages;
	private JCheckBox sound;
	public OptionsView() {
		JPanel graphicsGroup = new JPanel(new GridLayout(1, 2));
		JPanel colorGroup = new JPanel();
		colorGroup.setBorder(BorderFactory.createTitledBorder("Color Options"));
		JPanel soundGroup = new JPanel();
		soundGroup.setBorder(BorderFactory.createTitledBorder("Sound Options"));
		JPanel imageGroup = new JPanel();
		imageGroup.setBorder(BorderFactory.createTitledBorder("Image Options"));
		this.setLayout(new GridLayout(2, 2));
		List<String> list = new LinkedList<>();
		list.add(COLORSTRINGS.Player1Color.toString());
		list.add(COLORSTRINGS.Player2Color.toString());
		list.add(COLORSTRINGS.BallColor.toString());
		list.add(COLORSTRINGS.BackgroundColor.toString());
		chooser = new myJColorChooser();
		chooser.hideOtherTabs();
		cboxColor = new JComboBox<String>();
		list.forEach(e -> cboxColor.addItem(e));
		list.clear();
		list.add(IMAGESSTRINGS.NONE.toString());
		list.add(IMAGESSTRINGS.BeachBall.toString());
		list.add(IMAGESSTRINGS.TennisBall.toString());
		list.add(IMAGESSTRINGS.PoolBall.toString());
		cBoxImages = new JComboBox<String>();
		list.forEach(e -> cBoxImages.addItem(e));
		
		cboxColor.setEditable(false);
		cBoxImages.setEditable(false);
		sound = new JCheckBox("Enable sound effects", false);
		colorGroup.add(cboxColor);
		colorGroup.add(chooser);
		imageGroup.add(cBoxImages);
		graphicsGroup.add(colorGroup);
		graphicsGroup.add(imageGroup);
		soundGroup.add(sound);
		this.add(graphicsGroup);
		this.add(soundGroup);
	}
	public COLORSTRINGS changingColor() {
		return COLORSTRINGS.valueOf((String)cboxColor.getSelectedItem());
	}
	public IMAGESSTRINGS changingImage() {
		return IMAGESSTRINGS.valueOf((String)cBoxImages.getSelectedItem());
	}
	public void addColorChangeListener(ChangeListener l) {
		chooser.getSelectionModel().addChangeListener(l);
	}
	public void addSoundStateChangeListener(ItemListener l) {
		sound.addItemListener(l);
	}
	public void addImageChangeListener(ItemListener l) {
		cBoxImages.addItemListener(l);
	}
	public boolean isSoundEnabled() {
		return sound.isSelected();
	}
	public Color getChoosenColor() {
		return chooser.getColor();
	}
	private class myJColorChooser extends JColorChooser{
		public myJColorChooser() {
			super();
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
