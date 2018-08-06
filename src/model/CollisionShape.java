package model;

public class CollisionShape implements Collision {
    private Object racket;
    private Ball ball;
    
    public CollisionShape(Ball ball, Object racket) {
        this.ball = ball;
        this.racket = racket;
    }

    @Override
    public boolean hasCollision() {
        return false;
    }
    
    
}
