package numbergame;

import java.util.Random;

/**
 * The number game class
 * Consists of core logic for the numberGame including
 * starting the game, working with the grid and
 * generating the numbers.
 * @author Baltaj Bhandal
 * @version 1.0
 */
 final class NumberGame {
    /**
     * Number of rows in the grid
     */
    static final int ROWS = 4;

    /**
     * Number of columns in the grid.
     */
    static final int COLS = 5;

    /**
     * Grid to hold place numbers
     */
    private int[][] grid = new int[ROWS][COLS];

    /**
     * Tracking successful placements.
     */
    private int successfulPlacements = 0;

    /**
     * Storing the 20 random selected numbers
     */
    private int[] selectedNumbers = new int[20];

    /**
     * Keeps track of the next number to place
     */
    private int currentNumberIndex = 0;

    // An instance of the random class.
    private Random random = new Random();

    /**
     * Method to start the game.
     */
    public void startGame() {
        resetGrid(); // Reset grid at the start of each game
        generateRandomNumbers(); // Generate 20 random numbers
    }

    /**
     * Method to reset the grid so a new game can be started.
     */
    private void resetGrid() {
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                grid[row][col] = 0; // Reset all grid positions to empty (0)
            }
        }
        successfulPlacements = 0; // Reset successful placements
        currentNumberIndex =0; // Start with the first number in the sequence
    }

    // Generate 20 random numbers between 1 and 1000
    private void generateRandomNumbers() {
        for (int i = 0; i < 20; i++) {
            selectedNumbers[i] = random.nextInt(1000) + 1;
        }
    }

    /**
     * Method to get the next number to be placed (this is the number the game has selected)
     * @return -1 when all numbers are placed.
     */
    public int getCurrentNumber() {
        if (currentNumberIndex < 20) {
            return selectedNumbers[currentNumberIndex];
        }
        return -1;
    }

    /**
     * Check if the move is valid (i.e., the selected spot is empty)
     * @param index The index to be checked.
     * @return True for valid move, false to invalid move.
     */
    public boolean isValidMove(final int index) {
        int row = index / COLS;
        int col = index % COLS;
        return grid[row][col] == 0; // The square must be empty
    }

    /**
     * Method to place a number on a grid.
     * @param index The index where the number will be placed.
     * @param number The number to be placed.
     * @return True or false, depending on what the number is.
     */
    public boolean placeNumber(final int index, final int number) {
        // Check if this is the correct number to place
        if (number != getCurrentNumber()) {
            return false; // If it's not the expected number, return false
        }

        int row = index / COLS;
        int col = index % COLS;

        // Check if the number is placed in the correct order
        if (successfulPlacements > 0) {
            int previousNumber = getLastPlacedNumber();
            if (number <= previousNumber) {
                // If the current number is not strictly greater than the previous one, lose the game
                return false;
            }
        }

        // Place the number in the grid
        grid[row][col] = number;
        successfulPlacements++; // Increment successful placements
        currentNumberIndex++; // Move to the next number
        return true;
    }

    // Get the last placed number for comparison
    private int getLastPlacedNumber() {
        if (successfulPlacements > 0) {
            return selectedNumbers[successfulPlacements - 1];
        }
        return -1; // Return -1 if no numbers have been placed
    }

    // Getter for the grid to be used in the UI for rendering
    protected int[][] getGrid() {
        return grid;
    }

    /**
     * Method to check if the game is over (either by win or loss).
     * @return All successful placements, if the user has won the game.
     */
    public boolean isGameOver() {
        return successfulPlacements == 20; // Game is over when all numbers have been placed correctly
    }

    /**
     * Getter for current number index (used in the UI)
     * @return The current number index.
     */
    public int getCurrentNumberIndex() {
        return currentNumberIndex;
    }
}
