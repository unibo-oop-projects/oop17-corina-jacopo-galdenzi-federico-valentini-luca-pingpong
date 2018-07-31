
package view;
import javax.swing.*;

import controller.GameController;

public class StatisticsView extends JPanel{
	private GameController controllerGame;
	public StatisticsView() {
		this.add(new JLabel("switched"));
	}
	
	public String getName() {
		return "STATISTICSVIEW";
	}
}

