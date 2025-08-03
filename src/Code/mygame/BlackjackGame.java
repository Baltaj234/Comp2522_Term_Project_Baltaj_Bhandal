package mygame;

/**
 * Class implementing the game logic for basic implementation of Blackjack
 * @author Baltaj Bhandal
 * @version 1.0
 */
public class BlackjackGame extends AbstractGame {

    /**
     * The number indicating a player has gotten black jack.
     */
    private static final int blackJackNumber = 21;

    // The player in the game
    private final HumanPlayer player;

    // Constructor to initialize the Blackjack game
    public BlackjackGame() {
        this.player = new HumanPlayer("You");
        players.add(player);
    }

    /**
     * Method to start the game (deal initial cards and display message).
     */
    @Override
    public void startGame() {
        System.out.println("Starting Blackjack game...");
        dealCards(); // Deal the initial cards
        player.calculateScore();
    }

    /**
     * Method to deal two cards to the player at the start of the game.
     */
    @Override
    public void dealCards() {
        for (int i = 0; i < 2; i++) {
            Card card = deck.dealCard();  // Deal a card from the deck
            player.addCard(card);  // Add the card to the player's hand
            System.out.println(player.getName() + " got: " + card);

        }
    }

    /**
     * Method to play the round, where the player takes turns.
     */
    @Override
    public void playRound() {
        // Continue taking turns until the player busts or gets 21
        while (player.getScore() < blackJackNumber) {
            player.takeTurn();

            // If the player has 21 or more, stop the round
            if (player.getScore() >= blackJackNumber) {
                break;
            }
        }
    }

    /**
     * Method to end the game and display the results.
     */
    @Override
    public void endGame() {
        System.out.println(player.getName() + "'s final score: " + player.getScore());
        if (player.getScore() > blackJackNumber) {
            System.out.println(player.getName() + " bust! You lose!");
        } else if (player.hasBlackjack()) {
            System.out.println(player.getName() + " win with a Blackjack!");
        } else {
            System.out.println(player.getName() + " ends with a score of " + player.getScore());
        }
    }
}
