package model;

import java.util.List;
import java.util.Optional;
import java.util.Random;


import java.awt.Point;
import java.awt.Rectangle;
import java.util.ArrayList;

import utilities.Direction;
public class ShapeCollision implements Collision {
    private List<Racket> rackets;
    private Ball ball;
    private BonusManager bonusManager;
    private boolean canMove;
    private Optional<Point> collisionPoint;

    public ShapeCollision(Ball ballModel,BonusManager bm, Racket racketOne, Racket racketTwo) {
        this.ball = ballModel;
        this.bonusManager = bm;
        this.rackets = new ArrayList<>();
        this.rackets.add(racketOne);
        this.rackets.add(racketTwo);
    }
    private boolean check() {
        if(this.ball.getProprierties().getXDirection() == Direction.LEFT) {
            if(this.rackets.get(0).getBoundRacket().intersects(this.ball.getShape())) {
                return true;
            }
        }
        else {
            if(this.rackets.get(1).getBoundRacket().intersects(this.ball.getShape())) {
                return true;
            }
        }
        return false;
    }

    private void bounce() {
        int player;
        int firstSection;
        int constant;
        int numberOfSpeedBonus = (int) this.bonusManager.getAppliedBonus().stream().filter(x -> x.getClass().isAssignableFrom(SpeedBonus.class)).count();
        Random rnd = new Random();
        List<Rectangle> listSec = new ArrayList<>();


        player = (this.ball.getProprierties().getXDirection() == Direction.LEFT) ? 0 : 1;
        firstSection = this.rackets.get(player).getYUp();
        constant = this.rackets.get(player).getHeight() / GameConstant.NUMBER_OF_SECTION_BAR;

        for (int i=0; i < GameConstant.NUMBER_OF_SECTION_BAR; i++) {
            listSec.add(new Rectangle(this.rackets.get(player).getXUp(), firstSection, this.rackets.get(player).getWidth(), constant));
            firstSection = (int) (firstSection + constant);
        }

        for (int i=0; i < GameConstant.NUMBER_OF_SECTION_BAR; i++) {
            if(listSec.get(i).intersects(this.ball.getShape())) {
                switch (i) {
                case 0:
                    if(this.ball.getProprierties().getYDirection() != Direction.UP) {
                        this.ball.getProprierties().changeYDirection();
                    }
                    this.ball.getProprierties().setSpeedY(rnd.nextInt((GameConstant.MAX_ANGLE_BALL - GameConstant.MEDIUM_ANGLE_BALL) + 1) + GameConstant.MEDIUM_ANGLE_BALL);
                    this.ball.getProprierties().setSpeedX(rnd.nextInt((GameConstant.BALL_MAX_SPEED_X - GameConstant.BALL_MEDIUM_SPEED_X) + 1) + GameConstant.BALL_MEDIUM_SPEED_X + (numberOfSpeedBonus * GameConstant.BONUS_SPEED_X));
                    break;
                case 1:
                    this.ball.getProprierties().setSpeedY(0);
                    this.ball.getProprierties().setSpeedX(GameConstant.BALL_MAX_SPEED_X + (numberOfSpeedBonus * GameConstant.BONUS_SPEED_X));
                    //this.ball.setSpeedX(rnd.nextInt((GameConstant.BALL_MAX_SPEED_X - GameConstant.BALL_MEDIUM_SPEED_X) + 1) + GameConstant.BALL_MEDIUM_SPEED_X + (numberOfSpeedBonus * GameConstant.BONUS_SPEED_X));
                    break;
                case 2:
                    if(this.ball.getProprierties().getYDirection() != Direction.DOWN) {
                        this.ball.getProprierties().changeYDirection();
                    }
                    this.ball.getProprierties().setSpeedY(rnd.nextInt((GameConstant.MAX_ANGLE_BALL - GameConstant.MEDIUM_ANGLE_BALL) + 1) + GameConstant.MEDIUM_ANGLE_BALL);
                    this.ball.getProprierties().setSpeedX(rnd.nextInt((GameConstant.BALL_MAX_SPEED_X - GameConstant.BALL_MEDIUM_SPEED_X) + 1) + GameConstant.BALL_MEDIUM_SPEED_X + (numberOfSpeedBonus * GameConstant.BONUS_SPEED_X));
                    break;
                default:
                    System.out.println("ERRORE DEFAULT CASE SWITCH");
                    break;
                }
                /*
                System.out.println("*** LOG ***");
                System.out.println("RACKET[" + player + "]" + "Position " + this.rackets.get(player).getBoundRacket().getLocation());
                System.out.println("BALL Position " + this.ball.getBoundBall().getLocation());
                System.out.println("SECTIONS");
                System.out.println("FIRST: " + listSec.get(0).toString());
                System.out.println("MIDDLE: " + listSec.get(1).toString());
                System.out.println("LAST: " + listSec.get(2).toString());
                */
            }
        }
        this.ball.getProprierties().changeXDirection();
    }

    @Override
    public boolean hasCollision() {
        if (check()) {
            this.bounce();
            // this.ball.getState().setSpeed(this.ball.getState().getSpeed().get(0) * (-1), this.ball.getState().getSpeed().get(1));
            collisionPoint = Optional.of(new Point(this.ball.getProprierties().getX(), this.ball.getProprierties().getY()));
            this.canMove = true;
            return true;
        }
        collisionPoint = Optional.empty();
        this.canMove = true;
        return false;
    }

    public Optional<Point> getCollisionPoint() {
        return this.collisionPoint;
    }

    @Override
    public boolean canMove() {
        return this.canMove;
    }
}
