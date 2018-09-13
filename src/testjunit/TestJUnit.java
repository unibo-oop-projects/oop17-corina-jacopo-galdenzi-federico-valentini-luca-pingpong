package testjunit;

import static org.junit.Assert.*;

import java.awt.Dimension;
import java.awt.Rectangle;
import java.awt.Toolkit;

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
    private int screenX = (int) Toolkit.getDefaultToolkit().getScreenSize().getWidth();
    private int screenY = (int) Toolkit.getDefaultToolkit().getScreenSize().getHeight();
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
        BallImpl ball = new BallImpl(new Dimension(screenX,screenY), GameConstant.BALL_DIAMETER,20,20);
        if(ball.getProprierties().getXDirection() == Direction.RIGHT) {
            ball.getProprierties().changeXDirection();
        }
        while(!ball.hasScore()) {
            ball.move();
        }
        assertTrue(ball.getProprierties().getX() <= 0);
        
    }
    
    @Test
    public void testGoalRacket2() {
        BallImpl ball = new BallImpl(new Dimension(screenX,screenY), GameConstant.BALL_DIAMETER,GameConstant.BALL_MEDIUM_SPEED_X,GameConstant.BALL_MAX_SPEED_Y);
       
        if(ball.getProprierties().getXDirection() == Direction.LEFT) {
            ball.getProprierties().changeXDirection();
        }
        while(!ball.hasScore()) {
            ball.move();
        }
        assertTrue(ball.getProprierties().getX() >= screenX);
    }
   
    @Test
    public void testRacket1Collision(){
     
       Ball ball = new BallImpl(new Dimension(screenX,screenY), GameConstant.BALL_DIAMETER,GameConstant.BALL_MAX_SPEED_X,GameConstant.BALL_MIN_SPEED_Y);
       if(ball.getProprierties().getXDirection() == Direction.RIGHT) {
           ball.getProprierties().changeXDirection();
       }
       Racket racket = new RacketImpl(ball.getProprierties().getX() - 100, screenY/2, racketWidth, racketHeight, boundary);
       Collision collision = new ShapeCollision(ball,new BonusManager(0, boundary, null), racket, null);
       while(!racket.getBoundRacket().intersects(ball.getShape())) {
           assertFalse(collision.hasCollision());
           ball.move();
       }
       assertTrue(collision.hasCollision());
       assertTrue(ball.getProprierties().getXDirection() == Direction.RIGHT);
      
    }
    @Test
    public void testRacket2Collision(){
        Ball ball = new BallImpl(new Dimension(screenX,screenY), GameConstant.BALL_DIAMETER,GameConstant.BALL_MAX_SPEED_X,GameConstant.BALL_MIN_SPEED_Y);
        if(ball.getProprierties().getXDirection() == Direction.LEFT) {
            ball.getProprierties().changeXDirection();
        }
        Racket racket = new RacketImpl(ball.getProprierties().getX() + 100, screenY/2, racketWidth, racketHeight, boundary);
        Collision collision = new ShapeCollision(ball,new BonusManager(0, boundary, null), null, racket);
        while(!racket.getBoundRacket().intersects(ball.getShape())) {
            assertFalse(collision.hasCollision());
            ball.move();
        }
        assertTrue(collision.hasCollision());        
        assertTrue(ball.getProprierties().getXDirection() == Direction.LEFT);
    }
    @Test
    public void testUpperBorderCollision(){
        Ball ball = new BallImpl(new Dimension(screenX,screenY), GameConstant.BALL_DIAMETER,0,GameConstant.BALL_MAX_SPEED_Y);
        if(ball.getProprierties().getYDirection() == Direction.DOWN) {
            ball.getProprierties().changeYDirection();
        }
        Collision collision = new BorderCollision(ball);
        while(!ball.getShape().intersects(new Rectangle(0,0,ball.getProprierties().getBoundaryWindow().getXBoundLaneRight(),1))) {
            ball.move();
        }
        assertTrue(collision.hasCollision());
        assertFalse(ball.getProprierties().getYDirection() == Direction.UP);
    }
    @Test
    public void testLowerBorderCollision(){
        Ball ball = new BallImpl(new Dimension(screenX,screenY), GameConstant.BALL_DIAMETER,0,GameConstant.BALL_MAX_SPEED_Y);
        if(ball.getProprierties().getYDirection() == Direction.UP) {
            ball.getProprierties().changeYDirection();
        }
        Collision collision = new BorderCollision(ball);
        while(!ball.getShape().intersects(new Rectangle(0,ball.getProprierties().getBoundaryWindow().getYBoundLaneDown(), ball.getProprierties().getBoundaryWindow().getXBoundLaneRight(),1))) {
            ball.move();
        }
        assertTrue(collision.hasCollision());
        assertFalse(ball.getProprierties().getYDirection() == Direction.DOWN);
    }
}

