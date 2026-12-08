package knightgame;

import javax.swing.SwingUtilities;

/**
 * The entry point of the program: creates the model and the UI.
 */
public class KnightGame {

    /**
     * @param args command line parameters are unused
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new KnightGameGUI());
    }
}
