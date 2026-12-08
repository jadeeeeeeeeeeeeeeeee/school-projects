package knightgame;

/**
 * The position of a field on the board: row and column, indexed starting from 
 * 0 at the top and the left edge. Part of the model.
 */
public record Position (int row, int col) {
    
    @Override
    public String toString() {
        return "(" + row + "," + col + ")";
    }
    
}
