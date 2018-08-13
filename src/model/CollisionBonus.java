package model;

public class CollisionBonus implements Collision {
    private Ball ball;
    private Object bonus;
    
    public CollisionBonus(Ball ball, Object bonus) {
        this.ball = ball;
        this.bonus = bonus;
    }
    
    public boolean hasCollision() {
        return false;
    }
    public boolean canMove() {
        return true;
    }
}
