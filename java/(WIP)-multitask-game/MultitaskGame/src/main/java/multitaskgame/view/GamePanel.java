package multitaskgame.view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Polygon;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.font.FontRenderContext;
import java.awt.font.TextLayout;
import java.awt.geom.Rectangle2D;
import java.util.Map;
import javax.swing.AbstractAction;
import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import multitaskgame.model.Direction;
import multitaskgame.model.Game;
import multitaskgame.model.minigames.DirectionalMinigame;
import multitaskgame.model.minigames.Minigame;
import multitaskgame.model.minigames.SingleButtonMinigame;
import multitaskgame.model.sprites.Player;
import multitaskgame.model.sprites.Sprite;
import multitaskgame.model.sprites.StationaryObject;


public class GamePanel extends JPanel {

    private static final Map<String, Direction> KEYS = Map.of(
            "W", Direction.UP, "S", Direction.DOWN,
            "A", Direction.LEFT, "D", Direction.RIGHT,
            "LEFT", Direction.LEFT, "RIGHT", Direction.RIGHT,
            "UP", Direction.UP, "DOWN", Direction.DOWN);
    private static final int EDGEX = Game.WIDTH / 2;
    private static final int EDGEY = Game.HEIGHT / 2;
    private static final Font COUNTDOWNFONT = new Font("SansSerif", Font.PLAIN, 150);
    private static final int COUNTDOWNCOLOR = 0xffffff;
    public static final int PLAYERCOLOR = 0x000000;
    
    private Game game;
    
    public GamePanel(Game game) {
        this.game = game;
        setPreferredSize(new Dimension(Game.WIDTH, Game.HEIGHT));
        bindKeys();
    }
    
    public void setGame(Game game) {
        this.game = game;
        bindKeys();
        repaint();
    }
    
    public Game getGame() {
        return game;
    }
    
    private void bindKeys() {
        for (Map.Entry<String, Direction> entry : KEYS.entrySet()) {
            String key = entry.getKey();
            Direction direction = entry.getValue();
            if (key == "LEFT" || key == "RIGHT") {
                DirectionalMinigame minigame = (DirectionalMinigame) game.getTopRight();
                bind("pressed " + key, "press-" + key, () -> game.press(minigame, direction));
                bind("released " + key, "release-" + key, () -> game.release(minigame, direction));
            }
            else if (key == "UP" || key == "DOWN") {
                DirectionalMinigame minigame = (DirectionalMinigame) game.getBottomRight();
                bind("pressed " + key, "press-" + key, () -> game.press(minigame, direction));
                bind("released " + key, "release-" + key, () -> game.release(minigame, direction));
            }
            else {
                DirectionalMinigame minigame = (DirectionalMinigame) game.getTopLeft();
                bind("pressed " + key, "press-" + key, () -> game.press(minigame, direction));
                bind("released " + key, "release-" + key, () -> game.release(minigame, direction));
            }
        }
        SingleButtonMinigame minigame = (SingleButtonMinigame) game.getBottomLeft();
        bind("pressed SPACE", "press-SPACE", () -> game.pressSpace(minigame));
        bind("released SPACE", "release-SPACE", () -> game.releaseSpace(minigame));
    }
    
