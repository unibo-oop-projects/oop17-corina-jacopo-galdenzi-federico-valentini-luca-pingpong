package src.model;

import java.util.List;
import java.util.Optional;
import java.util.Random;

import src.utilities.Direction;

import java.awt.Point;
import java.awt.Rectangle;
import java.util.ArrayList;

/**
 * 
 * @author Federico Galdenzi
 *
 */
public class ShapeCollision implements Collision {
    private List<Racket> rackets;
    private Ball ball;
    private BonusManager bonusManager;
    private boolean canMove;
    private Optional<Point> collisionPoint;
    /**
     * this is the constructor of ShapeCollision.
     * @param ballModel the ball
     * @param bm the BonusManager
     * @param racketOne the racketOne
     * @param racketTwo the racketTwo
     */
    public ShapeCollision(final Ball ballModel, final BonusManager bm, final Racket racketOne, final Racket racketTwo) {
        this.ball = ballModel;
        this.bonusManager = bm;
        this.rackets = new ArrayList<>();
        this.rackets.add(racketOne);
        this.rackets.add(racketTwo);
    }

    private boolean check() {
        if (this.ball.getProprierty().getXDirection() == Direction.LEFT) {
            if (this.rackets.get(0).getBoundRacket().intersects(this.ball.getShape())) {
                return true;
            }
        } else {
            if (this.rackets.get(1).getBoundRacket().intersects(this.ball.getShape())) {
                return true;
            }
        }
        return false;
    }

    private void bounce() {
        int player;
        int firstSection;
        int constant;
        int numberOfSpeedBonus = (int) this.bonusManager.getAppliedBonus().stream()
                .filter(x -> x.getClass().isAssignableFrom(SpeedBonus.class)).count();
        Random rnd = new Random();
        List<Rectangle> listSec = new ArrayList<>();

        player = (this.ball.getProprierty().getXDirection() == Direction.LEFT) ? 0 : 1;
        firstSection = this.rackets.get(player).getYUp();
        constant = this.rackets.get(player).getHeight() / GameConstant.NUMBER_OF_SECTION_BAR;

        for (int i = 0; i < GameConstant.NUMBER_OF_SECTION_BAR; i++) {
            listSec.add(new Rectangle(this.rackets.get(player).getXUp(), firstSection,
                    this.rackets.get(player).getWidth(), constant));
            firstSection = (int) (firstSection + constant);
        }

        for (int i = 0; i < GameConstant.NUMBER_OF_SECTION_BAR; i++) {
            if (listSec.get(i).intersects(this.ball.getShape())) {
                switch (i) {
                case 0:
                    if (this.ball.getProprierty().getYDirection() != Direction.UP) {
                        this.ball.getProprierty().changeYDirection();
                    }
                    this.ball.getProprierty()
                            .setSpeedY(rnd.nextInt((GameConstant.MAX_ANGLE_BALL - GameConstant.MEDIUM_ANGLE_BALL) + 1)
                                    + GameConstant.MEDIUM_ANGLE_BALL);
                    this.ball.getProprierty().setSpeedX(
                            rnd.nextInt((GameConstant.BALL_MAX_SPEED_X - GameConstant.BALL_MEDIUM_SPEED_X) + 1)
                                    + GameConstant.BALL_MEDIUM_SPEED_X
                                    + (numberOfSpeedBonus * GameConstant.BONUS_SPEED_X));
                    break;
                case 1:
                    this.ball.getProprierty().setSpeedY(0);
                    this.ball.getProprierty().setSpeedX(
                            GameConstant.BALL_MAX_SPEED_X + (numberOfSpeedBonus * GameConstant.BONUS_SPEED_X));
                    break;
                case 2:
                    if (this.ball.getProprierty().getYDirection() != Direction.DOWN) {
                        this.ball.getProprierty().changeYDirection();
                    }
                    this.ball.getProprierty()
                            .setSpeedY(rnd.nextInt((GameConstant.MAX_ANGLE_BALL - GameConstant.MEDIUM_ANGLE_BALL) + 1)
                                    + GameConstant.MEDIUM_ANGLE_BALL);
                    this.ball.getProprierty().setSpeedX(
                            rnd.nextInt((GameConstant.BALL_MAX_SPEED_X - GameConstant.BALL_MEDIUM_SPEED_X) + 1)
                                    + GameConstant.BALL_MEDIUM_SPEED_X
                                    + (numberOfSpeedBonus * GameConstant.BONUS_SPEED_X));
                    break;
                default:
                    System.out.println("ERRORE DEFAULT CASE SWITCH");
                    break;
                }
            }
        }
        this.ball.getProprierty().changeXDirection();
    }

    @Override
    public final boolean hasCollision() {
        if (check()) {
            this.bounce();
            collisionPoint = Optional.of(new Point(this.ball.getProprierty().getX(), this.ball.getProprierty().getY()));
            this.canMove = true;
            return true;
        }
        collisionPoint = Optional.empty();
        this.canMove = true;
        return false;
    }
    @Override
    public final Optional<Point> getCollisionPoint() {
        return this.collisionPoint;
    }

    @Override
    public final boolean canBallMove() {
        return this.canMove;
    }
}
