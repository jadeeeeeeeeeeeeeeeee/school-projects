package multitaskgame;

import javax.swing.SwingUtilities;
import multitaskgame.view.MultitaskGameGUI;

public class MultitaskGame {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MultitaskGameGUI());
    }
}
