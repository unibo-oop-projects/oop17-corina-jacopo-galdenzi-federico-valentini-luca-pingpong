package model;

import java.awt.Color;

import java.awt.*;
/**
 * This class contains informations about the game personalization
 * @author Jacopo Corina
 *
 */
public class OptionsValues {
    private Color backgroundColor;
    private Color racket1Color;
    private Color racket2Color;
    private Image ballImage;
    private Color ballColor;
    private boolean soundEnabled;
    private int maxScore;
    private int timerSeconds;
    public OptionsValues(){
        backgroundColor = Color.WHITE;
        racket1Color = Color.BLACK;
        racket2Color = Color.BLACK;
        ballImage = null;
        ballColor = Color.RED;
        soundEnabled = false;
        maxScore = GameConstant.VALUE_NOT_SET;
        timerSeconds = GameConstant.DEFAULT_MATCH_TIMER_VALUE;
    }
    public int getMaxScore() {
        return maxScore;
    }
    public void setMaxScore(int maxScore) {
        this.maxScore = maxScore;
    }
    public int getTimerSeconds() {
        return timerSeconds;
    }
    public void setTimerSeconds(int timerSeconds) {
        this.timerSeconds = timerSeconds;
    }
    public boolean isSoundEnabled() {
        return soundEnabled;
    }
    public void setSoundEnabled(boolean soundEnabled) {
        this.soundEnabled = soundEnabled;
    }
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
    public void setBallImage(Image m) {
        this.ballImage = m;
    }
    public Color getBallColor() {
        return ballColor;
    }
    public void setBallColor(Color ballColor) {
        this.ballColor = ballColor;
    }
}
