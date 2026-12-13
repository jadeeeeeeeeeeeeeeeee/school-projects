package multitaskgame.model;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import multitaskgame.model.minigames.CollectorMinigame;
import multitaskgame.model.minigames.DirectionalMinigame;
import multitaskgame.model.minigames.DodgerMinigame;
import multitaskgame.model.minigames.GapsMinigame;
import multitaskgame.model.minigames.LaneSwitchMinigame;
import multitaskgame.model.minigames.Minigame;
import multitaskgame.model.minigames.SingleButtonMinigame;


public class Game {

    public static final int WIDTH = 800;
    public static final int HEIGHT = 600;
    public static final int TICK_MS = 20;
    
    private final List<Minigame> minigames = new ArrayList<Minigame>();
    private long ticks;
    private boolean over;
    
    public Game() {
        ticks = 0;
        minigames.add(new CollectorMinigame());
        minigames.add(new DodgerMinigame());
        minigames.add(new LaneSwitchMinigame());
        minigames.add(new GapsMinigame());
    }
    
    /**
     * For testing purposes only.
     */
    public Game(Random random) {
        ticks = 0;
        minigames.add(new CollectorMinigame(random));
        minigames.add(new DodgerMinigame(random));
        minigames.add(new LaneSwitchMinigame());
        minigames.add(new GapsMinigame());
    }
    
    public void tick() {
        ticks++;
        for (Minigame minigame : minigames) {
            if (!minigame.isActive() && ticks % (1000 / TICK_MS) == 0) {
                minigame.countdown();
                if (minigame.getTimeLeft() == 0) {
                    minigame.activate();
                }
            }
            if (minigame.isActive()) {
                minigame.tick();
                if (minigame.isLost()) {
                    over = true;
                }
            }
        }
    }
    
    public Minigame getTopLeft() {
        return minigames.get(0);
    }
    
    public Minigame getTopRight() {
        return minigames.get(1);
    }
    
    public Minigame getBottomLeft() {
        return minigames.get(2);
    }
    
    public Minigame getBottomRight() {
        return minigames.get(3);
    }
    
    /**
     * For testing purposes only.
     * 
     * @return the number of ticks since the game began
     */
    public long getTicks() {
        return ticks;
    }
    
    public long getScore() {
        return ticks * TICK_MS / 10;
    }
    
    public boolean isOver() {
        return over;
    }
    
    public void press(DirectionalMinigame minigame, Direction direction) {
        minigame.press(direction);
    }
    
    public void release(DirectionalMinigame minigame, Direction direction) {
        minigame.release(direction);
    }
    
    public void pressSpace(SingleButtonMinigame minigame) {
        minigame.pressSpace();
    }
    
    public void releaseSpace(SingleButtonMinigame minigame) {
        minigame.releaseSpace();
    }
    
}
