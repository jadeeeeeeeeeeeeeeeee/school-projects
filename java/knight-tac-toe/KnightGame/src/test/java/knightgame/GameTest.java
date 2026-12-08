package knightgame;

import java.util.ArrayList;
import java.util.List;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

public class GameTest {
    
    private static final Position[] winningClicks = 
            {new Position(3,0), new Position(2,2),
                new Position(0,0), new Position(1,2), 
                new Position(2,2), new Position(1,0), 
                new Position(1,2), new Position(3,1), 
                new Position(1,0), new Position(0,2), 
                new Position(3,1), new Position(1,2), 
                new Position(0,2), new Position(2,1), 
                new Position(1,2), new Position(3,1), 
                new Position(2,1), new Position(0,0), 
                new Position(3,1), new Position(1,2), 
                new Position(0,3), new Position(2,2), 
                new Position(1,2), new Position(3,1), 
                new Position(2,2), new Position(0,1)};
    private static final Position[] drawnClicks = 
            {new Position(3,0), new Position(1,1), 
             new Position(0,0), new Position(2,1), 
             new Position(0,3), new Position(2,2), 
             new Position(3,3), new Position(1,2), 
             new Position(1,1), new Position(3,2), 
             new Position(2,1), new Position(0,2), 
             new Position(2,2), new Position(0,1), 
             new Position(1,2), new Position(3,1), 
             new Position(3,2), new Position(2,0), 
             new Position(0,2), new Position(1,0), 
             new Position(0,1), new Position(1,3), 
             new Position(3,1), new Position(2,3)};
    
    private Game game;
    
    @Before
    public void setUp() {
        game = new Game(BoardSize.SMALL);
    }
    
    private void play(Position... clicks) {
        for (Position position : clicks) {
            game.click(position);
        }
    }
    
    private Field getField(Position position) {
        return game.getBoard().getField(position);
    }
    
    // ----- New game -----

    @Test
    public void newGameIsSetUpProperly() {
        assertEquals(4, game.getRows());
        assertEquals(4, game.getColumns());
        for (int row = 0; row < 4; row++) {
            for (int col = 0; col < 4; col++) {
                if (row == col && (row == 0 || row == 3)) {
                    assertTrue(getField(new Position(row, col)).hasKnight());
                    assertEquals(Player.BLACK, game.getBoard().getPlayer(new Position(row, col)));
                } else if (row + col == 3 && (row == 0 || row == 3)) {
                    assertTrue(getField(new Position(row, col)).hasKnight());
                    assertEquals(Player.WHITE, game.getBoard().getPlayer(new Position(row, col)));
                } else {
                    assertFalse(getField(new Position(row, col)).hasKnight());
                    assertNull(game.getBoard().getPlayer(new Position(row, col)));
                }
            }
        }
        assertEquals(Player.WHITE, game.getCurrentPlayer());
        assertNull(game.getWinner());
        assertFalse(game.isOver());
        assertNull(game.getPickedPosition());
    }
    
    @Test
    public void newGameWithSameSettingsStartsProperly() {
        game.click(new Position(3,0));
        game.click(new Position(1,1));
        game.newGame();
        newGameIsSetUpProperly();
    }
    
    // ----- Testing canClick() -----
    
    @Test
    public void cannotClickOnEmptyFieldWhenNoKnightIsSelected() {
        assertFalse(game.canClick(new Position(1,1)));
    }
    
    @Test
    public void cannotClickOnKNightBelongingToOtherPlayer() {
        assertFalse(game.canClick(new Position(0,0)));
    }
    
    @Test
    public void canAlwaysClickOnOwnKnight() {
        Position pickedFirst = new Position(3,0);
        Position pickedSecond = new Position(0,3);
        assertTrue(game.canClick(pickedFirst));
        game.click(pickedFirst);
        assertTrue(game.canClick(pickedSecond));
        game.click(pickedSecond);
        assertTrue(game.canClick(pickedSecond));
    }
    
