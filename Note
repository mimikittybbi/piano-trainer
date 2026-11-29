/**
 * Represents a single piano note, made of a note name (such as "C" or "F#")
 * and an octave number (such as 4 for the octave that contains middle C).
 */
public class Note {
    private final String name;
    private final int octave;

    /**
     * Creates a note.
     *
     * @param name   the note name, for example "C" or "F#"
     * @param octave the octave number, for example 4
     */
    public Note(String name, int octave) {
        this.name = name;
        this.octave = octave;
    }

    /**
     * Returns the note name without the octave.
     *
     * @return the note name, for example "F#"
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the octave number.
     *
     * @return the octave
     */
    public int getOctave() {
        return octave;
    }

    /**
     * Returns the note as it is shown to the player, such as "C4".
     *
     * @return the note name followed by the octave
     */
    @Override
    public String toString() {
        return name + octave;
    }
}
