package mygame;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/** Class representing a deck of cards used in the game
 * @author Baltaj Bhandal
 * @version 1.0
 */
 class Deck {
    // The list of cards in the deck
    private final ArrayList<Card> cards;

    // Constructor to create and shuffle the deck
     Deck() {
         cards = new ArrayList<>();
         // Define the suits and ranks
         String[] suits = {"Hearts", "Diamonds", "Clubs", "Spades"};
         String[] ranks = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K", "A"};

         // Create the deck by adding all cards to the list using lambda
         for (final String suit : suits) {
             Arrays.asList(ranks).forEach(rank -> {
                 // Assign value based on rank
                 final int value = (rank.equals("A")) ? 11 : (rank.equals("K")
                         || rank.equals("Q") || rank.equals("J")) ? 10 : Integer.parseInt(rank);
                 cards.add(new Card(suit, rank, value));  // Add the card to the list
             });
         }

            // Shuffle the deck to randomize the order of the cards
         Collections.shuffle(cards);
     }

         // Method to deal one card from the deck
     Card dealCard() {
        return cards.isEmpty() ? null : cards.remove(0);
    }

        // Method to get the number of remaining cards in the deck
     int remainingCards() {
        return cards.size();
    }
}
