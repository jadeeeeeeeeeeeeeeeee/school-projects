package multitaskgame.model.sprites;


public class Player extends Sprite {

    private final int speed;
    
    public Player (int x, int y, int width, int height, int speed) {
        super(x, y, width, height);
        this.speed = speed;
    }
    
    public void move(int dx, int dy, int fieldWidth, int fieldHeight) {
        int newX = clamp(getX() + dx * speed, 0, fieldWidth - width);
        int newY = clamp(getY() + dy * speed, 0, fieldHeight - height);
        moveTo(newX, newY);
    }
    
    public void jump(int dx, int dy) {
        moveBy(dx, dy);
    }
    
    private static int clamp(int value, int min, int max) {
        return Math.max(min, Math.min(max, value));
    }

    public int getSpeed() {
        return speed;
    }
    
    // --- FOR TESTING ONLY ---
    
    public void warp(int x, int y) {
        moveTo(x, y);
    }
    
}
