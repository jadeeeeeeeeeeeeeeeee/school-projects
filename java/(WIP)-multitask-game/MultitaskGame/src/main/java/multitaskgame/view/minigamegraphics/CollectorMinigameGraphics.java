package multitaskgame.view.minigamegraphics;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Polygon;
import multitaskgame.model.minigames.CollectorMinigame;
import multitaskgame.model.minigames.Minigame;
import multitaskgame.model.sprites.Player;
import multitaskgame.model.sprites.StationaryObject;
import multitaskgame.view.GamePanel;

public class CollectorMinigameGraphics implements MinigameGraphics {

    public final void drawMinigame(Graphics2D g2, Minigame mg, int xShift, int yShift) {
        CollectorMinigame minigame = (CollectorMinigame) mg;
        GamePanel.drawBackground(g2, xShift, yShift, 0x2ade50);
        Player player = minigame.getPlayer();
        GamePanel.drawRectangle(g2, player, xShift, yShift, 0x000000);
        StationaryObject coin = minigame.getCoin();
        if (coin != null) {
            GamePanel.drawOval(g2, coin, xShift, yShift, 0xecff00);
        }
    }
    
}
