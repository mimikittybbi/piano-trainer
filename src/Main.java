import java.util.Scanner;

/**
 * Piano Trainer: a command-line flashcard game for reading piano notes.
 */
public class Main {
    private static final String SCORE_FILE = "scores.txt";
    private static final String QUIT_COMMAND = "quit";
    private static final double NANOS_PER_SECOND = 1000000000.0;
    private static final double TIME_LIMIT_SECONDS = 10.0;

    /**
     * Runs the game until the player types "quit" or input ends.
     *
     * @param args not used
     */
    public static void main(String[] args) {
        NoteGenerator generator = new NoteGenerator();
        ScoreTracker tracker = new ScoreTracker(SCORE_FILE);

        System.out.println("Welcome to Piano Trainer!");
        System.out.println("Type the name of each note. Type \"" + QUIT_COMMAND + "\" to stop.");
        System.out.printf("You have %.0f seconds per note.%n", TIME_LIMIT_SECONDS);
        if (tracker.getRecordScore() > 0) {
            System.out.println("High score to beat: " + tracker.getRecordScore());
        }
        if (tracker.getRecordAverage() > 0) {
            System.out.printf("Fastest average time: %.2fs%n", tracker.getRecordAverage());
        }

        try (Scanner scanner = new Scanner(System.in)) {
            boolean playing = true;
            while (playing) {
                Note note = generator.nextNote();
                System.out.println();
                System.out.println("Note: " + note);

                long start = System.nanoTime();
                String answer = readAnswer(scanner);
                double seconds = (System.nanoTime() - start) / NANOS_PER_SECOND;

                if (answer == null || answer.equalsIgnoreCase(QUIT_COMMAND)) {
                    playing = false;
                } else if (seconds > TIME_LIMIT_SECONDS) {
                    tracker.markTooSlow();
                    System.out.printf("Too slow! %.2fs (limit: %.0fs). Streak: 0 | Score: %d%n",
                            seconds, TIME_LIMIT_SECONDS, tracker.getScore());
                } else if (tracker.checkAnswer(note, answer, seconds)) {
                    System.out.printf("Correct! Streak: %d | Score: %d | Time: %.2fs%n",
                            tracker.getStreak(), tracker.getScore(), seconds);
                } else {
                    System.out.println("Incorrect. The answer was " + note.getName()
                            + ". Streak: " + tracker.getStreak()
                            + " | Score: " + tracker.getScore());
                }
            }
        }

        System.out.println();
        System.out.printf("Final score: %d | Best streak: %d",
                tracker.getScore(), tracker.getBestStreak());
        if (tracker.getScore() > 0) {
            System.out.printf(" | Average time: %.2fs", tracker.getAverageSeconds());
        }
        System.out.println();
        if (tracker.saveIfRecord()) {
            System.out.println("New high score saved to " + SCORE_FILE);
        }
    }

    /**
     * Prompts until the player types something, and returns it.
     *
     * @param scanner the input source
     * @return the trimmed answer, or null if input has ended
     */
    private static String readAnswer(Scanner scanner) {
        while (true) {
            System.out.print("Your answer: ");
            if (!scanner.hasNextLine()) {
                return null;
            }
            String line = scanner.nextLine().trim();
            if (!line.isEmpty()) {
                return line;
            }
            System.out.println("Please type a note name, like C or F#.");
        }
    }
}
