import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Locale;

/**
 * Checks answers, tracks the score, streaks and answer speed for the current
 * session, and saves records to a plain text file.
 */
public class ScoreTracker {
    private static final String HIGH_SCORE_KEY = "highScore";
    private static final String BEST_STREAK_KEY = "bestStreak";
    private static final String BEST_AVERAGE_KEY = "bestAverageSeconds";

    private final String filePath;
    private int score;
    private int streak;
    private int bestStreak;
    private double totalSeconds;
    private int recordScore;
    private int recordStreak;
    private double recordAverage;

    /**
     * Creates a tracker and loads any saved records from the file.
     * A missing or unreadable file is treated as having no records yet.
     *
     * @param filePath the path of the score file, for example "scores.txt"
     */
    public ScoreTracker(String filePath) {
        this.filePath = filePath;
        loadRecords();
    }

    /**
     * Checks the player's answer against the note and updates the score,
     * streak and timing. Capitalization and surrounding spaces are ignored,
     * and only the note name is compared (the octave is not part of the
     * answer). Only correct answers count toward the average time.
     *
     * @param note    the note that was shown
     * @param answer  what the player typed
     * @param seconds how long the player took to answer, in seconds
     * @return true if the answer was correct
     */
    public boolean checkAnswer(Note note, String answer, double seconds) {
        boolean correct = note.getName().equalsIgnoreCase(answer.trim());
        if (correct) {
            score++;
            streak++;
            totalSeconds += seconds;
            if (streak > bestStreak) {
                bestStreak = streak;
            }
        } else {
            streak = 0;
        }
        return correct;
    }

    /**
     * Counts an answer that took longer than the time limit as a miss.
     * The answer earns no points and the streak is reset.
     */
    public void markTooSlow() {
        streak = 0;
    }

    /**
     * Returns the current session score.
     *
     * @return the number of correct answers this session
     */
    public int getScore() {
        return score;
    }

    /**
     * Returns the current streak of correct answers.
     *
     * @return the current streak
     */
    public int getStreak() {
        return streak;
    }

    /**
     * Returns the best streak reached this session.
     *
     * @return the best streak
     */
    public int getBestStreak() {
        return bestStreak;
    }

    /**
     * Returns the average time of this session's correct answers.
     *
     * @return the average in seconds, or 0 if there are no correct answers
     */
    public double getAverageSeconds() {
        if (score == 0) {
            return 0;
        }
        return totalSeconds / score;
    }

    /**
     * Returns the high score saved from earlier sessions.
     *
     * @return the saved high score, or 0 if none
     */
    public int getRecordScore() {
        return recordScore;
    }

    /**
     * Returns the fastest saved average answer time.
     *
     * @return the saved best average in seconds, or 0 if none
     */
    public double getRecordAverage() {
        return recordAverage;
    }

    /**
     * Saves this session's results if they beat the saved records
     * higher score, longer streak, or faster average answer time.
     *
     * @return true if a new high score was saved
     */
    public boolean saveIfRecord() {
        boolean newHighScore = score > recordScore;
        boolean newBestStreak = bestStreak > recordStreak;
        boolean newBestAverage = score > 0
                && (recordAverage == 0 || getAverageSeconds() < recordAverage);
        if (!newHighScore && !newBestStreak && !newBestAverage) {
            return false;
        }
        recordScore = Math.max(recordScore, score);
        recordStreak = Math.max(recordStreak, bestStreak);
        if (newBestAverage) {
            recordAverage = getAverageSeconds();
        }
        try (PrintWriter writer = new PrintWriter(new FileWriter(filePath))) {
            writer.println(HIGH_SCORE_KEY + "=" + recordScore);
            writer.println(BEST_STREAK_KEY + "=" + recordStreak);
            writer.println(BEST_AVERAGE_KEY + "="
                    + String.format(Locale.US, "%.2f", recordAverage));
        } catch (IOException e) {
            System.err.println("Could not save to " + filePath + ": " + e.getMessage());
            return false;
        }
        return newHighScore;
    }

    private void loadRecords() {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line = reader.readLine();
            while (line != null) {
                String[] parts = line.split("=");
                if (parts.length == 2) {
                    String key = parts[0].trim();
                    String value = parts[1].trim();
                    if (key.equals(HIGH_SCORE_KEY)) {
                        recordScore = Integer.parseInt(value);
                    } else if (key.equals(BEST_STREAK_KEY)) {
                        recordStreak = Integer.parseInt(value);
                    } else if (key.equals(BEST_AVERAGE_KEY)) {
                        recordAverage = Double.parseDouble(value);
                    }
                }
                line = reader.readLine();
            }
        } catch (IOException | NumberFormatException e) {
            recordScore = 0;
            recordStreak = 0;
            recordAverage = 0;
        }
    }
}
