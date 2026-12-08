package knightgame;

import java.awt.BorderLayout;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.KeyStroke;

/**
 * The graphical user interface of the game. It builds the window, the menu, and
 * the components of the game.
 *
 * Component tree:
 * <pre>
 * JFrame "Knight Amoeba"
 * ├── JMenuBar: Game menu (New game ► 4x4, 6x6, 8x8; Quit)
 * └── content pane (BorderLayout)
 *     ├── CENTER: boardGUI.getBoardPanel() - the button grid
 *     └── SOUTH:  boardGUI.getStatusLabel() – the size of the board and the
 * current player
 * </pre>
 */
public class KnightGameGUI {

    private static final BoardSize INITIAL_BOARD_SIZE = BoardSize.SMALL;

    private final JFrame frame;
    private BoardGUI boardGUI;

    /**
     * Builds and displays the window with the actual board GUI.
     */
    public KnightGameGUI() {
        frame = new JFrame("Knight Amoeba");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setJMenuBar(createMenuBar());

        JPanel content = new JPanel(new BorderLayout());
        boardGUI = new BoardGUI(INITIAL_BOARD_SIZE);
        content.add(boardGUI.getBoardPanel(), BorderLayout.CENTER);
        content.add(boardGUI.getStatusLabel(), BorderLayout.SOUTH);
        frame.setContentPane(content);

        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    /**
     * Creates the menu bar for the window.
     *
     * @return the menu bar
     */
    private JMenuBar createMenuBar() {
        JMenu newGameMenu = new JMenu("New game");
        newGameMenu.setMnemonic(KeyEvent.VK_N);
        for (BoardSize size : BoardSize.values()) {
            JMenuItem sizeItem = new JMenuItem(size.toString());
            sizeItem.addActionListener(e -> newGame(size));
            newGameMenu.add(sizeItem);
        }

        JMenu customSizeMenu = new JMenu("Custom");
        JSlider rowSlider = new JSlider(4,10);
        JSlider colSlider = new JSlider(4,10);
        JSlider[] sliders = {rowSlider, colSlider};
        for (JSlider slider : sliders) {
            slider.setLabelTable(slider.createStandardLabels(1));
            slider.setPaintLabels(true);
            slider.setMajorTickSpacing(1);
            slider.setPaintTicks(true);
            slider.setSnapToTicks(true);
            customSizeMenu.add(slider);
        }
        JMenuItem startItem = new JMenuItem("Start");
        startItem.addActionListener(e -> newGame(rowSlider.getValue(), colSlider.getValue()));
        customSizeMenu.add(startItem);
        newGameMenu.add(customSizeMenu);

        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_X, InputEvent.CTRL_DOWN_MASK));
        exitItem.addActionListener(e -> System.exit(0));

        JMenu gameMenu = new JMenu("Game");
        gameMenu.setMnemonic(KeyEvent.VK_K);
        gameMenu.add(newGameMenu);
        gameMenu.addSeparator();
        gameMenu.add(exitItem);

        JMenuBar menuBar = new JMenuBar();
        menuBar.add(gameMenu);
        return menuBar;
    }

    /**
     * New game from the menu with a board of the chosen size. Rebuilds the
     * board GUI, and makes the window the proper size after with pack().
     *
     * @param size the size parameters of the board
     */
    private void newGame(BoardSize size) {
        boardGUI.newGame(size);
        frame.pack();
    }
    
    private void newGame(int rows, int cols) {
        boardGUI.newGame(rows, cols);
        frame.pack();
    }

}
