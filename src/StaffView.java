import java.awt.AWTError;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GraphicsEnvironment;
import javax.swing.JFrame;
import javax.swing.JPanel;

/**
 * Draws a note on a treble clef staff, like in sheet music.
 *
 * We measure the note's height in "steps". Step 0 is the bottom line
 * of the staff (E4). Each step up is half a line gap, so step 1 is the
 * space above the bottom line, step 2 is the second line,...
 */
public class StaffView extends JPanel {
    private static final String LETTERS = "CDEFGAB";

    private static final int WIDTH = 360;
    private static final int HEIGHT = 300;
    private static final int LEFT = 30;
    private static final int RIGHT = 330;
    private static final int NOTE_X = 220;
    private static final int BOTTOM_LINE_Y = 156;
    private static final int HALF_GAP = 7;
    private static final int NOTE_WIDTH = 20;
    private static final int NOTE_HEIGHT = 14;

    private Note note = null;
    private JFrame window = null;

    /**
     * Creates an empty staff.
     */
    public StaffView() {
        setBackground(Color.WHITE);
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
    }

    /**
     * Opens a window with a staff in it.
     *
     * @return the staff, or null if this computer has no screen
     */
    public static StaffView openWindow() {
        if (GraphicsEnvironment.isHeadless()) {
            return null;
        }
        try {
            StaffView view = new StaffView();
            view.window = new JFrame("Piano Trainer");
            view.window.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
            view.window.setFocusableWindowState(false);
            view.window.add(view);
            view.window.pack();
            view.window.setVisible(true);
            return view;
        } catch (AWTError e) {
            return null;
        }
    }

    /**
     * Shows a note on the staff.
     *
     * @param newNote the note to draw
     */
    public void showNote(Note newNote) {
        note = newNote;
        repaint();
    }

    /**
     * Closes the window.
     */
    public void close() {
        if (window != null) {
            window.dispose();
        }
    }

    /**
     * Works out how many steps a note is above the bottom staff line.
     * Notes below the staff give a negative number.
     *
     * @param n the note
     * @return the number of steps
     */
    static int stepOf(Note n) {
        int letterNumber = LETTERS.indexOf(n.getName().charAt(0));
        int noteNumber = n.getOctave() * 7 + letterNumber;
        int bottomLineNumber = 4 * 7 + 2;
        return noteNumber - bottomLineNumber;
    }

    private int yOfStep(int step) {
        return BOTTOM_LINE_Y - step * HALF_GAP;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.BLACK);

        for (int step = 0; step <= 8; step = step + 2) {
            g.drawLine(LEFT, yOfStep(step), RIGHT, yOfStep(step));
        }

        g.setFont(new Font("SansSerif", Font.ITALIC, 14));
        g.drawString("Treble clef", LEFT + 5, 60);

        if (note != null) {
            drawNote(g);
        }
    }

    private void drawNote(Graphics g) {
        int step = stepOf(note);
        int y = yOfStep(step);

        for (int s = -2; s >= step; s = s - 2) {
            g.drawLine(NOTE_X - 18, yOfStep(s), NOTE_X + 18, yOfStep(s));
        }
        for (int s = 10; s <= step; s = s + 2) {
            g.drawLine(NOTE_X - 18, yOfStep(s), NOTE_X + 18, yOfStep(s));
        }

        g.drawOval(NOTE_X - NOTE_WIDTH / 2, y - NOTE_HEIGHT / 2, NOTE_WIDTH, NOTE_HEIGHT);

        String name = note.getName();
        g.setFont(new Font("SansSerif", Font.BOLD, 22));
        if (name.endsWith("#")) {
            g.drawString("#", NOTE_X - 40, y + 8);
        }
        if (name.endsWith("b")) {
            g.drawString("b", NOTE_X - 38, y + 6);
        }
    }
}
