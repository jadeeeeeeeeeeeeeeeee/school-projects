package knightgame;

/**
 * A field on the board, part of the model.
 */
public class Field {

    private Player owner = null;
    private Knight knight = null;
    private boolean selected = false;

    public Field() {}

    /**
     * @return the player the field belongs to, or null, if it isn't owned by 
     * either player
     */
    public Player getOwner() {
        return owner;
    }

    /**
     * @return the knight placed on the field, or null, if there is none
     */
    public Knight getKnight() {
        return knight;
    }

    /**
     * @return true if the field has a knight on it
     */
    public boolean hasKnight() {
        return knight != null;
    }
    
    /**
     * @return true if the field is selected currently
     */
    public boolean isSelected() {
        return selected;
    }
    
    /**
     * Selects the field if it isn't selected, or deselects it if it is.
     */
    public void toggleSelected() {
        selected = !selected;
    }
    
    /**
     * Part of the move a player makes: removes the knight from this field, 
     * and returns it for use for the second half of the mode.
     * 
     * @return the knight that was on the field
     * @throws IllegalStateException if the field has no knight on it
     */
    public Knight takeKnight() {
        if (!hasKnight()) {
            throw new IllegalStateException("Field doesn't have a knight to take");
        }
        Knight knightHere = knight;
        knight = null;
        return knightHere;
    }
    
    /**
     * Part of the move a player makes: places the knight they are holding on 
     * the field, and changes the color of the field to match the color of 
     * the knight.
     * 
     * @param knight the knight about to be placed
     * @throws IllegalArgumentException if the field already has a knight on it
     */
    public void putKnight(Knight knight) {
        if (hasKnight()) {
            throw new IllegalStateException("Field already has a knight on it");
        }
        this.knight = knight;
        this.owner = knight.getPlayer();
    }
    
    /**
     * A method called by the GUI that selects the color to set the field to, 
     * based on the player who owns it, if any.
     * 
     * @return the color of the field
     */
    public int getColor() {
        if (owner == null) {
            return 0x987D6B;
        }
        return owner == Player.WHITE 
                ? (selected ? 0xA9D7A9 : 0xE0E0E0) 
                : (selected ? 0x2E4D29 : 0x2E2E2E);
    }
    
}
