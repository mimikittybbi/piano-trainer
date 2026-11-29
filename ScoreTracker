import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Checks answers, tracks the score and streaks for the current session,
 * and saves records to a plain text file.
 */
public class ScoreTracker {
    private static final String HIGH_SCORE_KEY = "highScore";
    private static final String BEST_STREAK_KEY = "bestStreak";

    private final String filePath;
    private int score;
    private int streak;
    private int bestStreak;
    private int recordScore;
    private int recordStreak;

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
     * Checks the player's answer against the note and updates the score and
     * streak. Capitalization and surrounding spaces are ignored, and only the
     * note name is compared (the octave is not part of the answer).
     *
     * @param note   the note that was shown
     * @param answer what the player typed
     * @return true if the answer was correct
     */
    public boolean checkAnswer(Note note, String answer) {
        boolean correct = note.getName().equalsIgnoreCase(answer.trim());
        if (correct) {
            score++;
            streak++;
            if (streak > bestStreak) {
                bestStreak = streak;
            }
        } else {
            streak = 0;
        }
        return correct;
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
     * Returns the high score saved from earlier sessions.
     *
     * @return the saved high score, or 0 if none
     */
    public int getRecordScore() {
        return recordScore;
    }

    /**
     * Saves this session's results if they beat the saved records.
     *
     * @return true if a new high score was saved
     */
    public boolean saveIfRecord() {
        boolean newHighScore = score > recordScore;
        boolean newBestStreak = bestStreak > recordStreak;
        if (!newHighScore && !newBestStreak) {
            return false;
        }
        recordScore = Math.max(recordScore, score);
        recordStreak = Math.max(recordStreak, bestStreak);
        try (PrintWriter writer = new PrintWriter(new FileWriter(filePath))) {
            writer.println(HIGH_SCORE_KEY + "=" + recordScore);
            writer.println(BEST_STREAK_KEY + "=" + recordStreak);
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
                    int value = Integer.parseInt(parts[1].trim());
                    if (parts[0].trim().equals(HIGH_SCORE_KEY)) {
                        recordScore = value;
                    } else if (parts[0].trim().equals(BEST_STREAK_KEY)) {
                        recordStreak = value;
                    }
                }
                line = reader.readLine();
            }
        } catch (IOException | NumberFormatException e) {
            recordScore = 0;
            recordStreak = 0;
        }
    }
}
