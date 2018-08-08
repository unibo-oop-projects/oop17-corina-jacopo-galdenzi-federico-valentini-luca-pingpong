package view;

import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JPanel;

public class PauseView extends JPanel {
	private JButton resumeButton = new JButton("RESUME");
	private JButton quitButton = new JButton("QUIT");
	public PauseView() {
		this.setBackground(Color.WHITE);
		this.setLayout(new GridLayout(2, 1, 0, 100));
		this.add(resumeButton);
		this.add(quitButton);
	}
	public void addResumeButtonListener(ActionListener l) {
		this.resumeButton.addActionListener(l);
	}
	public void addQuitButtonListener(ActionListener l) {
		this.quitButton.addActionListener(l);
	}
}
