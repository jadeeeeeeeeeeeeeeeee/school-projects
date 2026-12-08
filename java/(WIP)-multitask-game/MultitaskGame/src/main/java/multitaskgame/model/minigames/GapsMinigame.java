package multitaskgame.model.minigames;

import java.util.EnumSet;
import java.util.Set;
import multitaskgame.model.Direction;
import multitaskgame.model.sprites.Player;
import multitaskgame.view.minigamegraphics.GapsMinigameGraphics;

public class GapsMinigame extends DirectionalMinigame {

    public static final int PLAYERSIZE = 40;
    public static final int PLAYERSPEED = 5;
    
    /**
     * Creates the bottom right minigame
     * 
     * @param player the player sprite
     */
    public GapsMinigame() {
        super(new Player(5, (HEIGHT - PLAYERSIZE) / 2, PLAYERSIZE, PLAYERSIZE, PLAYERSPEED), 45);
        graphics = new GapsMinigameGraphics();
    }
    
    public void tick() {
        if (!active || lost) {
            return;
        }
        movePlayer();
    }
    
}
