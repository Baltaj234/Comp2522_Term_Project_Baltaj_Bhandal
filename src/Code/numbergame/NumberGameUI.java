package numbergame;

// All java FX imports
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * The numberGame's UI.
 * Uses javaFx to create the UI, and grid for the numbers.
 * @author Baltaj Bhandal
 * @version 1.0
 */
public final class NumberGameUI extends Application {

    // Length and Width of the scene

    private static final int sceneLength = 500;

    private static final int sceneWidth = 500;

    // instance of the NumberGame class
    private NumberGame game;

    // 2d array to hold grid buttons
    private Button[][] gridButtons;

    public static void main(final String[] args) {
        launch(args);
    }

    /**
     * Method to initialize the game.
     * @param primaryStage Sets the user interface.
     */
    @Override
    public void start(final Stage primaryStage) {
        game = new NumberGame();
        game.startGame();
        gridButtons = new Button[NumberGame.ROWS][NumberGame.COLS];

        // Set up the GridPane to display buttons
        GridPane gridPane = new GridPane();
        gridPane.setHgap(10);
        gridPane.setVgap(10);

        // Creating the grid buttons
        for (int row = 0; row < NumberGame.ROWS; row++) {
            for (int col = 0; col < NumberGame.COLS; col++) {

                gridButtons[row][col] = new Button();
                gridButtons[row][col].setMinSize(60, 60);
                gridButtons[row][col].setStyle("-fx-font-size: 16px;");
                final int index = row * NumberGame.COLS + col;
                gridButtons[row][col].setOnAction(event -> handleButtonClick(index));
                gridPane.add(gridButtons[row][col], col, row);
            }
        }

        // Creating the control buttons and info area
        Button startButton;
        startButton = new Button("Start New Game");

        Button quitButton;
        quitButton = new Button("Quit");

        startButton.setOnAction(event -> startNewGame());
        quitButton.setOnAction(event -> System.exit(0));  // Quit the game

        VBox controlPanel = new VBox(10, startButton, quitButton);
        controlPanel.setAlignment(Pos.CENTER);

        // Set up the scene
        VBox root = new VBox(20, gridPane, controlPanel);
        root.setAlignment(Pos.CENTER);

        Scene scene = new Scene(root, sceneWidth, sceneLength);
        primaryStage.setTitle("Number Game");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    /**
     * Method to handle button click event.
     * @param index The index that receives the button click.
     */
    private void handleButtonClick(final int index) {
        if (game.isGameOver()) {
            return;
        }

        // Get the next number to place
        int currentNumber = game.getCurrentNumber();
        if (game.isValidMove(index)) {
            // Place the number and update the button text
            boolean success = game.placeNumber(index, currentNumber);
            if (success) {
                gridButtons[index / NumberGame.COLS][index % NumberGame.COLS].setText(String.valueOf(currentNumber));

                // Check if the game is over or won
                if (game.isGameOver()) {
                    showGameOverAlert("Congratulations! You've won the game.");
                }
            } else {
                // Show an alert if the player places the wrong number
                showGameOverAlert("Game Over! You've placed the wrong number.");
            }
        }
    }

    // Method to start a new game
    private void startNewGame() {
        game.startGame();
        // resetting the grid to make sure no data is left over
        resetGrid();
    }

    // Method to reset the grid to empty
    private void resetGrid() {
        for (int row = 0; row < NumberGame.ROWS; row++) {
            for (int col = 0; col < NumberGame.COLS; col++) {
                gridButtons[row][col].setText("");
            }
        }
    }

    // Showing a Game Over alert
    private void showGameOverAlert(final String message) {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Game Over");
        alert.setHeaderText(message);
        alert.setContentText("Play again if you dare!");
        alert.showAndWait().ifPresent(response -> {
            if (response == null) {
                startNewGame();
            }
        });
    }
}
