package multitaskgame.view.minigamegraphics;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Polygon;
import multitaskgame.model.minigames.Minigame;
import multitaskgame.model.sprites.Player;
import multitaskgame.view.GamePanel;
import static multitaskgame.view.GamePanel.drawCountdown;



public class GapsMinigameGraphics implements MinigameGraphics {

    public void drawMinigame(Graphics2D g2, Minigame minigame, int xShift, int yShift) {
        boolean active = minigame.isActive();
        int bgColor = active ? 0xf43333: 0x911d1d;
        GamePanel.drawBackground(g2, xShift, yShift, bgColor);
        Player player = minigame.getPlayer();
        GamePanel.drawRectangle(g2, player, xShift, yShift, 0x000000);
        if (!active) {
            drawCountdown(g2, minigame, xShift, yShift);
        }
    }

}
