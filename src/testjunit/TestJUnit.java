package testjunit;

import static org.junit.Assert.*;

import java.awt.Dimension;

import org.junit.Before;
import org.junit.Test;
import model.Ball;
import model.BallImpl;
import model.BonusManager;
import model.BorderCollision;
import model.Boundary;
import model.Collision;
import model.GameConstant;
import model.Racket;
import model.RacketImpl;
import model.ShapeCollision;
import utilities.Direction;

/**
 * @author Jacopo Corina
 *
 */
public class TestJUnit {
    private int screenX = 800;
    private int screenY = 600;
    private int racketWidth = 5;
    private int racketHeight = 100;
    private int y1Before;
    private Boundary boundary;
    
   @Before
   public void before() {
       y1Before = 0;
       boundary = new Boundary(new Dimension(screenX,screenY));
   }
   //Tests about racket
    @Test
    public void testRacketMovement() {
        //racket 1
        RacketImpl r1 = new RacketImpl(100, 100, racketWidth, racketHeight, boundary);
        y1Before = r1.getYDown();
        r1.move(Direction.DOWN);
        assertEquals( y1Before + r1.getHeight()/GameConstant.SLIDING_CONSTANT, r1.getYDown());
        y1Before = r1.getYUp();
        r1.move(Direction.UP);
        assertEquals( y1Before - r1.getHeight()/GameConstant.SLIDING_CONSTANT, r1.getYUp());       
    }
    @Test
    public void testRacketOnBorderUp() {
        RacketImpl r1 = new RacketImpl( 0, 0, racketWidth, racketHeight, boundary);
        y1Before = r1.getYUp();
        r1.move(Direction.UP);
        assertEquals(y1Before,r1.getYUp());
    }
    @Test
    public void testRacketOnBorderDown() {
        RacketImpl r1 = new RacketImpl(0, screenY-racketHeight, racketWidth, racketHeight, boundary);
        y1Before = r1.getYDown();
        r1.move(Direction.DOWN);
        assertEquals(y1Before, r1.getYDown());
    }
    //Tests about collisions
    @Test
    public void testGoalRacket1() {
        BallImpl ball = new BallImpl(new Dimension(screenX,screenY), GameConstant.BALL_RADIUS,20,20);
        if(ball.getXDirection() == Direction.RIGHT) {
            ball.changeXDirection();
        }
        while(!ball.hasScore()) {
            ball.move();
        }
        assertTrue(ball.getX() < 0);
        
    }
    
    @Test
    public void testGoalRacket2() {
        BallImpl ball = new BallImpl(new Dimension(screenX,screenY), GameConstant.BALL_RADIUS,GameConstant.BALL_MEDIUM_SPEED_X,GameConstant.BALL_MAX_SPEED_Y);
       
        if(ball.getXDirection() == Direction.LEFT) {
            ball.changeXDirection();
        }
        while(!ball.hasScore()) {
            ball.move();
        }
        assertTrue(ball.getX() > screenX);
    }
    
   /* @Test
    public void testBonusCollision() {
      BonusManager bm = new BonusManager(1, new Boundary(new Dimension(screenX,screenY)), null);
      bm.generateBonus();
      Bonus b = bm.getLastBonusCreated();
      
      BallImpl ball = new BallImpl(new Dimension(screenX,screenY), GameConstant.BALL_RADIUS,GameConstant.BALL_MEDIUM_SPEED_X,GameConstant.BALL_MAX_SPEED_Y);
      
    }*/
    @Test
    public void testRacket1Collision(){
     
       Ball ball = new BallImpl(new Dimension(screenX,screenY), GameConstant.BALL_RADIUS,GameConstant.BALL_MAX_SPEED_X,GameConstant.BALL_MIN_SPEED_Y);
       if(ball.getXDirection() == Direction.RIGHT) {
           ball.changeXDirection();
       }
       Racket racket = new RacketImpl(ball.getX() - 100, screenY/2, racketWidth, racketHeight, boundary);
       Collision collision = new ShapeCollision(ball,new BonusManager(0, boundary, null), racket, null);
       ball.move();
       ball.move();
       ball.move();
       assertFalse(collision.hasCollision());
       ball.move();
       assertTrue(collision.hasCollision());
       assertFalse(ball.getX() > racket.getXDown());
       assertTrue(ball.getXDirection() == Direction.RIGHT);
      
    }
    @Test
    public void testRacket2Collision(){
        Ball ball = new BallImpl(new Dimension(screenX,screenY), GameConstant.BALL_RADIUS,GameConstant.BALL_MAX_SPEED_X,GameConstant.BALL_MIN_SPEED_Y);
        if(ball.getXDirection() == Direction.LEFT) {
            ball.changeXDirection();
        }
        Racket racket = new RacketImpl(ball.getX() + 100, screenY/2, racketWidth, racketHeight, boundary);
        Collision collision = new ShapeCollision(ball,new BonusManager(0, boundary, null), null, racket);
        ball.move();
        ball.move();
        ball.move();
        assertFalse(collision.hasCollision());
        ball.move();
        assertTrue(collision.hasCollision());
        assertFalse(ball.getX() < racket.getXUp());
        assertTrue(ball.getXDirection() == Direction.LEFT);
    }
    @Test
    public void testUpperBorderCollision(){
        Ball ball = new BallImpl(new Dimension(screenX,screenY), GameConstant.BALL_RADIUS,0,GameConstant.BALL_MAX_SPEED_Y);
        if(ball.getYDirection() == Direction.DOWN) {
            ball.changeYDirection();
        }
        Collision collision = new BorderCollision(ball);
        ball.move();
        ball.move();
        ball.move();
        ball.move();
        ball.move();
        ball.move();
        ball.move();
        ball.move();
        ball.move();
        ball.move();
        ball.move();
        assertTrue(collision.hasCollision());
        assertFalse(ball.getYDirection() == Direction.UP);
    }
    @Test
    public void testLowerBorderCollision(){
        Ball ball = new BallImpl(new Dimension(screenX,screenY), GameConstant.BALL_RADIUS,0,GameConstant.BALL_MAX_SPEED_Y);
        if(ball.getYDirection() == Direction.UP) {
            ball.changeYDirection();
        }
        Collision collision = new BorderCollision(ball);
        ball.move();
        ball.move();
        ball.move();
        ball.move();
        ball.move();
        ball.move();
        ball.move();
        ball.move();
        ball.move();
        ball.move();
        ball.move();
        assertTrue(collision.hasCollision());
        assertFalse(ball.getYDirection() == Direction.DOWN);
    }
    
}

