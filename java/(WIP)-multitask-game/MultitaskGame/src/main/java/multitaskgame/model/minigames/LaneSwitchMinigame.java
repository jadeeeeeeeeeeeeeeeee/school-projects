package multitaskgame.model.minigames;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import multitaskgame.model.Direction;
import multitaskgame.model.Game;
import multitaskgame.model.sprites.MovingObject;
import multitaskgame.model.sprites.MovingObject.MovingObjectType;
import multitaskgame.model.sprites.Player;
import multitaskgame.view.minigamegraphics.LaneSwitchMinigameGraphics;

public class LaneSwitchMinigame extends SingleButtonMinigame {

    public static final int PLAYERSIZE = 40;
    public static final int PLAYERSPEED = 0;
    public static final int LANEHEIGHT = 60;
    public static final int OBSTACLEHEIGHT = 50;
    public static final int OBSTACLEWIDTH = 30;
    public static final int STARSIZE = 30;
    public static final int SPAWNTIME = 3 * 1000 / Game.TICK_MS;
    public static final int OBJECTSPEED = 2;
    
    private final Random random;
    private List<MovingObject> objects = new ArrayList<>();
    private boolean topLane;
    private int spawnTimer;
    
    /**
     * Creates the bottom left minigame
     * 
     * @param player the player sprite
     */
    public LaneSwitchMinigame() {
        super(new Player(15, (HEIGHT - PLAYERSIZE - LANEHEIGHT) / 2, PLAYERSIZE, PLAYERSIZE, PLAYERSPEED), 30);
        graphics = new LaneSwitchMinigameGraphics();
        random = new Random();
        topLane = true;
        spawnObject();
    }

    public List<MovingObject> getObjects() {
        return objects;
    }
    
    public boolean isTopLane() {
        return topLane;
    }
    
    public void tick() {
        if (!active || lost) {
            return;
        }
        if (spawnTimer == 0) {
            spawnObject();
        }
        moveObjects();
        removeObject();
        handleCollision();
        spawnTimer--;
    }
    
    private void spawnObject() {
        int objectData = random.nextInt(4);
        MovingObjectType type = objectData < 2 ? MovingObjectType.OBSTACLE : MovingObjectType.COLLECTIBLE;
        int width = objectData < 2 ? OBSTACLEWIDTH : STARSIZE;
        int height = objectData < 2 ? OBSTACLEHEIGHT : STARSIZE;
        int y = Minigame.HEIGHT / 2 + (objectData % 2 == 0 ? LANEHEIGHT : -LANEHEIGHT) / 2 - height / 2;
        objects.add(new MovingObject(Minigame.WIDTH, y, width, height, type, OBJECTSPEED));
        spawnTimer = SPAWNTIME;
    }
    
    private void moveObjects() {
        for (MovingObject object : objects) {
            object.move(Direction.LEFT);
        }
    }
    
    private void removeObject() {
        MovingObject object = objects.getFirst();
        if (object.getX() + object.getWidth() <= 0) {
            objects.removeFirst();
            if (object.getType() == MovingObjectType.COLLECTIBLE) {
                lost = true;
            }
        }
    }
    
    private void handleCollision() {
        MovingObject object = objects.getFirst();
        if (player.intersects(object)) {
            if (object.getType() == MovingObjectType.OBSTACLE) {
                lost = true;
            }
            else {
                objects.removeFirst();
            }
        }
    }
    
    @Override
    public void pressSpace() {
        if (!active || lost) {
            return;
        }
        int dy = topLane ? LANEHEIGHT : -LANEHEIGHT;
        player.jump(0, dy);
        topLane = !topLane;
    }
    
    @Override
    public void releaseSpace() {}
    
}
