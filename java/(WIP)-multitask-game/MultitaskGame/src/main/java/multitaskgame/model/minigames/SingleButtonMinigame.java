package multitaskgame.model.minigames;

import multitaskgame.model.sprites.Player;


public abstract class SingleButtonMinigame extends Minigame {

    protected boolean spacePressed;
    
    public SingleButtonMinigame(Player player, int joinTime) {
        super(player, joinTime);
        spacePressed = false;
    }
    
    public void pressSpace() {
        spacePressed = true;
    }
    
    public void releaseSpace() {
        spacePressed = false;
    }
    
    public void tick() {}

}
