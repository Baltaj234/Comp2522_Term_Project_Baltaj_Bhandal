package main;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.stage.Stage;
import mygame.BlackjackGame;
import numbergame.NumberGameUI;
import wordgame.WordGame;
import java.util.Scanner;

/**
 * The menu system where the games will display to the user.
 * user is given choice on which game they want.
 * @author Baltaj Bhandal
 * @version 1.0
 */
public final class Main extends Application {

    // Variable that keeps the game loop activated.
    private static boolean running = true;

    public static void main(final String[] args) {
        // Starting the JavaFX application
        launch(args);
    }

    @Override
    public void start(final Stage primaryStage) {
        // Launch the game menu in a separate thread to maintain console interaction
        new Thread(this::launchGameMenu).start();
    }

    private void launchGameMenu() {
        // Creating a scanner for user input
        final Scanner scan;
         scan = new Scanner(System.in);

        final WordGame wordGame;
        wordGame =  new WordGame();


        final BlackjackGame myGame;
        myGame = new BlackjackGame();

        // The main menu loop
        // Presents a text-based interface for the user
        while (running) {
            System.out.println("\n=== Main Menu ===");
            System.out.println("Press W to play the Word game.");
            System.out.println("Press N to play the Number game.");
            System.out.println("Press M to play my game.");
            System.out.println("Press Q to quit.");

            String input = scan.nextLine();

            switch (input.toLowerCase()) {
                case "w":
                    System.out.println("Starting the Word game...");
                    wordGame.play();
                    waitForMainMenuInput(scan);
                    break;

                case "n":
                    System.out.println("Starting the Number game...");
                    // Launch the NumberGame UI directly from the JavaFX application thread
                    Platform.runLater(() -> {
                        try {
                            final NumberGameUI numberGameUI;
                            numberGameUI = new NumberGameUI();
                            // Create a new Stage for the game UI
                            final Stage numberGameStage;
                            numberGameStage = new Stage();
                            // Launch the NumberGameUI using the new Stage
                            numberGameUI.start(numberGameStage);

                        } catch (final Exception e) {
                            e.printStackTrace();
                        }
                    });

                    waitForMainMenuInput(scan);
                    break;

                case "m":
                    System.out.println("Starting My Game...");
                    // first we call the start game method to give the player two cards
                    myGame.startGame();
                    // The player plays rounds where they attempt to get Black Jack
                    myGame.playRound();
                    // The game ends and displays the players results.
                    myGame.endGame();

                    // Waiting for user input after the game
                    waitForMainMenuInput(scan);
                    break;

                case "q":
                    System.out.println("Exiting the game...");
                    running = false;
                    Platform.exit();
                    break;

                default:
                    System.out.println("Invalid choice. Please enter W, N, M, or Q.");
                    break;
            }
        }

        scan.close();
    }

    /**
     * Method to wait for user input after the game ends and return to the main menu.
     * @param scan The input from the user.
     */
    private void waitForMainMenuInput(final Scanner scan) {
        System.out.println("Press any key to return to the main menu...");
        // Scanner to consume the user input.
        scan.nextLine();
    }
}
