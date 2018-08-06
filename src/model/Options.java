package model;

import java.awt.Color;

import javafx.scene.image.Image;

public class Options {
	private Color backgroundColor;
	private Color racket1Color;
	private Color racket2Color;
	private Image ballImage;
	private Color ballColor;
	
	public Color getBackgroundColor() {
		return backgroundColor;
	}
	public void setBackgroundColor(Color backgroundColor) {
		this.backgroundColor = backgroundColor;
	}
	public Color getRacket1Color() {
		return racket1Color;
	}
	public void setRacket1Color(Color racket1Color) {
		this.racket1Color = racket1Color;
	}
	public Color getRacket2Color() {
		return racket2Color;
	}
	public void setRacket2Color(Color racket2Color) {
		this.racket2Color = racket2Color;
	}
	public Image getBallImage() {
		return ballImage;
	}
	public void setBallImage(Image ballImage) {
		this.ballImage = ballImage;
	}
	public Color getBallColor() {
		return ballColor;
	}
	public void setBallColor(Color ballColor) {
		this.ballColor = ballColor;
	}
}
