import java.util.Random;

/**
 * Picks random notes for the player to identify.
 */
public class NoteGenerator {
    private static final String[] NOTE_NAMES = {"C", "C#", "Cb", "D", "D#", "Db", "E", "E#", "Eb", "F", "F#", "Fb","G", "G#", "Gb", "A", "A#", "Ab", "B", "B#", "Bb"};
    private static final int MIN_OCTAVE = 3;
    private static final int MAX_OCTAVE = 5;
    private Random random = new Random();
    /**
     * Picks a random note.
     *
     * @return a new Note with a random name and octave
     */
    public Note nextNote() {
        int nameIndex = random.nextInt(NOTE_NAMES.length);
        String name = NOTE_NAMES[nameIndex];

        int octave = MIN_OCTAVE + random.nextInt(MAX_OCTAVE - MIN_OCTAVE + 1);

        return new Note(name, octave);
    }
}
