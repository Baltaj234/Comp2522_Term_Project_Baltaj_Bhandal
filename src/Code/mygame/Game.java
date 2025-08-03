package mygame;

/**
 * The interface used to define abstract method for the game.
 * @author Baltaj Bhandal
 * @version 1.0
 */
 interface Game {


    // Method to start the game
    void startGame();

    // Method to deal the cards to the players
    void dealCards();

    // Method to play the round of the game
    void playRound();

    // Method to end the game and display the result
    void endGame();
}
