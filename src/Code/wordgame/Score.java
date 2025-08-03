package wordgame;

//imported classes
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Informs the user of their score from playing
 * the WordGame.
 * @author Baltaj Bhandal
 * @version 1.0
 */
 final class Score {

    /**
     * The local date and time played
     */
    private final LocalDateTime dateTimePlayed;

    /**
     * The number of games played
     */
    private final int numGamesPlayed;

    /**
     * The number of answers correct on the first attempt
     */
    private final int numCorrectFirstAttempt;

    /**
     * The number of answers correct on the second attempt
     */
    private final int numCorrectSecondAttempt;

    /**
     * The number of wrong answers
     */
    private final int numIncorrectTwoAttempts;

    /**
     * Constructor for the class.
     * @param dataTimePlayed the date and time played.
     * @param numGamesPlayed The number of games played.
     * @param numCorrectFirstAttempt The number of answers correct on the first attempt.
     * @param numCorrectSecondAttempt The number of answers correct on the second attempt.
     * @param numIncorrectTwoAttempts The number of answers wrong.
     */
    public Score(final LocalDateTime dataTimePlayed, final int numGamesPlayed,
                 final int numCorrectFirstAttempt, final int numCorrectSecondAttempt,
                 final int numIncorrectTwoAttempts) {
            this.dateTimePlayed = dataTimePlayed;
            this.numGamesPlayed = numGamesPlayed;
            this.numCorrectFirstAttempt = numCorrectFirstAttempt;
            this.numCorrectSecondAttempt = numCorrectSecondAttempt;
            this.numIncorrectTwoAttempts = numIncorrectTwoAttempts;
    }

    /**
     * Calculate the score based on the attempts
     * @return The score.
     */
    public int getScore() {
        return (numCorrectFirstAttempt * 2) + (numCorrectSecondAttempt * 1);
    }

    /**
     * Convert the score to the formatted string to display.
     * @return The formatted string.
     */
    @Override
    public String toString() {
        DateTimeFormatter formatter;
        formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        String formattedDateTime;
        formattedDateTime = dateTimePlayed.format(formatter);

        return String.format("Date and Time: %s\nGames Played: %d\nCorrect First Attempts: " +
                        "%d\nCorrect Second Attempts: %d\nIncorrect Attempts: %d\nScore: %d points\n",
                formattedDateTime, numGamesPlayed, numCorrectFirstAttempt,
                numCorrectSecondAttempt, numIncorrectTwoAttempts, getScore());
    }

    /**
     * Method that Appends the score to a file.
     * @param score The score.
     * @param fileName The filename to be appended to.
     * @throws IOException Exception thrown if the process fails.
     */
    public static void appendScoreToFile(final Score score,
                                         final String fileName)
            throws IOException {

        try (BufferedWriter writer = new BufferedWriter
                (new FileWriter(fileName, true))) {
            writer.write(score.toString());
            writer.write("\n---------------------------------\n");
        }
    }

    /**
     * Reading scores from a file and return them as a list.
     * @param fileName The name of the file.
     * @return The scores as a list.
     * @throws IOException Exception thrown if the process fails
     */
    public static List<Score> readScoresFromFile(final String fileName) throws IOException {
        List<Score> scores;
        scores = new ArrayList<>();
        try
                (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            LocalDateTime dateTime = null;
            int numGamesPlayed = 0;
            int numCorrectFirstAttempt = 0;
            int numCorrectSecondAttempt = 0;
            int numIncorrectTwoAttempts = 0;

            while ((line = reader.readLine()) != null) {
                if (line.startsWith("Date and Time")) {
                    // Parsing the date-time value
                    // Formatted data and time value
                    DateTimeFormatter formatter;
                    formatter =  DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
                    String dateTimeString;
                    dateTimeString = line.substring(14);
                    dateTime = LocalDateTime.parse(dateTimeString, formatter);

                } else if (line.startsWith("Games Played")) {

                    numGamesPlayed = Integer.parseInt(line.split(":")[1].trim());

                } else if (line.startsWith("Correct First Attempts")) {

                    numCorrectFirstAttempt = Integer.parseInt(line.split(":")[1].trim());

                } else if (line.startsWith("Correct Second Attempts")) {

                    numCorrectSecondAttempt = Integer.parseInt(line.split(":")[1].trim());

                } else if (line.startsWith("Incorrect Attempts")) {

                    numIncorrectTwoAttempts = Integer.parseInt(line.split(":")[1].trim());

                } else if (line.startsWith("Score")) {

                    // Once we have all the data, create a new Score object and add it to the list

                    scores.add(new Score(dateTime, numGamesPlayed, numCorrectFirstAttempt,
                            numCorrectSecondAttempt, numIncorrectTwoAttempts));
                    // Reset values for next score

                    numGamesPlayed = 0;
                    numCorrectFirstAttempt = 0;
                    numCorrectSecondAttempt = 0;
                    numIncorrectTwoAttempts = 0;
                }
            }
        }
        return scores;
    }

    /**
     *  Check if the current score is a new high score
     * @param fileName The name of the file.
     * @param score The score.
     * @return returns the score if it is bigger than the highest score.
     * @throws IOException Exception thrown if the process fails.
     */
    public static boolean checkForNewHighScore(final String fileName, final int score) throws IOException {
        List<Score> scores = readScoresFromFile(fileName);
        int highestScore = scores.stream().mapToInt(Score::getScore).max().orElse(0);
        return score > highestScore;
    }

    /**
     * Method to Print a congratulatory message for new high score.
     * @param fileName The name of the file.
     * @param newScore The new high score.
     * @throws IOException Exception thrown if the process fails.
     */
    public static void printNewHighScoreMessage(final String fileName, final Score newScore) throws IOException {
        if (checkForNewHighScore(fileName, newScore.getScore())) {
            List<Score> scores = readScoresFromFile(fileName);
            int highestScore = scores.stream().mapToInt(Score::getScore).max().orElse(0);
            Score highScore = scores.stream().filter(s -> s.getScore() == highestScore)
                    .findFirst().orElse(null);
            // Checking for null values
            if (highScore != null) {
                System.out.printf("CONGRATULATIONS! You are the new high score with an average " +
                                "of %.2f points per game; the previous " +
                                "record was %.2f points per game on %s\n",
                        (double) newScore.getScore() / newScore.numGamesPlayed,
                        (double) highScore.getScore() / highScore.numGamesPlayed,
                        highScore.dateTimePlayed.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            }
        }
    }

    }
