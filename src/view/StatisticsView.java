package view;
import javax.swing.*;

import controller.GameController;

public class StatisticsView extends JPanel{
	private GameController controllerGame;
	public StatisticsView(GameController controllerGame) {
		this.add(new JLabel("switched"));
		this.controllerGame = controllerGame;
		//JOptionPane.showMessageDialog(null,"sonoinstatistics");
	}
	public String getName() {
		return "STATISTICSVIEW";
	}
}
