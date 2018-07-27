package view;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JPanel;

import controller.GameController;
import utilities.Utility;
import view.template.RoundedCornerButton;
public class StartView extends JPanel{
	/**
	 * 
	 */
	
	private static final long serialVersionUID = 1L;
	private GameController controllerGame;
	public  StartView(GameController controller) {
		Font appFont = Utility.fontLoader("/home/jacopo/Scrivania/Capture_it.ttf");
		this.controllerGame = controller;
		this.setLayout(new GridLayout(4,1,0,50));
		JButton playButton =  new RoundedCornerButton("Start the match");
		playButton.addActionListener(e -> {
			
			controllerGame.goToPanel(this.getName(),"GAMEVIEW");

		});
		JButton statisticsButton = new RoundedCornerButton("Statistics");
		statisticsButton.addActionListener(e -> {
			controllerGame.goToPanel(this.getName(),"STATISTICSVIEW");
		});
		JButton creditsButton = new RoundedCornerButton("Credits");
		
	     if(appFont!=null) 
		{
			playButton.setFont(appFont);
			statisticsButton.setFont(appFont);
			creditsButton.setFont(appFont);
		}
	
		this.add(playButton);
		this.add(statisticsButton);
		this.add(creditsButton);
	}
	public String getName() {
		return "STARTVIEW";
	}
/*	private void Dodrawing(Graphics g, int w, int h, int x, int y){
        g.fillRect(x, y, w, h);
    }
	*/@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);	
		final Dimension screenSize = Utility.getFrameDimension(this);
	   // Dodrawing(g,(int)(screenSize.getWidth()*0.5),(int)(screenSize.getHeight()*0.5), 0, 0);
	}
	
	
  
	


}
