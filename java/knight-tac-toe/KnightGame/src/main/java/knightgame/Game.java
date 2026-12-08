package knightgame;

import java.util.ArrayList;
import java.util.List;

/**
 * The model of the Knight Amoeba game.
 * 
 * The Game class knows the width and height of the board, the player whose 
 * current turn it is, accepts its move (selecting a knight and moving it), 
 * and checks if the game is over after; whether the player who just moved 
 * won, or if the board has been filled, in which case it's a draw.
 * 
 * White always begins the game, and knights are placed in the corners, with 
 * same color knights in opposing corners.
 */
public class Game {

    public static final Player FIRST_PLAYER = Player.WHITE;
    
    private int rows;
    private int columns;
    private Board board;
    private Player currentPlayer;
    private Player winner;
    private boolean over;
    private Position pickedPosition;
    
    /**
     * Creates a new game with the given board size.
     * 
     * @param size the size of the board
     */
    public Game(BoardSize size) {
        newGame(size.getRows(), size.getColumns());
    }
    
    /**
     * Creates a new game with the given board size parameters.
     * 
     * @param rows the width of the board
     * @param cols the height of the board
     */
    public Game(int rows, int cols) {
        newGame(rows, cols);
    }
    
    /**
     * New game with the same size board as the previous game. Called after 
     * the end of the game.
     */
    public void newGame() {
        newGame(rows, columns);
    }
    
    /**
     * New game with a given size board.
     * 
     * @param size the size parameters of the board
     */
    public void newGame(BoardSize size) {
        newGame(size.getRows(), size.getColumns());
    }
    
    /**
     * New game with the given size parameters. Called by the 
     * newGame(position) function.
     * 
     * @param rows the width of the board
     * @param columns the height of the board
     */
    public void newGame(int rows, int columns) {
        this.rows = rows;
        this.columns = columns;
        board = new Board(rows, columns);
        currentPlayer = FIRST_PLAYER;
        winner = null;
        over = false;
        pickedPosition = null;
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
     * @return the board
     */
    public Board getBoard() {
        return board;
    }
    
    /**
     * @return true, if the game is over, either via victory or draw
     */
    public boolean isOver() {
        return over;
    }
    
    /**
     * @return true, if the game ended in a draw
     */
    public boolean isDraw() {
        return over && winner == null;
    }
    
    /**
     * @return the winning player, or null, if the game is not over yet or 
     * it ended in a draw
     */
    public Player getWinner() {
        return winner;
    }
    
    /**
     * @return the player whose turn it is currently; the last player who went 
     * if the game is over
     */
    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    /**
     * Only used for testing purposes.
     * 
     * @return the position of the currently picked knight
     */
    public Position getPickedPosition() {
        return pickedPosition;
    }
    
    /**
     * Checks if the rules allow a click to be made.
     * 
     * @param position the position potentially clicked
     * @return true, if the game can have the click go through
     */
    public boolean canClick(Position position) {
        Field field = board.getField(position);
        boolean hasOwnKnight = field.hasKnight() && field.getOwner() == currentPlayer;
        return !over && (pickedPosition == null 
                ? hasOwnKnight
                : hasOwnKnight || (!field.hasKnight() && board.isLegalMove(pickedPosition, position)));
    }
    
    /**
     * Part of the current player's move: either selecting (or deselecting) a 
     * knight, or moving one. After moving a knight, the game either ends or 
     * it's the other player's turn.
     * 
     * @param position the position of the click
     * @return the fields that were changed and need to be updated in the GUI
     */
    public List<Position> click(Position position) {
        if (!canClick(position)) {
            throw new IllegalArgumentException("Can't click on the following field: (" 
                    + position.row() + "," + position.col() + ")");
        }
        List<Position> changed = new ArrayList<>();
        changed.add(position);
        if (pickedPosition == null) {
            pickedPosition = position;
            board.getField(position).toggleSelected();
            return changed;
        }
        if (pickedPosition.equals(position)) {
            pickedPosition = null;
            board.getField(position).toggleSelected();
            return changed;
        }
        changed.add(pickedPosition);
        if (board.getField(position).hasKnight()) {
            board.getField(pickedPosition).toggleSelected();
            pickedPosition = position;
            board.getField(position).toggleSelected();
            return changed;
        }
        board.getField(pickedPosition).toggleSelected();
        board.moveKnight(pickedPosition, position);
        pickedPosition = null;
        if (board.hasLineThrough(position)) {
            over = true;
            winner = currentPlayer;
            return changed;
        }
        if (board.getColoredFieldCount() == rows * columns) {
            over = true;
            return changed;
        }
        currentPlayer = currentPlayer.other();
        return changed;
    }
    
}
