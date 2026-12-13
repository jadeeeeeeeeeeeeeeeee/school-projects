package multitaskgame.view.minigamegraphics;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Polygon;
import multitaskgame.model.minigames.GapsMinigame;
import multitaskgame.model.minigames.Minigame;
import multitaskgame.model.sprites.Player;
import multitaskgame.view.GamePanel;
import static multitaskgame.view.GamePanel.drawCountdown;



public class GapsMinigameGraphics implements MinigameGraphics {
    
    private static final int BGCOLOR = 0xf43333;
    private static final int BGCOLOR_INACTIVE = 0x911d1d;
    private static final int WALLCOLOR = 0x333333;

    public void drawMinigame(Graphics2D g2, Minigame minigame, int xShift, int yShift) {
        GapsMinigame mg = (GapsMinigame) minigame;
        boolean active = mg.isActive();
        int bgColor = active ? BGCOLOR : BGCOLOR_INACTIVE;
        GamePanel.drawBackground(g2, xShift, yShift, bgColor);
        Player player = mg.getPlayer();
        GamePanel.drawRightTriangle(g2, player, xShift, yShift, GamePanel.PLAYERCOLOR);
        if (!active) {
            GamePanel.drawCountdown(g2, minigame, xShift, yShift);
        }
        if (mg.getTopWall() != null) {
            GamePanel.drawRectangle(g2, mg.getTopWall(), xShift, yShift, WALLCOLOR);
            GamePanel.drawRectangle(g2, mg.getBottomWall(), xShift, yShift, WALLCOLOR);
        }
    }

}
