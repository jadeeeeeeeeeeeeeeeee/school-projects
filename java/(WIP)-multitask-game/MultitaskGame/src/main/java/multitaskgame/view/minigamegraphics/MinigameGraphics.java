package multitaskgame.view.minigamegraphics;

import java.awt.Graphics2D;
import multitaskgame.model.minigames.Minigame;

public interface MinigameGraphics {
    
    public void drawMinigame(Graphics2D g2, Minigame minigame, int xShift, int yShift);
    
}
