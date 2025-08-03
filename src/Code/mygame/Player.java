package mygame;

/**
 * Interface for players that defines common behavior for all players
 * @author Baltaj Bhandal
 * @version 1.0
 */
 interface Player {
    // Method for the player to take their turn
    void takeTurn();

    // Method to get the player's score
    int getScore();

    // Method to check if the player has a Blackjack (score of 21)
    boolean hasBlackjack();

    // Method to get the player's name
    String getName();
}
