package multitaskgame.model.sprites;


public class StationaryObject extends Sprite {
    
    public enum StationaryObjectType {
        COLLECTIBLE,
        OBSTACLE,
        DANGER
    }
    
    private StationaryObjectType type;
    
    public StationaryObject(int x, int y, int width, int height, StationaryObjectType type) {
        super(x, y, width, height);
        this.type = type;
    }
    
}