    private void bind(String keyStroke, String actionName, Runnable action) {
        getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke(keyStroke), actionName);
        getActionMap().put(actionName, new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                action.run();
            }
        });
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        game.getTopLeft().getGraphics().drawMinigame(g2, game.getTopLeft(), 0, 0);
        game.getTopRight().getGraphics().drawMinigame(g2, game.getTopRight(), EDGEX, 0);
        game.getBottomLeft().getGraphics().drawMinigame(g2, game.getBottomLeft(), 0, EDGEY);
        game.getBottomRight().getGraphics().drawMinigame(g2, game.getBottomRight(), EDGEX, EDGEY);
    }
    
    public static void drawBackground(Graphics2D g2, int x, int y, int color) {
        Polygon bg = new Polygon();
        bg.addPoint(x, y);
        bg.addPoint(x + EDGEX, y);
        bg.addPoint(x + EDGEX, y + EDGEY);
        bg.addPoint(x, y + EDGEY);
        g2.setColor(new Color(color));
        g2.fillPolygon(bg);
    }
    
    public static void drawRectangle(Graphics2D g2, Sprite sprite, int xShift, int yShift, int color) {
        Polygon rectangle = new Polygon();
        int x = sprite.getX() + xShift;
        int y = sprite.getY() + yShift;
        int width = sprite.getWidth();
        int height = sprite.getHeight();
        rectangle.addPoint(x, y);
        rectangle.addPoint(x + width, y);
        rectangle.addPoint(x + width, y + height);
        rectangle.addPoint(x, y + height);
        g2.setColor(new Color(color));
        g2.fillPolygon(rectangle);
    }
    
    public static void drawUpTriangle(Graphics2D g2, Sprite sprite, int xShift, int yShift, int color) {
        Polygon triangle = new Polygon();
        int x = sprite.getX() + xShift;
        int y = sprite.getY() + yShift;
        int width = sprite.getWidth();
        int height = sprite.getHeight();
        triangle.addPoint(x, y + height);
        triangle.addPoint(x + width / 2, y);
        triangle.addPoint(x + width, y + height);
        g2.setColor(new Color(color));
        g2.fillPolygon(triangle);
    }
    
    public static void drawLeftTriangles(Graphics2D g2, Sprite sprite, int xShift, int yShift, int color, int amount) {
        if (amount < 1 || amount > 10) {
            throw new IllegalArgumentException("Invalid triangle amount: " + amount);
        }
        Polygon triangles = new Polygon();
        int x = sprite.getX() + xShift;
        int y = sprite.getY() + yShift;
        int width = sprite.getWidth();
        int height = sprite.getHeight() / amount;
        triangles.addPoint(x + width, y);
        for (int k = 0; k < amount; k++) {
            triangles.addPoint(x, y + (2*k+1) * height / 2);
            triangles.addPoint(x + width, y + (k+1) * height);
        }
        g2.setColor(new Color(color));
        g2.fillPolygon(triangles);
    }
    
    public static void drawRightTriangle(Graphics2D g2, Sprite sprite, int xShift, int yShift, int color) {
        Polygon triangle = new Polygon();
        int x = sprite.getX() + xShift;
        int y = sprite.getY() + yShift;
        int width = sprite.getWidth();
        int height = sprite.getHeight();
        triangle.addPoint(x, y);
        triangle.addPoint(x + width, y + height / 2);
        triangle.addPoint(x, y + height);
        g2.setColor(new Color(color));
        g2.fillPolygon(triangle);
    }
    
    public static void drawOval(Graphics2D g2, Sprite sprite, int xShift, int yShift, int color) {
        int x = sprite.getX() + xShift;
        int y = sprite.getY() + yShift;
        int width = sprite.getWidth();
        int height = sprite.getHeight();
        g2.setColor(new Color(color));
        g2.fillOval(x, y, width, height);
    }
    
    public static void drawHorizontalLine(Graphics2D g2, int y, int thickness, int xShift, int yShift, int color) {
        Polygon line = new Polygon();
        line.addPoint(0 + xShift, y + thickness / 2 + yShift);
        line.addPoint(0 + xShift + EDGEX, y + thickness / 2 + yShift);
        line.addPoint(0 + xShift + EDGEX, y - (thickness / 2 + thickness % 2) + yShift);
        line.addPoint(0 + xShift, y - (thickness / 2 + thickness % 2) + yShift);
        g2.setColor(new Color(color));
        g2.fillPolygon(line);
    }
    
    public static void drawCountdown(Graphics2D g2, Minigame minigame, int xShift, int yShift) {
        g2.setFont(COUNTDOWNFONT);
        g2.setColor(new Color(COUNTDOWNCOLOR));
        String message = String.valueOf(minigame.getTimeLeft());
        FontMetrics fm = g2.getFontMetrics();
        int x = (EDGEX - fm.stringWidth(message)) / 2 + xShift;
        int y = (EDGEY - fm.getHeight()) / 2 + fm.getAscent() + yShift;
        g2.drawString(message, x, y);
    }
    
}
