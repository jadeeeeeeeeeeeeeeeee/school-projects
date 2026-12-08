package knightgame;

/**
 * The possible sizes of the board, three presets in total.
 */
public enum BoardSize {

    SMALL(4,4),
    MEDIUM(6,6),
    LARGE(8,8);
    
    private final int rows;
    private final int columns;

    private BoardSize(int rows, int columns) {
        this.rows = rows;
        this.columns = columns;
    }
    
    /**
     * @return the width of the given preset
     */
     public int getColumns() {
        return columns;
    }

     /**
      * @return the height of the given preset
      */
    public int getRows() {
        return rows;
    }

    @Override
    public String toString() {
        return columns + " × " + rows;
    }
    
}
