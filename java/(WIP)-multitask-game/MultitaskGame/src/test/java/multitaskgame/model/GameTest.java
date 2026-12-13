package multitaskgame.model;

import java.util.Random;
import multitaskgame.model.minigames.CollectorMinigame;
import multitaskgame.model.minigames.DirectionalMinigame;
import multitaskgame.model.minigames.DodgerMinigame;
import multitaskgame.model.minigames.GapsMinigame;
import multitaskgame.model.minigames.LaneSwitchMinigame;
import org.junit.Test;
import static org.junit.Assert.*;
import org.junit.Before;


public class GameTest {
    
    private Game game;
    
    @Before
    public void setUp() {
        game = new Game();
    }

    @Test
    public void newGameHasCorrectMinigamesAndNoTicks() {
        assertEquals(CollectorMinigame.class, game.getTopLeft().getClass());
        assertEquals(DodgerMinigame.class, game.getTopRight().getClass());
        assertEquals(LaneSwitchMinigame.class, game.getBottomLeft().getClass());
        assertEquals(GapsMinigame.class, game.getBottomRight().getClass());
        assertEquals(0, game.getTicks());
    }
    
    @Test
    public void tickIncreasesTickCount() {
        game.tick();
        assertEquals(1, game.getTicks());
    }
    
    @Test
    public void minigamesActivateAtTheRightMoments() {
        for (int i = 0; i < 15 * 1000 / Game.TICK_MS - 1; i++) {
            game.tick();
        }
        assertFalse(game.getTopRight().isActive());
        game.tick();
        assertTrue(game.getTopRight().isActive());
        for (int i = 0; i < 15 * 1000 / Game.TICK_MS - 1; i++) {
            game.tick();
        }
        assertFalse(game.getBottomLeft().isActive());
        game.tick();
        assertTrue(game.getBottomLeft().isActive());
        for (int i = 0; i < 15 * 1000 / Game.TICK_MS - 1; i++) {
            game.tick();
        }
        assertFalse(game.getBottomRight().isActive());
        game.tick();
        assertTrue(game.getBottomRight().isActive());
    }
    
    @Test
    public void countdownDecreasesAfterOneSecond() {
        for (int i = 0; i < 1000 / Game.TICK_MS - 1; i++) {
            game.tick();
        }
        assertEquals(15, game.getTopRight().getTimeLeft());
        assertEquals(30, game.getBottomLeft().getTimeLeft());
        assertEquals(45, game.getBottomRight().getTimeLeft());
        game.tick();
        assertEquals(14, game.getTopRight().getTimeLeft());
        assertEquals(29, game.getBottomLeft().getTimeLeft());
        assertEquals(44, game.getBottomRight().getTimeLeft());
    }
    
    @Test
    public void pressesGoThrough() {
        CollectorMinigame topLeft = (CollectorMinigame) game.getTopLeft();
        DodgerMinigame topRight = (DodgerMinigame) game.getTopRight();
        LaneSwitchMinigame bottomLeft = (LaneSwitchMinigame) game.getBottomLeft();
        GapsMinigame bottomRight = (GapsMinigame) game.getBottomRight();
        topRight.activate();
        bottomLeft.activate();
        bottomRight.activate();
        int y1 = topLeft.getPlayer().getY();
        int x2 = topRight.getPlayer().getX();
        boolean topLane = bottomLeft.isTopLane();
        int y4 = bottomRight.getPlayer().getY();
        game.press(topLeft, Direction.UP);
        game.press(topRight, Direction.LEFT);
        game.press(bottomRight, Direction.DOWN);
        game.tick();
        game.pressSpace(bottomLeft);
        assertEquals(y1 - CollectorMinigame.PLAYERSPEED, topLeft.getPlayer().getY());
        assertEquals(x2 - DodgerMinigame.PLAYERSPEED, topRight.getPlayer().getX());
        assertEquals(!topLane, bottomLeft.isTopLane());
        assertEquals(y4 + GapsMinigame.PLAYERSPEED, bottomRight.getPlayer().getY());
    }
    
    @Test
    public void releasesGoThrough() {
        CollectorMinigame topLeft = (CollectorMinigame) game.getTopLeft();
        DodgerMinigame topRight = (DodgerMinigame) game.getTopRight();
        GapsMinigame bottomRight = (GapsMinigame) game.getBottomRight();
        topRight.activate();
        bottomRight.activate();
        game.press(topLeft, Direction.UP);
        game.press(topRight, Direction.LEFT);
        game.press(bottomRight, Direction.DOWN);
        game.tick();
        int y1 = topLeft.getPlayer().getY();
        int x2 = topRight.getPlayer().getX();
        int y4 = bottomRight.getPlayer().getY();
        game.release(topLeft, Direction.UP);
        game.release(topRight, Direction.LEFT);
        game.release(bottomRight, Direction.DOWN);
        game.tick();
        assertEquals(y1, topLeft.getPlayer().getY());
        assertEquals(x2, topRight.getPlayer().getX());
        assertEquals(y4, bottomRight.getPlayer().getY());
    }
    
    @Test
    public void scoreCalculatedCorrectly() {
        for (int i = 0; i < 1000; i++) {
            game.tick();
        }
        assertEquals(2000, game.getScore());
    }
    
}
