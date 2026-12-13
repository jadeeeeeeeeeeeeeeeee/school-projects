package multitaskgame.model.minigames;

import java.util.ArrayList;
import multitaskgame.model.sprites.MovingObject;
import multitaskgame.model.sprites.Player;
import multitaskgame.view.minigamegraphics.LaneSwitchMinigameGraphics;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class LaneSwitchMinigameTest {
    
    private LaneSwitchMinigame minigame;
    private Player player;
    
    @Before
    public void setUp() {
        minigame = new LaneSwitchMinigame();
        player = minigame.getPlayer();
    }
    
    @Test
    public void newLaneSwitchMinigameHasCorrectProperties() {
        assertEquals(15, player.getX());
        assertEquals(100, player.getY());
        assertEquals(40, player.getWidth());
        assertEquals(40, player.getHeight());
        assertEquals(30, minigame.getTimeLeft());
        assertFalse(minigame.isActive());
        assertFalse(minigame.isLost());
        assertEquals(LaneSwitchMinigameGraphics.class, minigame.getGraphics().getClass());
        assertTrue(minigame.isTopLane());
        assertEquals(1, minigame.getObjects().size());
    }
    
    @Test
    public void objectSpawnedCorrectly() {
        
    }
    
}
