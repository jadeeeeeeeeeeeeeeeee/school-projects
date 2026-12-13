package multitaskgame.model.sprites;

import multitaskgame.model.Direction;


public class MovingObject extends Sprite {

    public enum MovingObjectType {
        COLLECTIBLE,
        OBSTACLE
    }
    
    private final MovingObjectType type;
    private final int speed;

    public MovingObject(int x, int y, int width, int height, MovingObjectType type, int speed) {
        super(x, y, width, height);
        this.type = type;
        this.speed = speed;
    }
    
    public void move(Direction direction) {
        int dx = direction.getDx() * speed;
        int dy = direction.getDy() * speed;
        moveBy(dx, dy);
    }

    public MovingObjectType getType() {
        return type;
    }
    
}
