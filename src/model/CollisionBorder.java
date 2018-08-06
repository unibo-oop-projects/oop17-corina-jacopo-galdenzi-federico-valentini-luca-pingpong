package model;

public class CollisionBorder implements Collision {
    private Boundary boundaries;
    private Ball ball;
    
    public CollisionBorder(Ball ball,Boundary boundaries) {
        this.ball = ball;
        this.boundaries = boundaries;
    }
    
    @Override
    public boolean hasCollision() {
        return (this.ball.getY() < this.boundaries.getYBoundLaneDown()) || (this.ball.getY() >= this.boundaries.getYBoundLaneUp());
    }
    
}
