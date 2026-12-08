package knightgame;

/**
 * The board: field arrangement in accordance to the size parameters, each 
 * belonging to a player or empty, and either with or without a knight on it. 
 * Part of the model.
 */
public class Board {
    
    public static final int WINNING_LENGTH = 4;
    public static final int[][] DIRECTIONS = {{0,1}, {1,0}, {1,1}, {1,-1}};
    
    private final int rows;
    private final int columns;
    private int coloredFieldCount;
    private final Field[][] fields;

    /**
     * A new board, empty save for the four corners, with a knight in each.
     * 
     * @param rows the width of the board
     * @param columns the height of the board
     */
    public Board(int rows, int columns) {
        this.rows = rows;
        this.columns = columns;
        fields = new Field[rows][columns];
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < columns; col++) {
                fields[row][col] = new Field();
                if (cornerField(row, col)) {
                    boolean blackField = row == col || (row != 0 && col != 0);
                    Player player = blackField ? Player.BLACK : Player.WHITE;
                    fields[row][col].putKnight(new Knight(player));
                }
            }
        }
        coloredFieldCount = 4;
    }

    /**
     * @return the width of the board
     */
    public int getRows() {
        return rows;
    }

    /**
     * @return the height of the board
     */
    public int getColumns() {
        return columns;
    }
    
    /**
     * @param position the position of the inquired field
     * @return the field at the given position
     */
    public Field getField(Position position) {
        return fields[position.row()][position.col()];
    }

    /**
     * @return the number of fields that are colored either white or black, 
     * a.k.a. owned by a player
     */
    public int getColoredFieldCount() {
        return coloredFieldCount;
    }
    
    /**
     * @param position the position of the inquired field
     * @return the player who owns the given field
     */
    public Player getPlayer(Position position) {
        return getPlayer(position.row(), position.col());
    }
    
    private Player getPlayer(int row, int col) {
        checkPosition(row, col);
        return fields[row][col].getOwner();
    }
    
    /**
     * Handles the moving of a knight: takes the knight at the given initial 
     * position, and puts it in the other given position, which also updates 
     * the color of the field, if needed.
     * 
     * @param initialPosition the position of the knight
     * @param newPosition the position where the knight is moved
     */
    public void moveKnight(Position initialPosition, Position newPosition) {
        Knight knight;
        try {
            knight = fields[initialPosition.row()][initialPosition.col()].takeKnight();
        } catch (IllegalStateException e) {
            throw new IllegalArgumentException(e.getMessage() + ": " + initialPosition);
        }
        boolean hadNoOwner = getField(newPosition).getOwner() == null;
        try {
            fields[newPosition.row()][newPosition.col()].putKnight(knight);
        } catch (IllegalStateException e) {
            throw new IllegalArgumentException(e.getMessage() + ": " + newPosition);
        }
        if (hadNoOwner) {
            coloredFieldCount++;
        }
    }
    
    /**
     * Checks if the given parameters correspond to a field in the corner. 
     * Used when creating a new board to start a new game.
     * 
     * @return true, if the given position is in a corner
     */
    private boolean cornerField(int row, int col) {
        return (row == 0 || row == rows - 1) && (col == 0 || col == columns - 1);
    }
    
    /**
     * Checks if a move would be a legal move that a knight in chess can make 
     * (with the iconic L shape).
     * 
     * @param knightPosition the starting position of the knight
     * @param position the position where the knight intends to be moved
     * @return true, if the knight can make the move
     */
    public boolean isLegalMove(Position knightPosition, Position position) {
        int dRow = Math.abs(position.row() - knightPosition.row());
        int dCol = Math.abs(position.col() - knightPosition.col());
        return (dRow == 1 || dRow == 2) && (dRow == 1 ? dCol == 2 : dCol == 1);
    }
    
    /**
     * Checks if there's a line at least WINNING_LENGTH long of fields with 
     * the same color containing the field at the given position. Called after 
     * a knight is moved, for the field it landed on.
     * 
     * @param position the position of the inspected field
     * @return true, if there's a line 4 fields or longer
     */
    public boolean hasLineThrough(Position position) {
        Player owner = getPlayer(position);
        if (owner == null) {
            return false;
        }
        for (int[] direction : DIRECTIONS) {
            int dRow = direction[0];
            int dCol = direction[1];
            int length = 1 + count(position, dRow, dCol) + count(position, -dRow, -dCol);
            if (length >= WINNING_LENGTH) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Called by hasLineThrough(), counts how many fields of the same color 
     * follow each other in a given direction, starting from the given 
     * position (but not counting it).
     */
    private int count(Position from, int dRow, int dCol) {
        Player owner = fields[from.row()][from.col()].getOwner();
        int count = 0;
        int row = from.row() + dRow;
        int col = from.col() + dCol;
        while (isInside(row, col) && fields[row][col].getOwner() == owner) {
            count++;
            row += dRow;
            col += dCol;
        }
        return count;
    }
    
    /**
     * @return true, if the given position is within the board
     */
    private boolean isInside(int row, int col) {
        return row >= 0 && row < rows && col >= 0 && col < columns;
    }
    
    /**
     * @throws IllegalArgumentException if the given position is outside the 
     * board
    */
    private void checkPosition(int row, int col) {
        if (!isInside(row, col)) {
            throw new IllegalArgumentException("Field outside board: (" + row + "," + col + ")");
        }
    }
    
}
