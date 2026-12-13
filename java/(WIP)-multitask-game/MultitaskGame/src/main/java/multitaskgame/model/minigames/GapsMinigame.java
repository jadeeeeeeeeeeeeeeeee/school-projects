package multitaskgame.model.minigames;

import java.util.EnumSet;
import java.util.Random;
import java.util.Set;
import multitaskgame.model.Direction;
import multitaskgame.model.sprites.MovingObject;
import multitaskgame.model.sprites.MovingObject.MovingObjectType;
import multitaskgame.model.sprites.Player;
import multitaskgame.view.minigamegraphics.GapsMinigameGraphics;

public class GapsMinigame extends DirectionalMinigame {

    public static final int PLAYERSIZE = 40;
    public static final int PLAYERSPEED = 5;
    public static final int GAPSIZE = 70;
    public static final int WALLSPEED = 1;
    public static final int WALLWIDTH = 10;
    
    private final Random random;
    private MovingObject topWall;
    private MovingObject bottomWall;
    
    /**
     * Creates the bottom right minigame
     */
    public GapsMinigame() {
        super(new Player(5, (HEIGHT - PLAYERSIZE) / 2, PLAYERSIZE, PLAYERSIZE, PLAYERSPEED), 45);
        graphics = new GapsMinigameGraphics();
        random = new Random();
        spawnWalls();
    }
    
    public void tick() {
        if (!active || lost) {
            return;
        }
        movePlayer();
        if (topWall.getX() < 1) {
            spawnWalls();
        }
        topWall.move(Direction.LEFT);
        bottomWall.move(Direction.LEFT);
        handleCollisions();
    }
    
    private void spawnWalls() {
        int center = random.nextInt(Minigame.HEIGHT - GAPSIZE) + GAPSIZE / 2;
        createTopWall(center);
        createBottomWall(center);
    }
    
    private void createTopWall(int center) {
        int height = center - GAPSIZE / 2;
        topWall = new MovingObject(Minigame.WIDTH, 0, WALLWIDTH, height, MovingObjectType.OBSTACLE, WALLSPEED);
    }
    
    private void createBottomWall(int center) {
        int y = center + GAPSIZE / 2;
        int height = Minigame.HEIGHT - y;
        bottomWall = new MovingObject(Minigame.WIDTH, y, WALLWIDTH, height, MovingObjectType.OBSTACLE, WALLSPEED);
    }

    public MovingObject getTopWall() {
        return topWall;
    }

    public MovingObject getBottomWall() {
        return bottomWall;
    }
    
    private void handleCollisions() {
        if (player.intersects(topWall) || player.intersects(bottomWall)) {
            lost = true;
        }
    }
    
}
