import java.util.Scanner;

/**
 * Piano Trainer: a command-line flashcard game for reading piano notes.
 */
public class Main {
    private static final String SCORE_FILE = "scores.txt";
    private static final String QUIT_COMMAND = "quit";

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
        if (tracker.getRecordScore() > 0) {
            System.out.println("High score to beat: " + tracker.getRecordScore());
        }

        try (Scanner scanner = new Scanner(System.in)) {
            boolean playing = true;
            while (playing) {
                Note note = generator.nextNote();
                System.out.println();
                System.out.println("Note: " + note);
                String answer = readAnswer(scanner);

                if (answer == null || answer.equalsIgnoreCase(QUIT_COMMAND)) {
                    playing = false;
                } else if (tracker.checkAnswer(note, answer)) {
                    System.out.println("Correct! Streak: " + tracker.getStreak()
                            + " | Score: " + tracker.getScore());
                } else {
                    System.out.println("Incorrect. The answer was " + note.getName()
                            + ". Streak: " + tracker.getStreak()
                            + " | Score: " + tracker.getScore());
                }
            }
        }

        System.out.println();
        System.out.println("Final score: " + tracker.getScore()
                + " | Best streak: " + tracker.getBestStreak());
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
