package mygame;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * Class representing a human player
 * @author Baltaj Bhandal
 * @version 1.0
 */
 final class HumanPlayer implements Player {

    /**
     * The number indicating a player has gotten black jack.
     */
    private static final int blackJackNumber = 21;
    // The player's name
    private final String name;

    // List to store the player's cards
    private final ArrayList<Card> hand = new ArrayList<>();

    // The player's current score
    private int score;

    // Constructor to initialize the player's name
    public HumanPlayer(final String name) {
        this.name = name;
    }

    /**
     * Method for the player to take their turn (decide to hit or stay).
     */
    @Override
    public void takeTurn() {
        score = calculateScore();
        Scanner scanner;
        scanner = new Scanner(System.in);

        System.out.println(name + ", your score is: " + getScore());
        System.out.println("Do you want to hit or stay? (h/s)");

        String choice;
        choice = scanner.nextLine();

        // If the player chooses to hit, deal a card to the player
        if (choice.equalsIgnoreCase("h")) {

            Card card = GameUtils.getDeck().dealCard();
            // Add the card to the player's hand
            hand.add(card);
            System.out.println(name + " drew: " + card);
            // Recalculate the player's score
            score = calculateScore();
        }
    }

    /**
     * Accessor for the score of the player.
     * @return The player's score.
     */
    @Override
    public int getScore() {
        return score;
    }

    /**
     * Method to check if the player has a Blackjack (score of 21).
     * @return true if the score is equal to 21.
     */
    @Override
    public boolean hasBlackjack() {
        return score == blackJackNumber;
    }

    /**
     * Accessor for the player's name.
     * @return The player's name.
     */
    @Override
    public String getName() {
        return name;
    }

    /**
     * Method to add a card to the player's hand.
     * @param card The card to be added to the player's hand.
     */
    public void addCard(final Card card) {
        hand.add(card);
    }

    // Method to calculate the player's score, adjusting for aces
     int calculateScore() {
        int total = 0;
        int aceCount = 0;
        // Loop through the hand and add up the total value of the cards
        for (Card card : hand) {
            total += card.getValue();
            if (card.getRank().equals("A")) aceCount++;  // Counting the aces
        }

        // Adjust for aces if the score is over 21
        while (total > blackJackNumber && aceCount > 0) {
            total -= 10;
            aceCount--;
        }

        return total;
    }
}
