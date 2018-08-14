package model;

public class CollisionBorder implements Collision {
    private BallImpl ball;
    private boolean collisionInUpLane;
    private boolean collisionInDownLane;
    private boolean canMove;
    
    public CollisionBorder(BallImpl ball) {
        this.ball = ball;
    }

    public boolean check() {
        collisionInDownLane = false;
        collisionInUpLane = false;
        this.canMove = true;
        
        if(this.ball.getY() + this.ball.getActualSpeed().get(1) + this.ball.getRadius() > this.ball.getBound().getYBoundLaneDown()) {
            collisionInDownLane = true;
            this.canMove = false;

        }
        //else if(this.ball.getY() > 0 && this.ball.getY() - Math.abs(this.ball.getActualSpeed().get(1)) < this.ball.getBound().getYBoundLaneUp()) {
       else if(this.ball.getY() - Math.abs(this.ball.getActualSpeed().get(1)) < this.ball.getBound().getYBoundLaneUp()) {
         
            collisionInUpLane = true;
            this.canMove = false;
        }
        //System.out.println(    this.ball.getY() - Math.abs(this.ball.getActualSpeed().get(1))+";"+this.ball.getBound().getYBoundLaneUp());
    
        return collisionInDownLane || collisionInUpLane;
    }
    
    @Override
    public boolean hasCollision() {
        if (check()) {
            this.ball.changeYDirection();
            if(this.collisionInDownLane) {
                this.ball.setY(this.ball.getBound().getYBoundLaneDown() - this.ball.getRadius());
                this.ball.setX(this.ball.getX() + this.ball.getActualSpeed().get(0));
                this.collisionInDownLane = false;
            }
            else if (this.collisionInUpLane) {
                this.ball.setY(this.ball.getBound().getYBoundLaneUp() + this.ball.getRadius());
                this.ball.setX(this.ball.getX() + this.ball.getActualSpeed().get(0));
                this.collisionInUpLane = false;
            }
            //this.ball.getState().setSpeed(this.ball.getState().getSpeed().get(0), this.ball.getState().getSpeed().get(1) * (-1));
            return true;
        }
        return false;
    }
    
    public boolean canMove() {
        return this.canMove;
    }
    
    private int getSpeedToCollideToBorder() {
        return this.ball.getBound().getYBoundLaneDown() - this.ball.getY() - Math.abs(this.ball.getState().getSpeed().get(1) - this.ball.getRadius());
    }
    
}
