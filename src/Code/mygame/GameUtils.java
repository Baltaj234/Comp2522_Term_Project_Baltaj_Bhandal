package mygame;

/**
 * Utility class to provide shared resources to all other classes in my game.
 * @author Baltaj Bhandal
 * @version 1.0
 */
 class GameUtils {

     // creating an instance of the deck
    private static Deck deck;

    //  Static Method to get the deck
    // creates a new deck if it doesn't already exist
     static Deck getDeck() {
        if (deck == null) {
            deck = new Deck();
        }
        return deck;
    }
}
