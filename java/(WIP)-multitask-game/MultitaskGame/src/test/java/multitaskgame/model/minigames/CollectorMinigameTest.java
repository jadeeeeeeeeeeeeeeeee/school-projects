/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package multitaskgame.model.minigames;

import java.util.Random;
import multitaskgame.model.Direction;
import multitaskgame.model.sprites.Player;
import multitaskgame.view.minigamegraphics.CollectorMinigameGraphics;
import org.junit.Test;
import static org.junit.Assert.*;
import org.junit.Before;

/**
 *
 * @author kelle
 */
public class CollectorMinigameTest {
    
    CollectorMinigame minigame;
    Player player;
    
    @Before
    public void setUp() {
        minigame = new CollectorMinigame();
        player = minigame.getPlayer();
    }

    @Test
    public void newCollectorMinigameHasCorrectProperties() {
        assertEquals(185, player.getX());
        assertEquals(135, player.getY());
        assertEquals(30, player.getWidth());
        assertEquals(30, player.getHeight());
        assertEquals(4, player.getSpeed());
        assertEquals(0, minigame.getTimeLeft());
        assertTrue(minigame.isActive());
        assertFalse(minigame.isLost());
        assertEquals(CollectorMinigameGraphics.class, minigame.getGraphics().getClass());
        assertNull(minigame.getCoin());
    }
    
    @Test
    public void pressingAndReleasingAllDirectionsWorks() {
        int oldX = player.getX();
        int oldY = player.getY();
        minigame.press(Direction.UP);
        minigame.press(Direction.LEFT);
        minigame.tick();
        assertEquals(oldX - 4, player.getX());
        assertEquals(oldY - 4, player.getY());
        oldX = player.getX();
        oldY = player.getY();
        minigame.release(Direction.UP);
        minigame.release(Direction.LEFT);
        minigame.tick();
        assertEquals(oldX, player.getX());
        assertEquals(oldY, player.getY());
        minigame.press(Direction.DOWN);
        minigame.press(Direction.RIGHT);
        minigame.tick();
        assertEquals(oldX + 4, player.getX());
        assertEquals(oldY + 4, player.getY());
        oldX = player.getX();
        oldY = player.getY();
        minigame.release(Direction.DOWN);
        minigame.release(Direction.RIGHT);
        minigame.tick();
        assertEquals(oldX, player.getX());
        assertEquals(oldY, player.getY());
    }
    
    @Test
    public void coinSpawnsOnFirstTick() {
        minigame.tick();
        assertNotNull(minigame.getCoin());
        assertEquals(500, minigame.getCollectionTime());
    }
    
    @Test
    public void collectionTimeGoesDownAfterTick() {
        minigame.tick();
        minigame.tick();
        assertEquals(499, minigame.getCollectionTime());
        for (int i = 0; i < 58; i++) {
            minigame.tick();
        }
        assertEquals(441, minigame.getCollectionTime());
    }
    
    @Test
    public void gameIsLostAfterTenSeconds() {
        for (int i = 0; i < 500; i ++) {
            minigame.tick();
        }
        assertEquals(1, minigame.getCollectionTime());
        assertFalse(minigame.isLost());
        minigame.tick();
        assertEquals(0, minigame.getCollectionTime());
        assertTrue(minigame.isLost());
    }
    
    @Test
    public void tickDoesNotGoThroughAfterLosing() {
        for (int i = 0; i < 501; i ++) {
            minigame.tick();
        }
        int oldX = player.getX();
        minigame.press(Direction.LEFT);
        minigame.tick();
        assertEquals(oldX, player.getX());
    }
    
    @Test
    public void newCoinSpawnsAfterCollectingOne() {
        minigame.tick();
        int oldX = minigame.getCoin().getX();
        int oldY = minigame.getCoin().getY();
        minigame.warpPlayer(minigame.getCoin().getRight(), minigame.getCoin().getY());
        minigame.tick();
        assertTrue(minigame.getCollectionTime() < 500);
        minigame.warpPlayer(oldX, oldY);
        minigame.tick();
        assertTrue(minigame.getCollectionTime() == 500);
        assertTrue(minigame.getCoin().getX() != oldX || minigame.getCoin().getY() != oldY);
    }
    
}
