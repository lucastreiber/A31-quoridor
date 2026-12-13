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
    private final BoardPanel m_boardPanel;
    private Game m_game;
    private JLabel m_remainingLabel;
    private JButton m_startButton;

    public PlacementScreen(Controller controller, BoardPanel boardPanel) {
        m_boardPanel = boardPanel;

        // We declare our screen components
        JLabel infoLabel = new JLabel("<html>Cliquez sur le plateau <br> pour placer les murs</html>");
        m_remainingLabel = new JLabel("X murs restants");
        JButton fixedButton = new JButton("Murs fixes");
        JButton randomButton = new JButton("Murs aléatoires");
        JButton eraseButton = new JButton("Effacer les murs");
        m_startButton = new JButton("Lancer la partie");
        JButton[] buttons = {fixedButton, randomButton, eraseButton, m_startButton};
        customizeButtons(buttons);

        // We customize our JLabels
        infoLabel.setFont(new Font("Arial", Font.BOLD, 20));
        infoLabel.setHorizontalAlignment(SwingConstants.CENTER);
        m_remainingLabel.setFont(new Font("Arial", Font.BOLD, 15));
        m_remainingLabel.setHorizontalAlignment(SwingConstants.CENTER);

        // We add actions to our buttons
        fixedButton.addActionListener(actionEvent -> controller.fixedPlacement());
        randomButton.addActionListener(actionEvent -> controller.randomPlacement());
        m_startButton.addActionListener(actionEvent -> controller.startPacMan());
        eraseButton.addActionListener(actionEvent -> controller.clearWalls());

        // The two placement buttons, same width and same space thanks to GridLayout
        JPanel placementButtonPanel = new JPanel(new GridLayout(0, 1, 0, 15));
        placementButtonPanel.setOpaque(false);
        placementButtonPanel.add(infoLabel);
        placementButtonPanel.add(m_remainingLabel);
        placementButtonPanel.add(fixedButton);
        placementButtonPanel.add(randomButton);
        placementButtonPanel.add(eraseButton);

        // The grid, then the start button below, with a bigger space
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
        buttonPanel.setOpaque(false);
        buttonPanel.add(placementButtonPanel);
        buttonPanel.add(Box.createVerticalStrut(50));
        buttonPanel.add(m_startButton);

        placementButtonPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        m_startButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        // The buttons keep their size, centered vertically next to the board
        JPanel buttonZonePanel = new JPanel(new GridBagLayout());
        buttonZonePanel.setOpaque(false);
        buttonZonePanel.add(buttonPanel);

        // The buttons on the left, the board on the right
        JPanel content = new JPanel(new BorderLayout(30, 0));
        content.setOpaque(false);
        content.add(buttonZonePanel, BorderLayout.WEST);
        content.add(m_boardPanel, BorderLayout.CENTER);

        // GridBagLayout keeps the block at its size, in the middle of the screen
        setLayout(new GridBagLayout());
        add(content);
    }

    // This method is called by the controller when the Pac-Man game is created
    public void setGame(Game game) {
        m_game = game;
        m_boardPanel.setGame(game);
        refresh();
        // The board has a new size : the layout must be computed again
        revalidate();
        repaint();
    }

    // This method updates the number of remaining walls, and unlocks "Lancer la partie" when they are all placed
    private void refresh() {
        int remaining = m_game.getRemainingInitialWalls();
        if (remaining > 1) {
            m_remainingLabel.setText(remaining + " murs restants");
        } else {
            m_remainingLabel.setText(remaining + " mur restant");
        }
        ViewStyle.setButtonEnabled(m_startButton, remaining == 0);
    }

    // This method is triggered when a wall is placed on the board
    @Override
    public void updateWallPlaced(Wall wall) {
        refresh();
    }

    // This method is triggered when all the walls of the board are cleared
    @Override
    public void updateWallsCleared() {
        refresh();
    }
}