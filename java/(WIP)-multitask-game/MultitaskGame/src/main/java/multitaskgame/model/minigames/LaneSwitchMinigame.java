package multitaskgame.model.minigames;

import multitaskgame.model.Direction;
import multitaskgame.model.sprites.Player;
import multitaskgame.view.minigamegraphics.LaneSwitchMinigameGraphics;

public class LaneSwitchMinigame extends SingleButtonMinigame {

    public static final int PLAYERSIZE = 40;
    public static final int PLAYERSPEED = 0;
    public static final int LANEHEIGHT = 60;
    
    public boolean topLane;
    
    /**
     * Creates the bottom left minigame
     * 
     * @param player the player sprite
     */
    public LaneSwitchMinigame() {
        super(new Player(15, (HEIGHT - PLAYERSIZE - LANEHEIGHT) / 2, PLAYERSIZE, PLAYERSIZE, PLAYERSPEED), 30);
        graphics = new LaneSwitchMinigameGraphics();
        topLane = true;
    }
    
    public void tick() {}
    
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
