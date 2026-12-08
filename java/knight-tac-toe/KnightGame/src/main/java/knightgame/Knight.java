package knightgame;

/**
 * The knight pieces on the board. Pard of the model.
 * 
 * The class exists because a field having a knight on it is an important 
 * property distinct from who owns the field, and the player the knight 
 * belongs to is also important.
 */
public class Knight {

    private Player player;

    public Knight(Player player) {
        this.player = player;
    }

    public Player getPlayer() {
        return player;
    }
    
}
