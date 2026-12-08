package knightgame;

/**
 * The two players: black and white. Part of the model.
 * 
 * An enumerable instead of a class, since there are exactly two, distinct 
 * players.
 */
public enum Player {
    
    WHITE("White"),
    BLACK("Black");
    
    private final String name;
    
    private Player(String name) {
        this.name = name;
    }

    /**
     * @return the name of the player
     */
    public String getName() {
        return name;
    }
    
    /**
     * Returns the other player, used when a turn ends to initiate the turn of 
     * the other player.
     * 
     * @return the other player
     */
    public Player other() {
        return this == WHITE ? BLACK : WHITE;
    }
    
    @Override
    public String toString() {
        return getName();
    }
    
}
