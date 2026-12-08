package multitaskgame.model.sprites;


public class Sprite {
    
    protected int x;
    protected int y;
    protected final int width;
    protected final int height;
    
    public Sprite(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }
    
    public boolean intersects(Sprite other) {
        return x < other.x + other.width && other.x < x + width
                && y < other.y + other.height && other.y < y + height;
    }
    
    void moveBy(int dx, int dy) {
        x += dx;
        y += dy;
    }
    
    void moveTo(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }
    
    public int getBottom() {
        return y + height;
    }
    
    public int getRight() {
        return x + width;
    }

}
