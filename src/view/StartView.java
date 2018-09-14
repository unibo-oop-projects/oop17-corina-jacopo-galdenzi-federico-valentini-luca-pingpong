package src.view;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import java.util.Optional;
import javax.swing.JButton;
import javax.swing.JPanel;

import src.resources.ResourcesManagement;
import src.utilities.Utility;
import src.view.template.RoundedCornerButton;
/**
 * 
 * @author Jacopo Corina
 *
 */
public class StartView extends JPanel{



    /**
     * 
     */
    private static final long serialVersionUID = -8919731045178911543L;
    private JButton playButton;
    private JButton statisticsButton;
    private JButton creditsButton;
    private JButton optionsButton;
    public  StartView() {
        Optional<Font> appFont = Optional.ofNullable(Utility.fontLoader(ResourcesManagement.getCustomFontStream()));
        this.setLayout(new GridLayout(4,1,0,50));
        playButton =  new RoundedCornerButton("Start the match");
        statisticsButton = new RoundedCornerButton("Scores");
        creditsButton = new RoundedCornerButton("Credits");
        optionsButton = new RoundedCornerButton("Options");
        this.add(playButton);
        this.add(statisticsButton);
        this.add(optionsButton);
        this.add(creditsButton);
        appFont.ifPresent(x ->{
            playButton.setFont(x);
            statisticsButton.setFont(x);
            creditsButton.setFont(x);
            optionsButton.setFont(x);
        });	
    }

    public void addPlayButtonListener(ActionListener l) {
        playButton.addActionListener(l);
    }
    public void addStatisticsButtonListener(ActionListener l) {
        statisticsButton.addActionListener(l);
    }
    public void addCreditsButtonListener(ActionListener l) {
        creditsButton.addActionListener(l);
    }
    public void addOptionsButtonListener(ActionListener l) {
        optionsButton.addActionListener(l);
    }
    /*	private void Dodrawing(Graphics g, int w, int h, int x, int y){
        g.fillRect(x, y, w, h);
    }
	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);	
		final Dimension screenSize = Utility.getFrameDimension(this);
	   // Dodrawing(g,(int)(screenSize.getWidth()*0.5),(int)(screenSize.getHeight()*0.5), 0, 0);
	}*/






}
