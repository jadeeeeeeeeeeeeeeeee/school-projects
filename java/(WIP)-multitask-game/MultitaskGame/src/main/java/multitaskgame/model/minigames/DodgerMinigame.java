package multitaskgame.model.minigames;

import java.util.EnumSet;
import java.util.Set;
import multitaskgame.model.Direction;
import multitaskgame.model.sprites.Player;
import multitaskgame.view.minigamegraphics.DodgerMinigameGraphics;

public class DodgerMinigame extends DirectionalMinigame {

    public static final int PLAYERSIZE = 30;
    public static final int PLAYERSPEED = 6;
    
    /**
     * Creates the top right minigame
     * 
     * @param player the player sprite
     */
    public DodgerMinigame() {
        super(new Player((WIDTH - PLAYERSIZE) / 2, HEIGHT - PLAYERSIZE - 5, PLAYERSIZE, PLAYERSIZE, PLAYERSPEED), 15);
        graphics = new DodgerMinigameGraphics();
    }
    
    public void tick() {
        if (!active || lost) {
            return;
        }
        movePlayer();
    }
    
}
