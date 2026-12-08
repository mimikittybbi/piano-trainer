import java.util.Scanner;

/**
 * Piano Trainer: a flashcard game for reading piano notes.
 */
public class Main {
    private static final String SCORE_FILE = "scores.txt";
    private static final double TIME_LIMIT_SECONDS = 10.0;

    /**
     * Runs the game until the player types "quit".
     *
     * @param args not used
     */
    public static void main(String[] args) {
        NoteGenerator generator = new NoteGenerator();
        ScoreTracker tracker = new ScoreTracker(SCORE_FILE);
        StaffView staff = StaffView.openWindow();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to Piano Trainer!");
        System.out.println("Type the name of each note. Type \"quit\" to stop.");
        System.out.println("You have " + TIME_LIMIT_SECONDS + " seconds per note.");
        if (tracker.getSavedHighScore() > 0) {
            System.out.println("High score to beat: " + tracker.getSavedHighScore());
        }
        if (staff == null) {
            System.out.println("No screen found, so notes will be shown as text.");
        }

        boolean playing = true;
        while (playing) {
            Note note = generator.nextNote();
            System.out.println();

            if (staff != null) {
                staff.showNote(note);
                System.out.println("Name the note shown in the staff window.");
            } else {
                System.out.println("Note: " + note);
            }

            long startTime = System.currentTimeMillis();
            System.out.print("Your answer: ");
            String answer = "quit";
            if (scanner.hasNextLine()) {
                answer = scanner.nextLine().trim();
            }
            double seconds = (System.currentTimeMillis() - startTime) / 1000.0;

            if (answer.equalsIgnoreCase("quit")) {
                playing = false;
            } else if (seconds > TIME_LIMIT_SECONDS) {
                tracker.markTooSlow();
                System.out.printf("Too slow! %.2fs. Streak: 0 | Score: %d%n",
                        seconds, tracker.getScore());
            } else if (tracker.checkAnswer(note, answer, seconds)) {
                System.out.printf("Correct! Streak: %d | Score: %d | Time: %.2fs%n",tracker.getStreak(), tracker.getScore(), seconds);
            } else {
                System.out.println("Incorrect. The answer was " + note.getName()+ ". Streak: 0 | Score: " + tracker.getScore());
            }
        }

        scanner.close();
        if (staff != null) {
            staff.close();
        }

        System.out.println();
        System.out.printf("Final score: %d | Best streak: %d | Average time: %.2fs%n",
                tracker.getScore(), tracker.getBestStreak(), tracker.getAverageSeconds());
        if (tracker.saveIfRecord()) {
            System.out.println("New high score saved to " + SCORE_FILE);
        }
    }
}
