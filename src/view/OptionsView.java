package view;

import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.ItemListener;
import java.util.LinkedList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JCheckBox;
import javax.swing.JColorChooser;
import javax.swing.JComboBox;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;
import javax.swing.colorchooser.AbstractColorChooserPanel;
import javax.swing.event.ChangeListener;
/**
 * 
 * @author Jacopo Corina
 *
 */

public class OptionsView extends JPanel{
    /**
     * 
     */
    private static final long serialVersionUID = -851835198039769913L;
    public enum COLORSTRINGS{
        Player1Color,Player2Color,BallColor,BackgroundColor;
    }
    public enum IMAGESSTRINGS{
        NONE,BeachBall,TennisBall,PoolBall;
    }
    private myJColorChooser chooser;
    private JComboBox<String> cboxColor;
    private JComboBox<String> cBoxImages;
    private JCheckBox soundSwitch;
    private JRadioButton timerSwitch;
    private JSpinner timerValue;
    private JRadioButton maxScoreSwitch;
    private JSpinner maxScoreValue;
    public OptionsView() {
        JPanel graphicsGroup = new JPanel(new GridLayout(1, 2));
        JPanel secondGroup = new JPanel(new GridLayout(1, 2));
        JPanel colorGroup = new JPanel();
        JPanel soundGroup = new JPanel();
        JPanel imageGroup = new JPanel();
        JPanel matchGroup = new JPanel();
        ButtonGroup radioButtonGroup = new ButtonGroup();
        colorGroup.setBorder(BorderFactory.createTitledBorder("Color Options"));
        soundGroup.setBorder(BorderFactory.createTitledBorder("Sound Options"));
        imageGroup.setBorder(BorderFactory.createTitledBorder("Image Options"));
        matchGroup.setBorder(BorderFactory.createTitledBorder("Match Options"));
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
        cboxColor.setEditable(false);

        cBoxImages = new JComboBox<String>();
        list.forEach(e -> cBoxImages.addItem(e));
        cBoxImages.setEditable(false);

        soundSwitch = new JCheckBox("Enable sound effects", false);

        timerSwitch = new JRadioButton("Timer", true);
        timerValue = new JSpinner(new SpinnerNumberModel(60, 30, 300, 10));
        timerValue.setEditor(new JSpinner.DefaultEditor(timerValue));
        maxScoreSwitch = new JRadioButton("Maximum score",false);
        maxScoreValue = new JSpinner(new SpinnerNumberModel(1, 1, 10, 1));
        maxScoreValue.setEditor(new JSpinner.DefaultEditor(maxScoreValue));
        maxScoreValue.setEnabled(false);

        colorGroup.add(cboxColor);
        colorGroup.add(chooser);
        imageGroup.add(cBoxImages);
        graphicsGroup.add(colorGroup);
        graphicsGroup.add(imageGroup);

        soundGroup.add(soundSwitch);
        radioButtonGroup.add(timerSwitch);
        radioButtonGroup.add(maxScoreSwitch);
        matchGroup.add(timerSwitch);
        matchGroup.add(timerValue);
        matchGroup.add(maxScoreSwitch);
        matchGroup.add(maxScoreValue);

        secondGroup.add(matchGroup);
        secondGroup.add(soundGroup);
        this.add(graphicsGroup);
        this.add(secondGroup);
    }
    public int getTimerValue() {
        return (int)timerValue.getValue();
    }
    public int getMaxScoreValue() {
        return (int)maxScoreValue.getValue();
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
        soundSwitch.addItemListener(l);
    }
    public void addImageChangeListener(ItemListener l) {
        cBoxImages.addItemListener(l);
    }
    public boolean isSoundEnabled() {
        return soundSwitch.isSelected();
    }
    public void addMaxScoreSwitchChangeListener(ItemListener l) {
        maxScoreSwitch.addItemListener(l);
    }
    public void addTimerSwitchChangeListener(ItemListener l) {
        timerSwitch.addItemListener(l);
    }
    public void addTimerValueChangeListener(ChangeListener l) {
        timerValue.addChangeListener(l);
    }
    public void addMaxScoreValueChangeListener(ChangeListener l) {
        maxScoreValue.addChangeListener(l);
    }
    public void disableTimeSpinner() {
        this.timerValue.setEnabled(false);
    }
    public void enableTimeSpinner() {
        this.timerValue.setEnabled(true);
    }
    public void disableScoreSpinner() {
        this.maxScoreValue.setEnabled(false);
    }
    public void enableScoreSpinner() {
        this.maxScoreValue.setEnabled(true);
    }
    public Color getChoosenColor() {
        return chooser.getColor();
    }
    private class myJColorChooser extends JColorChooser{
        /**
         * 
         */
        private static final long serialVersionUID = 4190212162650139908L;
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
