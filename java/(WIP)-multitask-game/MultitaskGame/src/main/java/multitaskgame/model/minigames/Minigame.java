package multitaskgame.model.minigames;

import multitaskgame.model.sprites.Player;
import multitaskgame.view.minigamegraphics.MinigameGraphics;


public abstract class Minigame {

    public static final int WIDTH = 400;
    public static final int HEIGHT = 300;
    
    protected final Player player;
    protected int joinTime;
    protected boolean active;
    protected boolean lost;
    protected MinigameGraphics graphics;
    
    public Minigame(Player player, int joinTime) {
        this.player = player;
        this.joinTime = joinTime;
        active = !(joinTime > 0);
        lost = false;
    }
    
    public abstract void tick();
    
    public int getTimeLeft() {
        return joinTime;
    }
    
    public boolean isActive() {
        return active;
    }
    
    public boolean isLost() {
        return lost;
    }
    
    public Player getPlayer() {
        return player;
    }
    
    public MinigameGraphics getGraphics() {
        return graphics;
    }
    
    public void countdown() {
        joinTime--;
    }
    
    public void activate() {
        active = true;
    }
    
    //--- FOR TESTING ONLY ---
    
    /**
     * Forces the minigame to count as lost; for testing purposes only.
     */
    public void lose() {
        lost = true;
    }
    
    public void warpPlayer(int x, int y) {
        player.warp(x, y);
    }
    
}
