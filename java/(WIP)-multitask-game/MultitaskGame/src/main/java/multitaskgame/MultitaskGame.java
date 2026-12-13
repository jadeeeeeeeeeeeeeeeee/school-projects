package multitaskgame;

import javax.swing.SwingUtilities;
import multitaskgame.db.JdbcHighScoreRepository;
import multitaskgame.model.highscore.Leaderboard;
import multitaskgame.view.MultitaskGameGUI;

public class MultitaskGame {

    public static void main(String[] args) {
        Leaderboard leaderboard = new Leaderboard(new JdbcHighScoreRepository());
        SwingUtilities.invokeLater(() -> new MultitaskGameGUI(leaderboard));
    }
}
