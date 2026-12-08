import java.io.File;
import java.io.PrintWriter;
import java.util.Scanner;

/**
 * Checks answers, keeps the score, streak and average time for this
 * session, and saves records to a text file.
 *
 * <p>scores.txt has three lines: the high score, the best streak, and the
 * best (lowest) average time in seconds.</p>
 */
public class ScoreTracker {
    private String filePath;

    private int score = 0;
    private int streak = 0;
    private int bestStreak = 0;
    private double totalSeconds = 0;

    private int savedHighScore = 0;
    private int savedBestStreak = 0;
    private double savedBestAverage = 0;

    /**
     * Creates a tracker and loads old records from the file, if it exists.
     *
     * @param filePath the file to read and write
     */
    public ScoreTracker(String filePath) {
        this.filePath = filePath;
        loadRecords();
    }

    /**
     * Checks an answer and updates the score, streak and time.
     * Only the note name is compared, and capital letters don't matter.
     *
     * @param note: the note that was shown
     * @param answer: what the player typed
     * @param seconds: how long the player took
     * @return true if the answer was correct
     */
    public boolean checkAnswer(Note note, String answer, double seconds) {
        if (note.getName().equalsIgnoreCase(answer)) {
            score = score + 1;
            streak = streak + 1;
            totalSeconds = totalSeconds + seconds;
            if (streak > bestStreak) {
                bestStreak = streak;
            }
            return true;
        }
        streak = 0;
        return false;
    }

    /**
     * Counts an answer that was too slow as a miss: no points, streak reset.
     */
    public void markTooSlow() {
        streak = 0;
    }

    /**
     * Returns the score for this session.
     *
     * @return the number of correct answers
     */
    public int getScore() {
        return score;
    }

    /**
     * Returns the current streak of correct answers.
     *
     * @return the streak
     */
    public int getStreak() {
        return streak;
    }

    /**
     * Returns the best streak of this session.
     *
     * @return the best streak
     */
    public int getBestStreak() {
        return bestStreak;
    }

    /**
     * Returns the average time of the correct answers this session.
     *
     * @return the average in seconds, or 0 if there were no correct answers
     */
    public double getAverageSeconds() {
        if (score == 0) {
            return 0;
        }
        return totalSeconds / score;
    }

    /**
     * Returns the saved high score.
     *
     * @return the high score, or 0 if there is none yet
     */
    public int getSavedHighScore() {
        return savedHighScore;
    }

    /**
     * Returns the saved best average time.
     *
     * @return the best average in seconds, or 0 if there is none yet
     */
    public double getSavedBestAverage() {
        return savedBestAverage;
    }

    /**
     * Saves this session to the file if it beat any saved record.
     *
     * @return true if it was a new high score
     */
    public boolean saveIfRecord() {
        boolean newHighScore = score > savedHighScore;
        boolean newBestStreak = bestStreak > savedBestStreak;
        boolean newBestAverage = score > 0
                && (savedBestAverage == 0 || getAverageSeconds() < savedBestAverage);

        if (!newHighScore && !newBestStreak && !newBestAverage) {
            return false;
        }
        if (newHighScore) {
            savedHighScore = score;
        }
        if (newBestStreak) {
            savedBestStreak = bestStreak;
        }
        if (newBestAverage) {
            savedBestAverage = getAverageSeconds();
        }
        try (PrintWriter writer = new PrintWriter(filePath)) {
            writer.println(savedHighScore);
            writer.println(savedBestStreak);
            writer.println(savedBestAverage);
        } catch (Exception e) {
            System.out.println("Could not save to " + filePath);
            return false;
        }
        return newHighScore;
    }

    private void loadRecords() {
        try (Scanner fileScanner = new Scanner(new File(filePath))) {
            savedHighScore = Integer.parseInt(fileScanner.nextLine().trim());
            savedBestStreak = Integer.parseInt(fileScanner.nextLine().trim());
            savedBestAverage = Double.parseDouble(fileScanner.nextLine().trim());
        } catch (Exception e) {
            savedHighScore = 0;
            savedBestStreak = 0;
            savedBestAverage = 0;
        }
    }
}
