import java.util.Random;

/**
 * Picks random notes for the player to identify.
 */
public class NoteGenerator {
    private static final String[] NOTE_NAMES = {
        "C", "C#","Cb", "D", "D#", "Db", "E", "E#","Eb", "F", "F#","Fb", "G", "G#","Gb", "A", "A#","Ab", "B", "B#","Bb"
    };
    private static final int MIN_OCTAVE = 0;
    private static final int MAX_OCTAVE = 9;

    private final Random random;

    /**
     * Creates a generator that uses a new random source.
     */
    public NoteGenerator() {
        this(new Random());
    }

    /**
     * Creates a generator with a given random source. Passing a seeded
     * Random makes the notes repeatable, which is useful for testing.
     *
     * @param random the random source to use
     */
    public NoteGenerator(Random random) {
        this.random = random;
    }

    /**
     * Picks a random note.
     *
     * @return a new Note with a random name and octave
     */
    public Note nextNote() {
        String name = NOTE_NAMES[random.nextInt(NOTE_NAMES.length)];
        int octave = MIN_OCTAVE + random.nextInt(MAX_OCTAVE - MIN_OCTAVE + 1);
        return new Note(name, octave);
    }
}
