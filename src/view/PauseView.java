package view;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import java.util.Optional;

import javax.swing.JButton;
import javax.swing.JPanel;

import resources.ResourcesManagement;
import utilities.Utility;
import view.template.RoundedCornerButton;
/**
 * 
 * @author Jacopo Corina
 *
 */
public class PauseView extends JPanel {
    /**
     * 
     */
    private static final long serialVersionUID = -3920618452114057000L;
    private JButton resumeButton = new RoundedCornerButton("RESUME");
    private JButton quitButton = new RoundedCornerButton("QUIT");
    public PauseView() {
        Optional<Font> appFont = Optional.ofNullable(Utility.fontLoader(ResourcesManagement.getCustomFontPath()));
        this.setBackground(Color.WHITE);
        this.setLayout(new GridLayout(2, 1, 0, 100));
        this.add(resumeButton);
        this.add(quitButton);
        appFont.ifPresent(x ->{
            resumeButton.setFont(x);
            quitButton.setFont(x);
        });
    }
    public void addResumeButtonListener(ActionListener l) {
        this.resumeButton.addActionListener(l);
    }
    public void addQuitButtonListener(ActionListener l) {
        this.quitButton.addActionListener(l);
    }
}
