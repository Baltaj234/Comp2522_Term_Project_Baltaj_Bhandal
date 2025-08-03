package mygame;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * The tests for the Deck class in my game
 * @author Baltaj Bhandal
 * @version 1.0
 */
class DeckTest {

    // Instance of a Deck
    private Deck deck;

    // Create a new deck before each test
    @BeforeEach
    void setUp() {
        deck = new Deck();
    }

    @Test
    void testDeckInitialization() {
        // Ensure the deck has 52 cards at the start
        assertEquals(52, deck.remainingCards(), "A new deck should have 52 cards.");
    }

    @Test
    void testDealCard_ReducesDeckSize() {
        // Deal one card and ensure the deck size decreases
        deck.dealCard();
        assertEquals(51, deck.remainingCards(), "Deck size should reduce after dealing one card.");
    }

    @Test
    void testDeckAfterDealingAllCards() {
        // Deal all cards
        for (int i = 0; i < 52; i++) {
            deck.dealCard();
        }
        // Ensure the deck is empty after dealing all cards
        assertEquals(0, deck.remainingCards(), "Deck should be empty after dealing all cards.");
    }

    @Test
    void testDealCardWhenEmpty() {
        // Deal all cards first
        for (int i = 0; i < 52; i++) {
            deck.dealCard();
        }
        // deal again, expecting null as the deck is empty
        assertNull(deck.dealCard(), "Dealing from an empty deck should return null.");
    }
}
