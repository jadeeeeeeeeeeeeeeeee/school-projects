package multitaskgame.model.minigames;

import java.util.ArrayList;
import java.util.Random;
import multitaskgame.model.Direction;
import multitaskgame.model.sprites.MovingObject;
import multitaskgame.model.sprites.MovingObject.MovingObjectType;
import multitaskgame.model.sprites.Player;
import multitaskgame.view.minigamegraphics.DodgerMinigameGraphics;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class DodgerMinigameTest {
    
    private DodgerMinigame activeMinigame;
    private DodgerMinigame peacefulMinigame;
    private Player player;
    
    @SuppressWarnings("serial")
    private static class NoSpawn extends Random {
        @Override
        public double nextDouble() {
            return 1.0;
        }
    }
    
    @SuppressWarnings("serial")
    private static class AlwaysSpawn extends Random {
        @Override
        public double nextDouble() {
            return 0.001;
        }
    }
    
    @Before
    public void setUp() {
        activeMinigame = new DodgerMinigame(new AlwaysSpawn());
        peacefulMinigame = new DodgerMinigame(new NoSpawn());
        player = peacefulMinigame.getPlayer();
    }
    
    @Test
    public void newDodgerMinigameHasCorrectProperties() {
        assertEquals(185, player.getX());
        assertEquals(265, player.getY());
        assertEquals(30, player.getWidth());
        assertEquals(30, player.getHeight());
        assertEquals(6, player.getSpeed());
        assertEquals(15, peacefulMinigame.getTimeLeft());
        assertFalse(peacefulMinigame.isActive());
        assertFalse(peacefulMinigame.isLost());
        assertEquals(DodgerMinigameGraphics.class, peacefulMinigame.getGraphics().getClass());
        assertEquals(new ArrayList<MovingObject>(), peacefulMinigame.getObstacles());
    }
    
    @Test
    public void pressingAndReleasingLeftAndRightWorks() {
        peacefulMinigame.activate();
        int oldX = player.getX();
        peacefulMinigame.press(Direction.LEFT);
        peacefulMinigame.tick();
        assertEquals(oldX - 6, player.getX());
        oldX = player.getX();
        peacefulMinigame.release(Direction.LEFT);
        peacefulMinigame.tick();
        assertEquals(oldX, player.getX());
        peacefulMinigame.press(Direction.RIGHT);
        peacefulMinigame.tick();
        assertEquals(oldX + 6, player.getX());
        oldX = player.getX();
        peacefulMinigame.release(Direction.RIGHT);
        peacefulMinigame.tick();
        assertEquals(oldX, player.getX());
    }
    
    @Test
    public void tickCorrectlySpawnsOneObstacle() {
        activeMinigame.activate();
        activeMinigame.tick();
        assertEquals(0, activeMinigame.getObstacles().get(0).getBottom());
        assertEquals(1, activeMinigame.getObstacles().size());
        assertEquals(40, activeMinigame.getObstacles().get(0).getWidth());
        assertEquals(40, activeMinigame.getObstacles().get(0).getHeight());
        assertEquals(MovingObjectType.OBSTACLE, activeMinigame.getObstacles().get(0).getType());
    }
    
    @Test
    public void cannotSpawnObstaclesOverLimit() {
        activeMinigame.activate();
        for (int i = 0; i < 8; i++) {
            activeMinigame.tick();
        }
        assertEquals(8, activeMinigame.getObstacles().size());
        activeMinigame.tick();
        assertEquals(8, activeMinigame.getObstacles().size());
    }
    
    @Test
    public void obstacleMovesCorrectly() {
        peacefulMinigame.activate();
        peacefulMinigame.spawnObstacle(4, 3);
        peacefulMinigame.tick();
        assertEquals(4, peacefulMinigame.getObstacles().get(0).getX());
        assertEquals(3, peacefulMinigame.getObstacles().get(0).getBottom());
    }
    
    @Test
    public void offScreenObstacleIsRemoved() {
        peacefulMinigame.activate();
        peacefulMinigame.spawnObstacle(4, 1);
        for (int i = 0; i < 340; i++) {
            peacefulMinigame.tick();
        }
        assertEquals(1, peacefulMinigame.getObstacles().size());
        peacefulMinigame.tick();
        assertEquals(0, peacefulMinigame.getObstacles().size());
    }
    
    @Test
    public void tickDoesNotGoThroughWhenInactiveAndAfterLosing() {
        int oldX = player.getX();
        peacefulMinigame.press(Direction.LEFT);
        peacefulMinigame.tick();
        assertEquals(oldX, player.getX());
        peacefulMinigame.activate();
        peacefulMinigame.lose();
        peacefulMinigame.tick();
        assertEquals(oldX, player.getX());
    }
    
    @Test
    public void touchingObstacleLosesTheMinigame() {
        peacefulMinigame.activate();
        peacefulMinigame.spawnObstacle(4, 3);
        peacefulMinigame.tick();
        peacefulMinigame.warpPlayer(4, 0);
        peacefulMinigame.tick();
        assertTrue(peacefulMinigame.isLost());
    }
    
}
