package src.model;
/**
 * This class allows to manage a match status
 * @author Jacopo Corina
 *
 */
public class ScoreImpl implements Score{
    private static final long serialVersionUID = -3930055289816320974L;
    private String player1Name;
    private String player2Name;
    private int score1;
    private int score2;
    private int max;
    public ScoreImpl(ScoreImpl s) {
        this.player1Name = new String(s.getPlayer1Name());
        this.player2Name = new String(s.getPlayer2Name());
        this.score1 = s.getScore1();
        this.score2 = s.getScore2();
        this.max = s.getMaximumScore();
    }
    public ScoreImpl() {
        max = GameConstant.VALUE_NOT_SET;
        player1Name = GameConstant.DEFAULT_P1_NAME;
        player2Name = GameConstant.DEFAULT_P2_NAME;
    }
    public void setPlayer1Name(String player1Name) {
        this.player1Name = player1Name;
    }
    public void setPlayer2Name(String player2Name) {
        this.player2Name = player2Name;
    }
    public ScoreImpl(String n1,String n2) {
        this();
        player1Name = new String(n1);
        player2Name = new String(n2);
    }
    public ScoreImpl(String n1,String n2,int n) {
        this(n1,n2);
        max = n;
    }
    public ScoreImpl(int n) {
        this();
        max = n;
    }
    public int getScore1() {
        return score1;
    }
    public int getScore2() {
        return score2;
    }
    /**
     * Increments player 1 score
     */
    @Override
    public void addScorePlayer1() {
        score1++;
    }
    /**
     * Increments player 2 score
     */
    @Override
    public void addScorePlayer2() {
        score2++;
    }
    /**
     * Returns who is the actual winner:1 is for player 1, 2 is for player 2, 0 is for even score.
     */
    @Override
    public int getWinner() {
        if(score1 > score2) {
            return 1;
        }
        else if(score1 < score2) {
            return 2;
        }
        else {
            return 0;
        }
    }
    /**
     * if maximum score limit is set,checks if somebody has reached it.
     * If a maximum score is not set returns -1;
     */
    @Override
    public int getWinnerWithMaximum() {
        if(max != GameConstant.VALUE_NOT_SET) {
            if(score1 == max || score2 == max) {
                return getWinner();
            }
        }
        return GameConstant.VALUE_NOT_SET;
    }


    @Override
    public void reset() {
        score1 = 0;
        score2 = 0;
    }
    @Override
    public String toString() {
        return this.getPlayer1Name()+":"+this.getScore1() + " - " + this.getPlayer2Name()+":"+this.getScore2();
    }
    public String getPlayer1Name() {
        return player1Name;
    }
    public String getPlayer2Name() {
        return player2Name;
    }
    private int getMaximumScore() {
        return this.max;
    }

}
