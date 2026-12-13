package view.screen;

import controller.Controller;

import javax.swing.*;
import java.awt.*;

import static view.ViewStyle.*;

public class ConfigScreen extends JPanel {

    private Controller m_controller;
    // The panel that will show the content below the title Label (we can fill it with any panel,
    // thanks to the fillContent() method)
    private JPanel m_contentPanel;
    // The panel that contains the mode selection
    private JPanel m_modePanel;
    // The panel that contains the classic settings choices
    private JPanel m_classicSettingsPanel;
    // The panel that contains the Pac-Man settings choices
    private JPanel m_pacManSettingsPanel;
    // The user's choices (null = not chosen yet)
    private Integer m_nbPlayers;
    private Integer m_gridSize;
    private Integer m_nbWalls;
    private Boolean m_againstBot;
    // The button that sends us to the game
    private JButton m_playButton;

    public ConfigScreen(Controller controller) {
        m_controller = controller;
        setPreferredSize(new Dimension(850, 650));
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        JLabel titleLabel = new JLabel("Quoridor");

        titleLabel.setFont(new Font("Arial", Font.BOLD, 64));

        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // We show the m_contentPanel below the title Label
        m_contentPanel = new JPanel();
        m_contentPanel.setOpaque(false);
        m_contentPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // We fill the m_contentPanel with the m_modePanel that is built in initModeChoice() method
        fillContent(initModeChoice());

        // The glue centers everything vertically
        add(Box.createVerticalGlue());
        add(Box.createVerticalStrut(50));
        add(titleLabel);
        add(Box.createVerticalStrut(50));
        add(m_contentPanel);
        add(Box.createVerticalGlue());
    }

    // This method builds the panel where the user chooses the game mode
    private JPanel initModeChoice() {
        JButton classicModeButton = new JButton("Mode Classique");
        JButton pacManModeButton = new JButton("Mode Pac-Man");

        // We customize our JButtons
        JButton[] buttonsList = {classicModeButton, pacManModeButton};
        customizeButtons(buttonsList);

        // Same width for all buttons thanks to GridLayout
        m_modePanel = new JPanel(new GridLayout(0, 1, 0, 15));
        m_modePanel.setOpaque(false);
        for (JButton button : buttonsList) {
            m_modePanel.add(button);
        }

        // We add actions to our buttons
        classicModeButton.addActionListener(actionEvent -> {
            fillContent(initClassicSettings());
        });

        pacManModeButton.addActionListener(actionEvent -> {
            fillContent(initPacManSettings());
        });
        m_modePanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        return m_modePanel;
    }

