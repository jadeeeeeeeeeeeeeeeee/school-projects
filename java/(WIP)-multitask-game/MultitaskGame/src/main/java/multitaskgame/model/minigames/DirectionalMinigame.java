package multitaskgame.model.minigames;

import java.util.EnumSet;
import java.util.Set;
import multitaskgame.model.Direction;
import multitaskgame.model.sprites.Player;


public abstract class DirectionalMinigame extends Minigame {
    
    protected final Set<Direction> pressed = EnumSet.noneOf(Direction.class);

    public DirectionalMinigame(Player player, int joinTime) {
        super(player, joinTime);
    }
    
    public void press(Direction direction) {
        pressed.add(direction);
    }
    
    public void release(Direction direction) {
        pressed.remove(direction);
    }
    
    protected void movePlayer() {
        int dx = 0;
        int dy = 0;
        for (Direction direction : pressed) {
            dx += direction.getDx();
            dy += direction.getDy();
        }
        player.move(dx, dy, WIDTH, HEIGHT);
    }

}
