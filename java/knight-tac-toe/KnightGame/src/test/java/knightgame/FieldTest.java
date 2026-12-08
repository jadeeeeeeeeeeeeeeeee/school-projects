package knightgame;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

public class FieldTest {
    
    private Field field;
    private Knight wKnight;
    private Knight bKnight;
    
    @Before
    public void setUp() {
        field = new Field();
        wKnight = new Knight(Player.WHITE);
        bKnight = new Knight(Player.BLACK);
    }
    
    // ----- Testing constructor -----
    
    @Test
    public void newFieldHasNoPlayerAndKnight() {
        assertNull(field.getOwner());
        assertNull(field.getKnight());
    }
    
    // ----- Placing a knight -----
    
    @Test
    public void placedKnightIsPutOnField() {
        field.putKnight(wKnight);
        assertEquals(wKnight, field.getKnight());
    }
    
    @Test
    public void cannotPlaceKnightOnOccupiedField() {
        field.putKnight(wKnight);
        assertThrows(IllegalStateException.class, () -> field.putKnight(bKnight));
    }
    
    // ----- Testing hasKnight() -----
    
    @Test
    public void noKnightCorrectlyAssessed() {
        assertFalse(field.hasKnight());
    }
    
    @Test
    public void havingKnightCorrectlyAssessed() {
        field.putKnight(wKnight);
        assertTrue(field.hasKnight());
    }
    
    // ----- Taking a knight away -----
    
    @Test
    public void takingKnightWorks() {
        field.putKnight(wKnight);
        assertEquals(wKnight, field.takeKnight());
        assertFalse(field.hasKnight());
    }
    
    @Test
    public void cannotTakeKnightFromEmptyField() {
        assertThrows(IllegalStateException.class, () -> field.takeKnight());
    }
    
    // ----- Changing ownership -----
    
    @Test
    public void placingKnightChangesOwnerProperly() {
        field.putKnight(wKnight);
        assertEquals(Player.WHITE, field.getOwner());
        field.takeKnight();
        assertEquals(Player.WHITE, field.getOwner());
        field.putKnight(wKnight);
        assertEquals(Player.WHITE, field.getOwner());
        field.takeKnight();
        field.putKnight(bKnight);
        assertEquals(Player.BLACK, field.getOwner());
    }
    
}
