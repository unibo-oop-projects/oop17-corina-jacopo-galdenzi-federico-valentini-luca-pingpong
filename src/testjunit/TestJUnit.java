///*package testjunit;
//
//import static org.junit.Assert.*;
//
//import java.awt.Dimension;
//
//import org.junit.Before;
//import org.junit.Test;
//
//import model.Boundary;
//import model.GameConstant;
//import model.RacketImpl;
//import utilities.Direction;
//
///**
// * @author Jacopo Corina
// *
// */
//public class TestJUnit {
//    private int screenX = 800;
//    private int screenY = 600;
//    private int racketWidth = 100;
//    private int racketHeight = 100;
//    private int yBefore;
//    
//   @Before
//   public void before() {
//       yBefore = 0;
//   }
//   //Tests about racket
//    @Test
//    public void testRacketMovement() {
//        RacketImpl r1 = new RacketImpl(racketWidth, racketHeight, 100, 100, new Boundary(new Dimension(screenX,screenY)));
//        yBefore = r1.getYDown();
//        r1.move(Direction.DOWN);
//        assertEquals( yBefore + r1.getHeight()/GameConstant.SLIDING_CONSTANT, r1.getYDown());
//        yBefore = r1.getYUp();
//        r1.move(Direction.UP);
//        assertEquals( yBefore - r1.getHeight()/GameConstant.SLIDING_CONSTANT, r1.getYUp());
//        //assertTrue(r1.getYDown() == yBefore + GameConstant.SLIDING_CONSTANT);
//       
//    }
//    @Test
//    public void testRacketOnBorderUp() {
//        RacketImpl r1 = new RacketImpl(racketWidth, racketHeight, 0, 0, new Boundary(new Dimension(screenX,screenY)));
//        yBefore = r1.getYUp();
//        r1.move(Direction.UP);
//        assertEquals(yBefore,r1.getYUp());
//    }
//    @Test
//    public void testRacketOnBorderDown() {
//        RacketImpl r1 = new RacketImpl(racketWidth, racketHeight, 0, screenY-racketHeight, new Boundary(new Dimension(screenX,screenY)));
//        yBefore = r1.getYDown();
//        r1.move(Direction.DOWN);
//        assertEquals(yBefore, r1.getYDown());
//    }
//    //Tests about collisions
//    @Test
//    public void testGoal() {
//        
//    }
//    
//
//}*/