    // This method builds the panel of the classic mode settings (players, grid, walls, opponent)
    private JPanel initClassicSettings() {
        m_nbPlayers = null;
        m_gridSize = null;
        m_nbWalls = null;
        m_againstBot = null;

        m_classicSettingsPanel = new JPanel();
        m_classicSettingsPanel.setOpaque(false);
        m_classicSettingsPanel.setLayout( new GridBagLayout());

        JLabel nbPlayerLabel = new JLabel("Nombre de joueurs");
        JLabel gridSizeLabel = new JLabel("Taille de la grille");
        JLabel nbWallsLabel = new JLabel("Nombre de murs");
        JLabel botLabel = new JLabel("Adversaire");
        JButton twoPlayersButton = new JButton("2 joueurs");
        JButton fourPlayersButton = new JButton("4 joueurs");
        JButton nineGridSizeButton = new JButton("9x9");
        JButton elevenGridSizeButton = new JButton("11x11");
        JButton eightWallsButton = new JButton("8");
        JButton tenWallsButton = new JButton("10");
        JButton twelveWallsButton = new JButton("12");
        JButton humanButton = new JButton("Humain");
        JButton botButton = new JButton("Ordinateur");
        m_playButton = new JButton("Jouer");
        JButton backButton = new JButton("Retour");

        // We prepare the highlight() method call
        JButton[] playersGroup = {twoPlayersButton, fourPlayersButton};
        JButton[] gridGroup = {nineGridSizeButton, elevenGridSizeButton};
        JButton[] wallsGroup = {eightWallsButton, tenWallsButton, twelveWallsButton};
        JButton[] opponentGroup = {humanButton, botButton};

        // We customize our JButtons
        JButton[] buttonsList = {twoPlayersButton, fourPlayersButton, m_playButton, nineGridSizeButton, elevenGridSizeButton,
                eightWallsButton, tenWallsButton, twelveWallsButton, humanButton, botButton, backButton};
        customizeButtons(buttonsList);

        setButtonEnabled(botButton, false);
        setButtonEnabled(m_playButton, false);

        // Number of players
        twoPlayersButton.addActionListener(actionEvent -> {
            m_nbPlayers = 2;
            // In two-player mode, the opponent has to be chosen
            m_againstBot = null;
            highlight(twoPlayersButton, playersGroup);
            highlight(null, opponentGroup);
            setButtonEnabled(botButton, true);
            updatePlayButton();
        });
        fourPlayersButton.addActionListener(actionEvent -> {
            m_nbPlayers = 4;
            // In four-player mode, there is no computer
            m_againstBot = false;
            highlight(fourPlayersButton, playersGroup);
            highlight(humanButton, opponentGroup);
            setButtonEnabled(botButton, false);
            updatePlayButton();
        });

        // Grid size
        nineGridSizeButton.addActionListener(actionEvent -> {
            m_gridSize = 9;
            highlight(nineGridSizeButton, gridGroup);
            updatePlayButton();
        });
        elevenGridSizeButton.addActionListener(actionEvent -> {
            m_gridSize = 11;
            highlight(elevenGridSizeButton, gridGroup);
            updatePlayButton();
        });

        // Number of walls
        eightWallsButton.addActionListener(actionEvent -> {
            m_nbWalls = 8;
            highlight(eightWallsButton, wallsGroup);
            updatePlayButton();
        });
        tenWallsButton.addActionListener(actionEvent -> {
            m_nbWalls = 10;
            highlight(tenWallsButton, wallsGroup);
            updatePlayButton();
        });
        twelveWallsButton.addActionListener(actionEvent -> {
            m_nbWalls = 12;
            highlight(twelveWallsButton, wallsGroup);
            updatePlayButton();
        });

        // Opponent
        humanButton.addActionListener(actionEvent -> {
            m_againstBot = false;
            highlight(humanButton, opponentGroup);
            updatePlayButton();
        });
        botButton.addActionListener(actionEvent -> {
            m_againstBot = true;
            highlight(botButton, opponentGroup);
            updatePlayButton();
        });

        // Smaller preferred width for the 3 wall buttons, they are stretched by constraints.fill
        JButton[] wallsButtons = {eightWallsButton, tenWallsButton, twelveWallsButton};
        for (JButton button : wallsButtons) {
            button.setPreferredSize(new Dimension(100, button.getPreferredSize().height));
        }

        // Back and play buttons (they will not be stretched)
        JPanel bottomPanel = new JPanel(new GridLayout(1, 2, 120, 0));
        bottomPanel.setOpaque(false);
        for (JButton button : new JButton[] {backButton, m_playButton}) {
            button.setPreferredSize(new Dimension(180, button.getPreferredSize().height));
            bottomPanel.add(button);
        }

        // We prepare our buttons
        backButton.addActionListener(actionEvent -> {
            fillContent(m_modePanel);
        });
        m_playButton.addActionListener(actionEvent -> {
            m_controller.classicCreation(m_nbPlayers, m_gridSize, m_nbWalls, m_againstBot);
        });

        // The grid has 6 columns of the same width :
        // 2 buttons take 3 columns each, 3 buttons take 2 columns each
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.fill = GridBagConstraints.HORIZONTAL;
        constraints.insets = new Insets(5, 10, 5, 10);
        constraints.weightx = 1;

        // Number of players
        constraints.gridy = 0;
        constraints.gridx = 0;
        constraints.gridwidth = 6;
        m_classicSettingsPanel.add(nbPlayerLabel, constraints);

        constraints.gridy = 1;
        constraints.gridwidth = 3;
        constraints.gridx = 0;
        m_classicSettingsPanel.add(twoPlayersButton, constraints);
        constraints.gridx = 3;
        m_classicSettingsPanel.add(fourPlayersButton, constraints);

        // Grid size
        constraints.gridy = 2;
        constraints.gridx = 0;
        constraints.gridwidth = 6;
        m_classicSettingsPanel.add(gridSizeLabel, constraints);

        constraints.gridy = 3;
        constraints.gridwidth = 3;
        constraints.gridx = 0;
        m_classicSettingsPanel.add(nineGridSizeButton, constraints);
        constraints.gridx = 3;
        m_classicSettingsPanel.add(elevenGridSizeButton, constraints);

        // Number of walls
        constraints.gridy = 4;
        constraints.gridx = 0;
        constraints.gridwidth = 6;
        m_classicSettingsPanel.add(nbWallsLabel, constraints);

        constraints.gridy = 5;
        constraints.gridwidth = 2;
        constraints.gridx = 0;
        m_classicSettingsPanel.add(eightWallsButton, constraints);
        constraints.gridx = 2;
        m_classicSettingsPanel.add(tenWallsButton, constraints);
        constraints.gridx = 4;
        m_classicSettingsPanel.add(twelveWallsButton, constraints);

        // Opponent
        constraints.gridy = 6;
        constraints.gridx = 0;
        constraints.gridwidth = 6;
        m_classicSettingsPanel.add(botLabel, constraints);

        constraints.gridy = 7;
        constraints.gridwidth = 3;
        constraints.gridx = 0;
        m_classicSettingsPanel.add(humanButton, constraints);
        constraints.gridx = 3;
        m_classicSettingsPanel.add(botButton, constraints);

        // Back and play buttons
        constraints.gridy = 8;
        constraints.gridx = 0;
        constraints.gridwidth = 6;
        // The content is not stretched
        constraints.fill = GridBagConstraints.NONE;
        constraints.anchor = GridBagConstraints.CENTER;
        constraints.insets = new Insets(40, 10, 5, 10);
        m_classicSettingsPanel.add(bottomPanel, constraints);

        // Invisible row : forces the 6 columns to have the same width
        constraints.gridy = 9;
        constraints.gridwidth = 1;
        constraints.insets = new Insets(0, 0, 0, 0);
        for (int col = 0; col < 6; col++) {
            constraints.gridx = col;
            // We define that each column wants 100px of width
            m_classicSettingsPanel.add(Box.createHorizontalStrut(100), constraints);
        }

        return m_classicSettingsPanel;
    }

