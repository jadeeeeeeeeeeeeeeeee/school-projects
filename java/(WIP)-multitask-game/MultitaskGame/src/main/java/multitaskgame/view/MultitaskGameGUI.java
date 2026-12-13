package multitaskgame.view;

import java.awt.BorderLayout;
import java.awt.Toolkit;
import java.awt.event.KeyEvent;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.KeyStroke;
import javax.swing.Timer;
import multitaskgame.model.Game;
import multitaskgame.model.highscore.HighScoreDto;
import multitaskgame.model.highscore.Leaderboard;
import multitaskgame.model.highscore.StorageException;

public class MultitaskGameGUI {
    
    private static final int TOP = 10;
    
    private final JFrame frame;
    private final GamePanel gamePanel;
    private final JLabel scoreLabel;
    private final Timer timer;
    private final Leaderboard leaderboard;
    private Game game;
    
    public MultitaskGameGUI(Leaderboard leaderboard) {
        this.leaderboard = leaderboard;
        game = new Game();
        
        frame = new JFrame("Tunnel Marathon");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setJMenuBar(createMenuBar());
        
        gamePanel = new GamePanel(game);
        frame.add(gamePanel, BorderLayout.CENTER);
        
        scoreLabel = new JLabel(" ");
        scoreLabel.setHorizontalAlignment(JLabel.RIGHT);
        frame.add(scoreLabel, BorderLayout.SOUTH);
        timer = new Timer(Game.TICK_MS, e -> tick());
        
        frame.pack();
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        timer.start();
    }
    
    private JMenuBar createMenuBar() {
        int shortcut = Toolkit.getDefaultToolkit().getMenuShortcutKeyMaskEx();
        JMenuItem newGameItem = new JMenuItem("New Game");
        newGameItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_N, shortcut));
        newGameItem.addActionListener(e -> newGame());
        
        JMenuItem highScoresItem = new JMenuItem("High scores");
        highScoresItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_H, shortcut));
        highScoresItem.addActionListener(e -> showHighScores());
        
        JMenuItem quitItem = new JMenuItem("Quit");
        quitItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Q, shortcut));
        quitItem.addActionListener(e -> System.exit(0));
        
        JMenu gameMenu = new JMenu("Game");
        gameMenu.setMnemonic(KeyEvent.VK_G);
        gameMenu.add(newGameItem);
        gameMenu.add(highScoresItem);
        gameMenu.addSeparator();
        gameMenu.add(quitItem);
        
        JMenuBar menuBar = new JMenuBar();
        menuBar.add(gameMenu);
        return menuBar;
    }
    
    private void newGame() {
        game = new Game();
        gamePanel.setGame(game);
        timer.restart();
    }
    
    private void showHighScores() {
        if (timer.isRunning()) {
            return;
        }
        try {
            List<HighScoreDto> top = leaderboard.top(TOP);
            new HighScoresDialog(frame, top).setVisible(true);
        } catch (StorageException e) {
            showDatabaseError(e);
        }
    }
    
    private void showDatabaseError(StorageException e) {
        JOptionPane.showMessageDialog(frame,
                "The database is not available:\n" + e.getMessage()
                + "\n\nIs the MySQL container running? (See Database.java and the README.)",
                "Database error", JOptionPane.ERROR_MESSAGE);
    }
    
    private void tick() {
        game.tick();
        gamePanel.repaint();
        refreshTime();
        if (game.isOver()) {
            timer.stop();
            gameOver();
        }
    }
    
    private void gameOver() {
        String name = askName();
        if (name != null) {
            try {
                leaderboard.save(name, game.getScore());
            } catch (StorageException e) {
                showDatabaseError(e);
            }
        }
        showHighScores();
        newGame();
    }
    
    private String askName() {
        String message = "Game over! Your score is " + game.getScore() + ".\nYour name:";
        while (true) {
            String name = JOptionPane.showInputDialog(frame, message, "Game over", JOptionPane.PLAIN_MESSAGE);
            if (name == null) {
                return null;
            }
            if (Leaderboard.isValidName(name)) {
                return name.strip();
            }
            message = "Please enter a name (1-" + Leaderboard.MAX_NAME_LENGTH + " characters):";
        }
    }
    
    private void refreshTime() {
        scoreLabel.setText("Score: " + game.getScore());
    }

}
