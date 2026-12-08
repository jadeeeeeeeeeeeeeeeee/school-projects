package multitaskgame.view.minigamegraphics;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Polygon;
import multitaskgame.model.minigames.Minigame;
import multitaskgame.model.sprites.Player;
import multitaskgame.view.GamePanel;
import static multitaskgame.view.GamePanel.drawCountdown;
import multitaskgame.view.minigamegraphics.MinigameGraphics;



public class LaneSwitchMinigameGraphics implements MinigameGraphics {

    @Override
    public void drawMinigame(Graphics2D g2, Minigame minigame, int xShift, int yShift) {
        boolean active = minigame.isActive();
        int bgColor = active ? 0xedff44 : 0x8d9728;
        GamePanel.drawBackground(g2, xShift, yShift, bgColor);
        Player player = minigame.getPlayer();
        GamePanel.drawRectangle(g2, player, xShift, yShift, 0x000000);
        if (!active) {
            drawCountdown(g2, minigame, xShift, yShift);
        }
    }
    
}
