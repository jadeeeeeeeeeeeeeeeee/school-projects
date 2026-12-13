package multitaskgame.view.minigamegraphics;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import multitaskgame.model.Game;
import multitaskgame.model.minigames.CollectorMinigame;
import multitaskgame.model.minigames.Minigame;
import multitaskgame.model.sprites.Player;
import multitaskgame.model.sprites.StationaryObject;
import multitaskgame.view.GamePanel;

public class CollectorMinigameGraphics implements MinigameGraphics {
    
    private static final int BGCOLOR = 0x2ade50;
    private static final int COINCOLOR = 0xecff00;
    private static final Font COUNTDOWNFONT = new Font("SansSerif", Font.PLAIN, 10);
    private static final int COUNTDOWNCOLOR = 0x000000;

    @Override
    public void drawMinigame(Graphics2D g2, Minigame mg, int xShift, int yShift) {
        CollectorMinigame minigame = (CollectorMinigame) mg;
        GamePanel.drawBackground(g2, xShift, yShift, BGCOLOR);
        Player player = minigame.getPlayer();
        GamePanel.drawRectangle(g2, player, xShift, yShift, GamePanel.PLAYERCOLOR);
        StationaryObject coin = minigame.getCoin();
        if (coin != null) {
            GamePanel.drawOval(g2, coin, xShift, yShift, COINCOLOR);
            drawCountdown(g2, (CollectorMinigame) mg, xShift, yShift);
        }
    }
    
    private void drawCountdown(Graphics2D g2, CollectorMinigame mg, int xShift, int yShift) {
        g2.setFont(COUNTDOWNFONT);
        g2.setColor(new Color(COUNTDOWNCOLOR));
        String message = String.valueOf(mg.getCollectionTime() * Game.TICK_MS / 1000 + 1);
        FontMetrics fm = g2.getFontMetrics();
        StationaryObject coin = mg.getCoin(); 
        int x = coin.getX() + (coin.getWidth() - fm.stringWidth(message)) / 2 + xShift;
        int y = coin.getY() + (coin.getHeight() - fm.getHeight()) / 2 + fm.getAscent() + yShift;
        g2.drawString(message, x, y);
    }
    
}
