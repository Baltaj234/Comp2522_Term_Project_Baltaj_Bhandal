package wordgame;


// imported classes
import java.time.LocalDateTime;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;
import java.io.BufferedWriter;

/**
 * Contains the main game logic for the word game.
 * @author Baltaj Bhandal
 * @version 1.0
 */
public final class WordGame {
    /**
     * An instance of the World class.
     */
    private final World world;

    /**
     * Instance variable for the user's total score.
     */
    private int totalScore;

    /**
     * Constructor for the class.
     * Initializes the World class.
     * Sets the total score to 0.
     */

    // The local data and time
    LocalDateTime now = LocalDateTime.now();

    public WordGame() {
        world = new World();
        totalScore = 0;
    }

    /**
     * The main place where game logic takes place.
     */
    public void play() {


        Scanner scanner;
        scanner = new Scanner(System.in);
        boolean playAgain = true;

        while (playAgain) {

            int correctFirstAttempt = 0;

            int correctSecondAttempt = 0;

            int incorrectAttempts = 0;


            // randomizing the question.
            for (int i = 0; i < 10; i++) {
                System.out.println("Question " + (i + 1) + ":");

                // Randomly select question type
                int questionType = (int) (Math.random() * 3);

                String userAnswer = "";
                boolean answeredCorrectly = false;

                // handle all the types of questions using a switch.
                switch (questionType) {
                    case 0: //  country question
                        // Get a random country and its capital
                        String countryName1 = world.getRandomCountryName();
                        Country country1 = world.getCountry(countryName1);
                        String capitalCity = country1.getCapitalCityName();

                        // Form the question
                        System.out.println("What country is " + capitalCity + " the capital of?");

                        // Get user's answer
                        String answer = scanner.nextLine();

                        // First attempt check
                        if (countryName1 != null && countryName1.equalsIgnoreCase(answer)) {
                            System.out.println("CORRECT!");
                            correctFirstAttempt++;
                            answeredCorrectly = true;
                        } else {
                            // Incorrect first attempt, prompt for second attempt
                            System.out.println("INCORRECT! Try again.");
                            answer = scanner.nextLine();

                            // Second attempt check
                            if (countryName1 != null && countryName1.equalsIgnoreCase(answer)) {
                                System.out.println("CORRECT!");
                                correctSecondAttempt++;
                                answeredCorrectly = true;
                            } else {
                                System.out.println("The correct answer was: " + countryName1);
                                incorrectAttempts++;
                            }
                        }
                        break;


                    case 1: // Capital City question
                        String countryName = world.getRandomCountryName();
                        Country country3 = world.getCountry(countryName);
                        String CountryName = country3.getCountryName();
                        System.out.println("What is the capital city of " + CountryName + "?");
                        answer = scanner.nextLine();
                        if (world.getCountry(countryName).getCapitalCityName().equalsIgnoreCase(answer)) {
                            System.out.println("CORRECT!");
                            correctFirstAttempt++;
                            answeredCorrectly = true;
                        } else {
                            System.out.println("INCORRECT! Try again.");
                            answer = scanner.nextLine();
                            if (world.getCountry(countryName).getCapitalCityName().equalsIgnoreCase(answer)) {
                                System.out.println("CORRECT!");
                                correctSecondAttempt++;
                                answeredCorrectly = true;
                            } else {
                                System.out.println("The correct answer was: " + world.getCountry(countryName).getCapitalCityName());
                                incorrectAttempts++;
                            }
                        }
                        break;

                    case 2: // Fact question
                        // Step 1: Select a random country
                        String randomCountry = world.getRandomCountryName(); // Always generate a new random country
                        Country country2 = world.getCountry(randomCountry);

                        if (country2 == null || country2.getFacts().length == 0) {
                            System.out.println("Error: No facts available for " + randomCountry);
                            break; // Skip this question if no facts are available
                        }

                        // Step 2: Get a random fact from the country
                        String[] facts = country2.getFacts();
                        String fact = facts[(int) (Math.random() * facts.length)]; // Always generate a new random fact

                        // Step 3: Ask the user which country the fact is describing
                        System.out.println("Which country is described by this fact: " + fact);

                        // Get user's answer (first attempt)
                        String answer2 = scanner.nextLine().trim();

                        // Step 4: Validate the user's answer
                        if (randomCountry.equalsIgnoreCase(answer2)) {
                            System.out.println("CORRECT!");
                            correctFirstAttempt++;
                            answeredCorrectly = true;
                        } else {
                            // Incorrect first attempt
                            System.out.println("INCORRECT! Try again.");
                            String secondAttempt = scanner.nextLine().trim();

                            // Step 5: Second attempt check
                            if (randomCountry.equalsIgnoreCase(secondAttempt)) {
                                System.out.println("CORRECT!");
                                correctSecondAttempt++;
                                answeredCorrectly = true;
                            } else {
                                // If still incorrect, show the correct answer
                                System.out.println("The correct answer was: " + randomCountry);
                                incorrectAttempts++;
                            }
                        }
                        break;


                }
            }
            // printing the user's results and stats.
            // ask if they want to play again.
            System.out.println("Game Over! Here are your results:");
            System.out.println(correctFirstAttempt + " correct answers on the first attempt.");
            System.out.println(correctSecondAttempt + " correct answers on the second attempt.");
            System.out.println(incorrectAttempts + " incorrect answers.");
            totalScore += correctFirstAttempt + correctSecondAttempt;

            // Ask user if they want to play again
            boolean validInput = false;
            while (!validInput) {
                System.out.println("Do you want to play again? (Yes/No)");
                String playAgainInput = scanner.nextLine().trim().toLowerCase();

                if (playAgainInput.equals("yes")) {
                    validInput = true;
                } else if (playAgainInput.equals("no")) {
                    validInput = true;
                    appendResults( correctFirstAttempt, correctSecondAttempt, incorrectAttempts);
                    System.out.println("Thank you for playing!");
                    playAgain = false; // Exit game loop
                } else {
                    System.out.println("Invalid input! Please type 'Yes' or 'No'.");
                }
            }
        }
    }
    // file to tell user their results.
    private void appendResults(final int correctFirstAttempt, final int correctSecondAttempt, final int incorrectAttempts) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("score.txt", true))) {
            writer.write("Game Results: \n");
            writer.write("Correct on first attempt: " + correctFirstAttempt + "\n");
            writer.write("Correct on second attempt: " + correctSecondAttempt + "\n");
            writer.write("Incorrect answers: " + incorrectAttempts + "\n");
            writer.write("Total score so far: " + totalScore + "\n");
            writer.write("The current date and time: " + now);
            writer.write("-------------------------\n");
        } catch (IOException e) {
            System.out.println("An error occurred while saving the results.");
        }

    }

    public static void main(String[] args) {
        WordGame game = new WordGame();
        game.play();
    }
}
