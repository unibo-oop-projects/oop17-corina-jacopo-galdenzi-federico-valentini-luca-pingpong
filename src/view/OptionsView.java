package src.view;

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

public class OptionsView extends JPanel {
    /**
     * 
     */
    private static final long serialVersionUID = -851835198039769913L;

    /**
     * 
     * @author Jacopo Corina
     *
     */
    public enum COLORSTRINGS {
        /**
         * .
         */
        Player1Color, Player2Color, BallColor, BackgroundColor;
    }

    private myJColorChooser chooser;
    private JComboBox<String> cboxColor;
    private JCheckBox soundSwitch;
    private JRadioButton timerSwitch;
    private JSpinner timerValue;
    private JRadioButton maxScoreSwitch;
    private JSpinner maxScoreValue;

    /**
     * this is the constructor method of OptionsView class.
     */
    public OptionsView() {
        JPanel graphicsGroup = new JPanel(new GridLayout(1, 2));
        JPanel secondGroup = new JPanel(new GridLayout(1, 2));
        JPanel colorGroup = new JPanel();
        JPanel soundGroup = new JPanel();
        JPanel matchGroup = new JPanel();
        ButtonGroup radioButtonGroup = new ButtonGroup();
        colorGroup.setBorder(BorderFactory.createTitledBorder("Color Options"));
        soundGroup.setBorder(BorderFactory.createTitledBorder("Sound Options"));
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

        soundSwitch = new JCheckBox("Enable sound effects", false);

        timerSwitch = new JRadioButton("Timer", true);
        timerValue = new JSpinner(new SpinnerNumberModel(60, 30, 300, 10));
        timerValue.setEditor(new JSpinner.DefaultEditor(timerValue));
        maxScoreSwitch = new JRadioButton("Maximum score", false);
        maxScoreValue = new JSpinner(new SpinnerNumberModel(1, 1, 10, 1));
        maxScoreValue.setEditor(new JSpinner.DefaultEditor(maxScoreValue));
        maxScoreValue.setEnabled(false);

        colorGroup.add(cboxColor);
        colorGroup.add(chooser);
        graphicsGroup.add(colorGroup);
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

    /**
     * 
     * @return timerValue
     */
    public int getTimerValue() {
        return (int) timerValue.getValue();
    }

    /**
     * 
     * @return max score value
     */
    public int getMaxScoreValue() {
        return (int) maxScoreValue.getValue();
    }

    public final COLORSTRINGS changingColor() {
        return COLORSTRINGS.valueOf((String) cboxColor.getSelectedItem());
    }

    public final void addColorChangeListener(final ChangeListener l) {
        chooser.getSelectionModel().addChangeListener(l);
    }

    public final void addSoundStateChangeListener(final ItemListener l) {
        soundSwitch.addItemListener(l);
    }

    public final boolean isSoundEnabled() {
        return soundSwitch.isSelected();
    }

    public final void addMaxScoreSwitchChangeListener(final ItemListener l) {
        maxScoreSwitch.addItemListener(l);
    }

    public final void addTimerSwitchChangeListener(final ItemListener l) {
        timerSwitch.addItemListener(l);
    }

    public final void addTimerValueChangeListener(final ChangeListener l) {
        timerValue.addChangeListener(l);
    }

    public final void addMaxScoreValueChangeListener(final ChangeListener l) {
        maxScoreValue.addChangeListener(l);
    }

    public final void disableTimeSpinner() {
        this.timerValue.setEnabled(false);
    }

    public final void enableTimeSpinner() {
        this.timerValue.setEnabled(true);
    }

    public final void disableScoreSpinner() {
        this.maxScoreValue.setEnabled(false);
    }

    public final void enableScoreSpinner() {
        this.maxScoreValue.setEnabled(true);
    }

    public final Color getChoosenColor() {
        return chooser.getColor();
    }

    private class myJColorChooser extends JColorChooser {
        /**
         * 
         */
        private static final long serialVersionUID = 4190212162650139908L;

        myJColorChooser() {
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
