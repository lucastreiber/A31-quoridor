package view.screen;

import model.board.BoardObserver;
import model.board.Wall;
import model.game.Game;

import controller.Controller;
import view.panel.BoardPanel;
import view.ViewStyle;

import javax.swing.*;
import java.awt.*;

import static view.ViewStyle.customizeButtons;

public class PlacementScreen extends JPanel implements BoardObserver {

    // We reuse the BoardPanel here : the same drawing as during the game
    private final BoardPanel m_boardPnl;
    private Game m_game;
    private JLabel m_remainingLbl;
    private JButton m_startBtn;

    public PlacementScreen(Controller controller, BoardPanel boardPanel) {
        m_boardPnl = boardPanel;

        // We declare our screen components
        JLabel infoLbl = new JLabel("<html>Cliquez sur le plateau <br> pour placer les murs</html>");
        m_remainingLbl = new JLabel("X murs restants");
        JButton fixedBtn = new JButton("Murs fixes");
        JButton randomBtn = new JButton("Murs aléatoires");
        JButton eraseBtn = new JButton("Effacer les murs");
        m_startBtn = new JButton("Lancer la partie");
        JButton[] buttons = {fixedBtn, randomBtn, eraseBtn, m_startBtn};
        customizeButtons(buttons);

        // We customize our JLabels
        infoLbl.setFont(new Font("Arial", Font.BOLD, 20));
        infoLbl.setHorizontalAlignment(SwingConstants.CENTER);
        m_remainingLbl.setFont(new Font("Arial", Font.BOLD, 15));
        m_remainingLbl.setHorizontalAlignment(SwingConstants.CENTER);

        // We add actions to our buttons
        fixedBtn.addActionListener(actionEvent -> controller.fixedPlacement());
        randomBtn.addActionListener(actionEvent -> controller.randomPlacement());
        m_startBtn.addActionListener(actionEvent -> controller.startPacMan());
        eraseBtn.addActionListener(actionEvent -> controller.clearWalls());

        // The two placement buttons, same width and same space thanks to GridLayout
        JPanel placementBtnPanel = new JPanel(new GridLayout(0, 1, 0, 15));
        placementBtnPanel.setOpaque(false);
        placementBtnPanel.add(infoLbl);
        placementBtnPanel.add(m_remainingLbl);
        placementBtnPanel.add(fixedBtn);
        placementBtnPanel.add(randomBtn);
        placementBtnPanel.add(eraseBtn);

        // The grid, then the start button below, with a bigger space
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
        buttonPanel.setOpaque(false);
        buttonPanel.add(placementBtnPanel);
        buttonPanel.add(Box.createVerticalStrut(50));
        buttonPanel.add(m_startBtn);

        placementBtnPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        m_startBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        // The buttons keep their size, centered vertically next to the board
        JPanel buttonZone = new JPanel(new GridBagLayout());
        buttonZone.setOpaque(false);
        buttonZone.add(buttonPanel);

        // The buttons on the left, the board on the right
        JPanel content = new JPanel(new BorderLayout(30, 0));
        content.setOpaque(false);
        content.add(buttonZone, BorderLayout.WEST);
        content.add(m_boardPnl, BorderLayout.CENTER);

        // GridBagLayout keeps the block at its size, in the middle of the screen
        setLayout(new GridBagLayout());
        add(content);
    }

    // Called by MainWindow when the Pac-Man game is created
    public void setGame(Game game) {
        m_game = game;
        m_boardPnl.setGame(game);
        refresh();
        // The board has a new size : the layout must be computed again
        revalidate();
        repaint();
    }

    // Updates the number of remaining walls, and unlocks "Lancer la partie" when they are all placed
    private void refresh() {
        int remaining = m_game.getRemainingInitialWalls();
        if (remaining > 1) {
            m_remainingLbl.setText(remaining + " murs restants");
        } else {
            m_remainingLbl.setText(remaining + " mur restant");
        }
        ViewStyle.setButtonEnabled(m_startBtn, remaining == 0);
    }

    @Override
    public void updateWallPlaced(Wall wall) {
        refresh();
    }

    @Override
    public void updateWallsCleared() {
        refresh();
    }
}