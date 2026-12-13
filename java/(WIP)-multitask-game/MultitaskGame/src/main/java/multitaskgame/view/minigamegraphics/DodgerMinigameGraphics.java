package multitaskgame.view.minigamegraphics;

import java.awt.Graphics2D;
import multitaskgame.model.minigames.DodgerMinigame;
import multitaskgame.model.minigames.Minigame;
import multitaskgame.model.sprites.MovingObject;
import multitaskgame.model.sprites.Player;
import multitaskgame.view.GamePanel;



public class DodgerMinigameGraphics implements MinigameGraphics {
    
    private static final int BGCOLOR = 0x1f97fb;
    private static final int BGCOLOR_INACTIVE = 0x104b7c;
    private static final int OBSTACLECOLOR = 0x666666;

    public void drawMinigame(Graphics2D g2, Minigame minigame, int xShift, int yShift) {
        DodgerMinigame mg = (DodgerMinigame) minigame;
        boolean active = mg.isActive();
        int bgColor = active ? BGCOLOR : BGCOLOR_INACTIVE;
        GamePanel.drawBackground(g2, xShift, yShift, bgColor);
        Player player = mg.getPlayer();
        GamePanel.drawUpTriangle(g2, player, xShift, yShift, GamePanel.PLAYERCOLOR);
        if (!active) {
            GamePanel.drawCountdown(g2, mg, xShift, yShift);
        }
        for (MovingObject obstacle : mg.getObstacles()) {
            GamePanel.drawOval(g2, obstacle, xShift, yShift, OBSTACLECOLOR);
        }
    }

}
