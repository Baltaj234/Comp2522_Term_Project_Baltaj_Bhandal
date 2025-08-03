package mygame;

import java.util.ArrayList;
import java.util.List;

/**
 * Abstract class that implements common functionality for all other classes.
 * @author Baltaj Bhandal
 * @version 1.0
 */
public abstract class AbstractGame implements Game {
    // List to hold all players in the game
    protected final List<Player> players = new ArrayList<>();

    // The deck of cards used in the game
    protected final Deck deck = new Deck();

    // Abstract methods that must be implemented by subclasses
    public abstract void startGame();
    public abstract void dealCards();
    public abstract void playRound();
    public abstract void endGame();
}
