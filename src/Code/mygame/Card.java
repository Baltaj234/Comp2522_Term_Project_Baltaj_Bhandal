package mygame;

/**
 * Class representing a single card in the deck
 * @author Baltaj Bhandal
 * @version 1.0
 */
 class Card {

    // The suit of the card
    private final String suit;

    // The rank of the card
    private final String rank;

    // The value of the card
    private final int value;

    /**
     * Constructor to initialize the card with suit, rank, and value.
     * @param suit The suit of the card.
     * @param rank The rank of the card.
     * @param value The value of the card.
     */
     Card(final String suit, final String rank, final int value) {
        this.suit = suit;
        this.rank = rank;
        this.value = value;
    }

    /**
     * Accessor for the suit of the card.
     * @return The card's suit.
     */
     String getSuit() {
        return suit;
    }

    /**
     * Accessor for the rank of the card.
     * @return The card's rank.
     */
     String getRank() {
        return rank;
    }

    /**
     * Accessor for the value of the card.
     * @return The card's value
     */
     int getValue() {
        return value;
    }

    /**
     * Displaying the card's rank and suit.
     * @return The rank and suit.
     */
    @Override
    public String toString() {
        return rank + " of " + suit;
    }
}
