package multitaskgame.view.minigamegraphics;

import java.awt.Graphics2D;
import multitaskgame.model.minigames.Minigame;
import multitaskgame.model.sprites.Player;
import multitaskgame.view.GamePanel;



public class DodgerMinigameGraphics implements MinigameGraphics {

    public void drawMinigame(Graphics2D g2, Minigame minigame, int xShift, int yShift) {
        boolean active = minigame.isActive();
        int bgColor = active ? 0x1f97fb : 0x104b7c;
        GamePanel.drawBackground(g2, xShift, yShift, bgColor);
        Player player = minigame.getPlayer();
        GamePanel.drawUpTriangle(g2, player, xShift, yShift, 0x000000);
        if (!active) {
            GamePanel.drawCountdown(g2, minigame, xShift, yShift);
        }
    }

}
