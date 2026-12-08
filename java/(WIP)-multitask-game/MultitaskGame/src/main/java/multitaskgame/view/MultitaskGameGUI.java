package multitaskgame.view;

import java.awt.BorderLayout;
import java.awt.Toolkit;
import java.awt.event.KeyEvent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.KeyStroke;
import javax.swing.Timer;
import multitaskgame.model.Game;

public class MultitaskGameGUI {
    
    private final JFrame frame;
    private final GamePanel gamePanel;
    private final JLabel scoreLabel;
    private final Timer timer;
    private Game game;
    
    public MultitaskGameGUI() {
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
        
        JMenuItem quitItem = new JMenuItem("Quit");
        quitItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Q, shortcut));
        quitItem.addActionListener(e -> System.exit(0));
        
        JMenu gameMenu = new JMenu("Game");
        gameMenu.setMnemonic(KeyEvent.VK_G);
        gameMenu.add(newGameItem);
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
    
    private void tick() {
        game.tick();
        gamePanel.repaint();
        refreshTime();
    }
    
    private void refreshTime() {
        scoreLabel.setText("Score: " + game.getScore());
    }

}
