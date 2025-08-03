package mygame;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * The tests for the Card class in my game.
 * Tests multiple scenarios and ensures cards maintain expected behaviour.
 * @author Baltaj Bhandal
 * @version 1.0
 */
class CardTest {

    @Test
    void testCardConstructor() {
        // Create a card with specific suit, rank, and value
        Card card = new Card("Hearts", "A", 11);

        // Check if the suit is correctly set
        assertEquals("Hearts", card.getSuit(), "The suit should be Hearts.");

        // Check if the rank is correctly set
        assertEquals("A", card.getRank(), "The rank should be A.");

        // Check if the value is correctly set
        assertEquals(11, card.getValue(), "The value should be 11.");
    }

    @Test
    void testCardToString() {
        // Create a card
        Card card = new Card("Spades", "K", 10);

        // Check the string representation of the card
        assertEquals("K of Spades", card.toString(), "The toString() method should return the correct string.");
    }
}
