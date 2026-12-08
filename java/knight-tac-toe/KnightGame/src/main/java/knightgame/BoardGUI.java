package knightgame;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

/**
 * The interface of the game board.
 * 
 * The GUI builds the button grid (GridLayout) and the status label at the 
 * bottom. The action handler of the buttons handles the clicks on the buttons 
 * using the functions of the model.
 */
public class BoardGUI {
    
    private static final Dimension BUTTON_SIZE = new Dimension(60, 60);
    
    private final Game game;
    private final JPanel boardPanel;
    private final JLabel statusLabel;
    private JButton[][] buttons;

    /**
     * Builds the button grid and the status label, and starts the game.
     * 
     * @param boardSize the size parameters of the board
     */
    public BoardGUI(BoardSize boardSize) {
        int rows = boardSize.getRows();
        int columns = boardSize.getColumns();
        
        game = new Game(boardSize);
        boardPanel = new JPanel();
        statusLabel = new JLabel();
        rebuildBoard();
    }

    /**
     * @return the board panel
     */
    public JPanel getBoardPanel() {
        return boardPanel;
    }

    /**
     * @return the status label
     */
    public JLabel getStatusLabel() {
        return statusLabel;
    }
    
    /**
     * Starts a new game with the given size; the new board replaces the old 
     * one.
     * 
     * @param size the size parameters of the board
     */
    public void newGame(BoardSize size) {
        game.newGame(size);
        rebuildBoard();
    }
    
    public void newGame(int rows, int cols) {
        game.newGame(rows, cols);
        rebuildBoard();
    }
    
    /**
     * Clicking on a field: checking if the click can go through, then
     * modifying the model and updating only the buttons that changed.
     */
    private void click(int row, int col) {
        Position position = new Position(row, col);
        if (!game.canClick(position)) {
            return;
        }
        List<Position> changed = game.click(position);
        for (Position changedPosition : changed) {
            refreshField(changedPosition);
        }
        refreshStatus();
        if (game.isOver()) {
            showResult();
            game.newGame();
            refreshAll();
        }
    }
    
    /**
     * Showing the results at the end. Shows the results until the dialogue 
     * window is closed, upon which a new game is immediately started.
     */
    private void showResult() {
        String message = game.isDraw() 
                ? "It's a draw!" 
                : "The winner is " + game.getWinner() + "!";
        JOptionPane.showMessageDialog(boardPanel, message + "\n A new game will begin",
                "The game is over", JOptionPane.INFORMATION_MESSAGE);
    }
    
    /**
     * Rebuilds the button grid according to the model board's size, and 
     * updates the entire interface.
     */
    private void rebuildBoard() {
        int rows = game.getRows();
        int columns = game.getColumns();
        boardPanel.removeAll();
        boardPanel.setLayout(new GridLayout(rows, columns));
        boardPanel.setBackground(new Color(0xffff00));
        buttons = new JButton[rows][columns];
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < columns; col++) {
                JButton button = new JButton();
                button.setPreferredSize(BUTTON_SIZE);
                button.addActionListener(new ButtonListener(row, col));
                buttons[row][col] = button;
                boardPanel.add(button);
            }
        }
        refreshAll();
    }
    
    /**
     * Updates the button in the given position in accordance with the field 
     * of the model at the given spot.
     * 
     * @param position the position of the field
     */
    private void refreshField(Position position) {
        Field field = game.getBoard().getField(position);
        JButton button = buttons[position.row()][position.col()];
        button.setBackground(new Color(field.getColor()));
        if (field.hasKnight()) {
            String imageName = field.getOwner() == Player.WHITE ? "wN.png" : "bN.png";
            ImageIcon image = new ImageIcon("icons/" + imageName);
            button.setIcon(image);
        } else {
            button.setIcon(null);
        }
    }
    
    /**
     * Updates the status bar at the bottom.
     */
    private void refreshStatus() {
        String sizeMessage = "Board: " + game.getRows() + "x" + game.getColumns();
        String statusMessage;
        if (game.isDraw()) {
            statusMessage = "Draw";
        } else if (game.isOver()) {
            statusMessage = game.getWinner() + " won";
        } else {
            statusMessage = "It's " + game.getCurrentPlayer() + "'s turn";
        }
        statusLabel.setText(sizeMessage + "  " + statusMessage);
    }
    
    /**
     * Updates the entire interface based on the model. Called when a new game 
     * is started.
     */
    private void refreshAll() {
        for (int row = 0; row < game.getRows(); row++) {
            for (int col = 0; col < game.getColumns(); col++) {
                refreshField(new Position(row, col));
            }
        }
        refreshStatus();
    }
    
    /**
     * The action handler of specific buttons. An inner class with a name, 
     * because it has parameters (the row and the column, describing the 
     * position). Every button receives one.
     */
    class ButtonListener implements ActionListener {
        
        private final int row;
        private final int col;

        public ButtonListener(int row, int col) {
            this.row = row;
            this.col = col;
        }
        
        @Override
        public void actionPerformed(ActionEvent e) {
            click(row, col);
        }

    }
    
}
