package multitaskgame.model.minigames;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import multitaskgame.model.Direction;
import multitaskgame.model.sprites.MovingObject;
import multitaskgame.model.sprites.MovingObject.MovingObjectType;
import multitaskgame.model.sprites.Player;
import multitaskgame.view.minigamegraphics.DodgerMinigameGraphics;

public class DodgerMinigame extends DirectionalMinigame {

    public static final int PLAYERSIZE = 30;
    public static final int PLAYERSPEED = 6;
    public static final int OBSTACLESIZE = 40;
    public static final int OBSTACLESPEED_MAX = 3;
    public static final double OBSTACLE_PROBABILITY = 0.03;
    
    private final Random random;
    private final List<MovingObject> obstacles = new ArrayList<>();
    
    /**
     * Creates the top right minigame
     * 
     * @param player the player sprite
     */
    public DodgerMinigame() {
        super(new Player((WIDTH - PLAYERSIZE) / 2, HEIGHT - PLAYERSIZE - 5, PLAYERSIZE, PLAYERSIZE, PLAYERSPEED), 15);
        graphics = new DodgerMinigameGraphics();
        random = new Random();
    }
    
    public DodgerMinigame(Random random) {
        super(new Player((WIDTH - PLAYERSIZE) / 2, HEIGHT - PLAYERSIZE - 5, PLAYERSIZE, PLAYERSIZE, PLAYERSPEED), 15);
        graphics = new DodgerMinigameGraphics();
        this.random = random;
    }

    public List<MovingObject> getObstacles() {
        return obstacles;
    }
    
    public void tick() {
        if (!active || lost) {
            return;
        }
        movePlayer();
        moveObstacles();
        removeObstacles();
        randomSpawn();
        handleCollisions();
    }
    
    private void moveObstacles() {
        for (MovingObject obstacle : obstacles) {
            obstacle.move(Direction.DOWN);
        }
    }
    
    private void removeObstacles() {
        List<MovingObject> toRemove = new ArrayList<>();
        for (MovingObject obstacle : obstacles) {
            if (obstacle.getY() > Minigame.HEIGHT) {
                toRemove.add(obstacle);
            }
        }
        for (MovingObject obstacle : toRemove) {
            obstacles.remove(obstacle);
        }
    }
    
    private void randomSpawn() {
        if (obstacles.size() >= 8) {
            return;
        }
        if (random.nextDouble() < OBSTACLE_PROBABILITY) {
            int x = random.nextInt(Minigame.WIDTH - OBSTACLESIZE);
            int size = OBSTACLESIZE;
            int speed = random.nextInt(OBSTACLESPEED_MAX) + 1;
            obstacles.add(new MovingObject(x, -size, size, size, MovingObjectType.OBSTACLE, speed));
        }
    }
    
    private void handleCollisions() {
        for (MovingObject obstacle : obstacles) {
            if (player.intersects(obstacle)) {
                lost = true;
            }
        }
    }
    
    // --- FOR TESTING ONLY ---
    
    public void spawnObstacle(int x, int speed) {
        int size = OBSTACLESIZE;
        obstacles.add(new MovingObject(x, -size, size, size, MovingObjectType.OBSTACLE, speed));
    }
    
}