    // This method builds the panel of the Pac-Man mode settings (grid size)
    private JPanel initPacManSettings() {
        m_pacManSettingsPanel = new JPanel();
        m_pacManSettingsPanel.setOpaque(false);
        m_pacManSettingsPanel.setLayout(new GridBagLayout());

        // Reset the choice if the user comes back to this panel
        m_gridSize = null;

        JLabel gridSizeLabel = new JLabel("Taille de la grille");
        JButton nineGridSizeButton = new JButton("9x9");
        JButton elevenGridSizeButton = new JButton("11x11");
        JButton backButton = new JButton("Retour");
        m_playButton = new JButton("Jouer");
        // We customize our JButtons
        JButton[] buttonsList = {nineGridSizeButton, elevenGridSizeButton, backButton, m_playButton};
        customizeButtons(buttonsList);

        JButton[] gridGroup = {nineGridSizeButton, elevenGridSizeButton};

        // "Play" is locked until the grid size is chosen
        setButtonEnabled(m_playButton, false);

        // Grid size
        nineGridSizeButton.addActionListener(actionEvent -> {
            m_gridSize = 9;
            highlight(nineGridSizeButton, gridGroup);
            setButtonEnabled(m_playButton, true);
        });
        elevenGridSizeButton.addActionListener(actionEvent -> {
            m_gridSize = 11;
            highlight(elevenGridSizeButton, gridGroup);
            setButtonEnabled(m_playButton, true);
        });

        // Back and play buttons (they will not be stretched)
        JPanel bottomPanel = new JPanel(new GridLayout(1, 2, 90, 0));
        bottomPanel.setOpaque(false);
        for (JButton button : new JButton[] {backButton, m_playButton}) {
            button.setPreferredSize(new Dimension(180, button.getPreferredSize().height));
            bottomPanel.add(button);
        }

        // We prepare our buttons
        backButton.addActionListener(actionEvent -> {
            fillContent(m_modePanel);
        });
        m_playButton.addActionListener(actionEvent -> {
            m_controller.pacManCreation(m_gridSize);
        });

        GridBagConstraints constraints = new GridBagConstraints();
        constraints.fill = GridBagConstraints.HORIZONTAL;
        constraints.insets = new Insets(5, 10, 5, 10);
        constraints.weightx = 1;

        // Grid size
        constraints.gridy = 0;
        constraints.gridx = 0;
        constraints.gridwidth = 2;
        m_pacManSettingsPanel.add(gridSizeLabel, constraints);

        constraints.gridy = 1;
        constraints.gridwidth = 1;
        constraints.gridx = 0;
        m_pacManSettingsPanel.add(nineGridSizeButton, constraints);
        constraints.gridx = 1;
        m_pacManSettingsPanel.add(elevenGridSizeButton, constraints);

        // Back and play buttons
        constraints.gridy = 2;
        constraints.gridx = 0;
        constraints.gridwidth = 2;
        // The content is not stretched
        constraints.fill = GridBagConstraints.NONE;
        constraints.anchor = GridBagConstraints.CENTER;
        constraints.insets = new Insets(40, 10, 5, 10);
        m_pacManSettingsPanel.add(bottomPanel, constraints);

        return m_pacManSettingsPanel;
    }

    // This method replaces the panel shown below the title by the given one
    private void fillContent(JPanel newPanel) {
        m_contentPanel.removeAll();
        m_contentPanel.add(newPanel);
        m_contentPanel.revalidate();
        m_contentPanel.repaint();
    }

    // This method shows which button of a group is selected
    private void highlight(JButton selectedButton, JButton[] group) {
        for (JButton button : group) {
            if (button == selectedButton) {
                button.setBackground(SELECTED_COLOR);
            } else {
                button.setBackground(DEFAULT_COLOR);
            }
        }
    }

    // This method unlocks "Play" only when every choice has been made
    private void updatePlayButton() {
        boolean ready = m_nbPlayers != null
                && m_gridSize != null
                && m_nbWalls != null
                && m_againstBot != null;
        setButtonEnabled(m_playButton, ready);
    }

}