    @Test
    public void cannotClickOnEmptyFieldWithKnightSelectedIfMoveIsIllegal() {
        game.click(new Position(3,0));
        assertFalse(game.canClick(new Position(1,2)));
    }
    
    @Test
    public void canClickOnEmptyFieldWithKnightSelectedIfMoveIsLegal() {
        game.click(new Position(3,0));
        assertTrue(game.canClick(new Position(2,2)));
    }
    
    // ----- Testing click() -----
    
    @Test
    public void clickingOnUnclickableFieldThrowsError() {
        assertThrows(IllegalArgumentException.class, 
                () -> game.click(new Position(1,1)));
    }
    
    @Test
    public void clickingOnKnightSelectsItProperly() {
        Position picked = new Position(3,0);
        game.click(picked);
        assertEquals(picked, game.getPickedPosition());
    }
    
    @Test
    public void selectingKnightReturnsOnlySelectedField() {
        List<Position> expected = new ArrayList<>();
        expected.add(new Position(3,0));
        assertEquals(expected, game.click(new Position(3,0)));
    }
    
    @Test
    public void clickingOnSelectedKnightDeselectsIt() {
        Position picked = new Position(3,0);
        game.click(picked);
        game.click(picked);
        assertNull(game.getPickedPosition());
    }
    
    @Test
    public void deselectingKnightReturnsOnlyDeselectedField() {
        Position picked = new Position(3,0);
        game.click(picked);
        List<Position> expected = new ArrayList<>();
        expected.add(picked);
        assertEquals(expected, game.click(picked));
    }
    
    @Test
    public void clickingOnKnightWithDifferentKnightAlreadySelectedSelectsClickedKnight() {
        Position picked = new Position(0,3);
        game.click(new Position(3,0));
        game.click(picked);
        assertEquals(picked, game.getPickedPosition());
    }
    
    @Test
    public void selectingDifferentKnightReturnsBothChangedFieldsAndNothingElse() {
        Position first = new Position(3,0);
        Position second = new Position(0,3);
        game.click(first);
        List<Position> expected = new ArrayList<>();
        expected.add(second);
        expected.add(first);
        assertEquals(expected, game.click(second));
    }
    
    @Test
    public void selectingLegalMoveMovesKnightProperly() {
        Position from = new Position(3,0);
        Position to = new Position(2,2);
        game.click(from);
        game.click(to);
        assertFalse(getField(from).hasKnight());
        assertTrue(getField(to).hasKnight());
        assertEquals(Player.WHITE, getField(to).getOwner());
    }
    
    @Test
    public void selectingLegalMoveReturnsBothChangedFieldsAndNothingElse() {
        Position from = new Position(3,0);
        Position to = new Position(2,2);
        game.click(from);
        List<Position> expected = new ArrayList<>();
        expected.add(to);
        expected.add(from);
        assertEquals(expected, game.click(to));
    }
    
    @Test
    public void makingAMoveChangesCurrentPlayer() {
        Position from = new Position(3,0);
        Position to = new Position(2,2);
        game.click(from);
        game.click(to);
        assertEquals(Player.BLACK, game.getCurrentPlayer());
    }
    
    // ----- Game ending conditions -----
    
    @Test
    public void gameEndsWithFourInARow() {
        play(winningClicks);
        assertTrue(game.isOver());
    }
    
    @Test
    public void gameEndsWhenAllFieldsAreColored() {
        play(drawnClicks);
        assertTrue(game.isOver());
    }
    
    @Test
    public void cannotClickOnFieldIfGameIsOver() {
        play(winningClicks);
        assertFalse(game.canClick(new Position(3,1)));
    }
    
    @Test
    public void winnerDeterminedCorrectlyUponVictory() {
        play(winningClicks);
        assertEquals(Player.WHITE, game.getWinner());
        assertFalse(game.isDraw());
    }
    
    @Test
    public void drawAssessedCorrectly() {
        play(drawnClicks);
        assertNull(game.getWinner());
        assertTrue(game.isDraw());
    }
    
}
