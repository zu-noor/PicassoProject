package tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import picasso.util.HistoryEntry;

/**
 * Tests for the HistoryEntry class.
 * 
 * @author Ayman Chowdhury
 */
public class HistoryEntryTests {

    @Test
    public void testConstructor() {
        HistoryEntry entry = new HistoryEntry("sin(x)");
        assertEquals("sin(x)", entry.getExpression());
        assertFalse(entry.isFavorite(), "Should not be favorite by default");
    }

    @Test
    public void testToggleFavorite() {
        HistoryEntry entry = new HistoryEntry("x + y");
        
        entry.setFavorite(true);
        assertTrue(entry.isFavorite());
        
        entry.setFavorite(false);
        assertFalse(entry.isFavorite());
    }

    @Test
    public void testToStringMatchesUI() {
        HistoryEntry entry = new HistoryEntry("cos(y)");
        
        // Normal string
        assertEquals("cos(y)", entry.toString());
        
        // Favorite string (should have star)
        entry.setFavorite(true);
        assertEquals("★ cos(y)", entry.toString());
    }
}