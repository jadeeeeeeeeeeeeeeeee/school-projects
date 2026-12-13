package multitaskgame.model.minigames;

import java.util.Random;
import multitaskgame.model.Game;
import multitaskgame.model.sprites.StationaryObject;
import multitaskgame.model.sprites.Player;
import multitaskgame.view.minigamegraphics.CollectorMinigameGraphics;

public class CollectorMinigame extends DirectionalMinigame {

    public static final int PLAYERSIZE = 30;
    public static final int PLAYERSPEED = 4;
    public static final int COINSIZE = 20;
    
    private final Random random;
    private StationaryObject coin;
    private int collectionTime;
    

    /**
     * Creates the top left minigame
     */
    public CollectorMinigame() {
        super(new Player((WIDTH - PLAYERSIZE) / 2, (HEIGHT - PLAYERSIZE) / 2, PLAYERSIZE, PLAYERSIZE, PLAYERSPEED), 0);
        graphics = new CollectorMinigameGraphics();
        random = new Random();
    }
    
    public CollectorMinigame(Random random) {
        super(new Player((WIDTH - PLAYERSIZE) / 2, (HEIGHT - PLAYERSIZE) / 2, PLAYERSIZE, PLAYERSIZE, PLAYERSPEED), 0);
        graphics = new CollectorMinigameGraphics();
        this.random = random;
    }
    
    public StationaryObject getCoin() {
        return coin;
    }

    public int getCollectionTime() {
        return collectionTime;
    }
    
    @Override
    public void tick() {
        if (!active || lost) {
            return;
        }
        movePlayer();
        if (coin == null || coinCollected()) {
            do {
                spawnCoin();
            } while (coinCollected());
        }
        else {
            collectionTime--;
        }
        if (collectionTime == 0) {
            lost = true;
        }
    }
    
    private void spawnCoin() {
        int x = random.nextInt(WIDTH - COINSIZE);
        int y = random.nextInt(HEIGHT - COINSIZE);
        coin = new StationaryObject(x, y, COINSIZE, COINSIZE, StationaryObject.StationaryObjectType.COLLECTIBLE);
        collectionTime = 10 * (1000 / Game.TICK_MS);
    }
    
    private boolean coinCollected() {
        return player.intersects(coin);
    }
    
}
