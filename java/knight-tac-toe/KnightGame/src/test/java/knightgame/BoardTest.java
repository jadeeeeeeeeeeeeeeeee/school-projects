package knightgame;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

public class BoardTest {
    
    private Board board;
    
    @Before
    public void setUp() {
        board = new Board(4,4);
    }
    
    private void makeMoves(Position[]... moves) {
        for (Position[] move : moves) {
            board.moveKnight(move[0], move[1]);
        }
    }

    @Test
    public void newBoardIsSetUpProperly() {
        assertEquals(4, board.getRows());
        assertEquals(4, board.getColumns());
        assertEquals(4, board.getColoredFieldCount());
        assertEquals(Player.BLACK, board.getPlayer(new Position(0,0)));
        assertEquals(Player.WHITE, board.getPlayer(new Position(0,3)));
        assertEquals(Player.WHITE, board.getPlayer(new Position(3,0)));
        assertEquals(Player.BLACK, board.getPlayer(new Position(3,3)));
    }
    
    @Test
    public void correctlyIdentifiesLegalMoves() {
        assertTrue(board.isLegalMove(new Position(2,3), new Position(1,1)));
        assertTrue(board.isLegalMove(new Position(0,1), new Position(2,0)));
    }
    
    @Test
    public void correctlyIdentifiesIllegalMoves() {
        assertFalse(board.isLegalMove(new Position(2,3), new Position(1,2)));
        assertFalse(board.isLegalMove(new Position(0,1), new Position(2,1)));
    }
    
    @Test
    public void movesKnightCorrectly() {
        Position oldPosition = new Position(0,3);
        Position newPosition = new Position(1,1);
        board.moveKnight(oldPosition, newPosition);
        assertFalse(board.getField(oldPosition).hasKnight());
        assertTrue(board.getField(newPosition).hasKnight());
        assertEquals(Player.WHITE, board.getPlayer(newPosition));
    }
    
    @Test
    public void moveFailsIfNoKnightInFirstPosition() {
        assertThrows(IllegalArgumentException.class, 
            () -> board.moveKnight(new Position(0,1), new Position(2,2)));
    }
    
    @Test
    public void moveFailsIfKnightInSecondPosition() {
        assertThrows(IllegalArgumentException.class, 
                () -> board.moveKnight(new Position(3,0), new Position(0,0)));
    }
    
    @Test
    public void emptyFieldHasNoLine() {
        assertFalse(board.hasLineThrough(new Position(1,1)));
    }
    
    @Test
    public void singleFieldIsNotALine() {
        assertFalse(board.hasLineThrough(new Position(0,0)));
    }
    
    @Test
    public void disconnectedLineNotCountedAsLine() {
        board.moveKnight(new Position(0,0), new Position(1,1));
        assertFalse(board.hasLineThrough(new Position(1,1)));
    }
    
    @Test
    public void turningLineIsNotALineAndThreeInARowIsNotEnough() {
        Position[][] moves = {{new Position(0,0), new Position(1,0)},
                {new Position(1,0), new Position(1,1)},
                {new Position(1,1), new Position(1,2)}};
        makeMoves(moves);
        assertFalse(board.hasLineThrough(new Position(1,0)));
    }
    
    @Test
    public void fourInARowIsEnough() {
        Position[][] moves = {{new Position(0,0), new Position(1,1)},
                {new Position(1,1), new Position(2,2)}};
        makeMoves(moves);
        assertTrue(board.hasLineThrough(new Position(2,2)));
    }
    
}
