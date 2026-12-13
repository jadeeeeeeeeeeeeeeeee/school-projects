package multitaskgame.view.minigamegraphics;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Polygon;
import multitaskgame.model.minigames.LaneSwitchMinigame;
import multitaskgame.model.minigames.Minigame;
import multitaskgame.model.sprites.MovingObject;
import multitaskgame.model.sprites.MovingObject.MovingObjectType;
import multitaskgame.model.sprites.Player;
import multitaskgame.view.GamePanel;
import static multitaskgame.view.GamePanel.drawCountdown;
import multitaskgame.view.minigamegraphics.MinigameGraphics;



public class LaneSwitchMinigameGraphics implements MinigameGraphics {
    
    private static final int BGCOLOR = 0xedff44;
    private static final int BGCOLOR_INACTIVE = 0x8d9728;
    private static final int OBSTACLECOLOR = 0x222222;
    private static final int STARCOLOR = 0xbfc112;
    private static final int LANECOLOR = 0x000000;

    @Override
    public void drawMinigame(Graphics2D g2, Minigame minigame, int xShift, int yShift) {
        LaneSwitchMinigame mg = (LaneSwitchMinigame) minigame;
        boolean active = mg.isActive();
        int bgColor = active ? BGCOLOR : BGCOLOR_INACTIVE;
        GamePanel.drawBackground(g2, xShift, yShift, bgColor);
        GamePanel.drawHorizontalLine(g2, Minigame.HEIGHT / 2, 2, xShift, yShift, LANECOLOR);
        GamePanel.drawHorizontalLine(g2, Minigame.HEIGHT / 2 - LaneSwitchMinigame.LANEHEIGHT, 4, xShift, yShift, LANECOLOR);
        GamePanel.drawHorizontalLine(g2, Minigame.HEIGHT / 2 + LaneSwitchMinigame.LANEHEIGHT, 4, xShift, yShift, LANECOLOR);
        Player player = mg.getPlayer();
        GamePanel.drawRectangle(g2, player, xShift, yShift, GamePanel.PLAYERCOLOR);
        if (!active) {
            GamePanel.drawCountdown(g2, mg, xShift, yShift);
        }
        for (MovingObject object : mg.getObjects()) {
            if (object.getType() == MovingObjectType.OBSTACLE) {
                GamePanel.drawLeftTriangles(g2, object, xShift, yShift, OBSTACLECOLOR, 2);
            }
            else {
                GamePanel.drawOval(g2, object, xShift, yShift, STARCOLOR);
            }
        }
    }
    
}
