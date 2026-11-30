package view;

import controller.Controller;
import model.Game;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class ConfigScreen extends JPanel {

    protected static final Dimension BUTTON_SIZE = new Dimension(250, 45);
    protected static final Color DEFAULT_COLOR = new Color(40, 90, 200);
    private static final Color SELECTED_COLOR = new Color(20, 160, 80);
    private Controller m_controller;
    // The panel that will show the content below the title Label (we can fill it with any panel,
    // thanks to the fill() method)
    private JPanel m_contentPnl;
    // The panel that contains the mode selection
    private JPanel m_modePnl;
    // The panel that contains the classic settings choices
    private JPanel m_classicSettingsPnl;
    // The panel that contains the pac-man settings choices
    private JPanel m_pacManSettingsPnl;
    // The user's choices (null = not chosen yet)
    private Integer m_nbPlayers;
    private Integer m_gridSize;
    private Integer m_nbWalls;
    private Boolean m_againstBot;
    // The button that send us to the game
    private JButton m_playBtn;

    public ConfigScreen(Controller controller) {
        m_controller = controller;
        setPreferredSize(new Dimension(850, 650));
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        JLabel titleLbl = new JLabel("Quoridor");

        titleLbl.setFont(new Font("Arial", Font.BOLD, 64));

        titleLbl.setAlignmentX(Component.CENTER_ALIGNMENT);

        // We show the m_contentPnl bellow the title Label
        m_contentPnl = new JPanel();
        m_contentPnl.setOpaque(false);
        m_contentPnl.setAlignmentX(Component.CENTER_ALIGNMENT);

        // We fill the m_contentPnl with the m_modePnl that is build in initModeChoice() method
        fillContent(initModeChoice());

        // The glue center everything vertically
        add(Box.createVerticalGlue());
        add(Box.createVerticalStrut(50));
        add(titleLbl);
        add(Box.createVerticalStrut(50));
        add(m_contentPnl);
        add(Box.createVerticalGlue());
    }

    private JPanel initModeChoice() {
        JButton classicModeBtn = new JButton("Mode Classique");
        JButton pacManModeBtn = new JButton("Mode Pac-Man");

        // We customize our JButtons
        JButton[] buttonsList = {classicModeBtn, pacManModeBtn};
        customizeButtons(buttonsList);

        // Same width for all buttons thanks to GridLayout
        m_modePnl = new JPanel(new GridLayout(0, 1, 0, 15));
        m_modePnl.setOpaque(false);
        for (JButton btn : buttonsList) {
            m_modePnl.add(btn);
        }

        // We add actions to our buttons
        classicModeBtn.addActionListener(actionEvent -> {
            fillContent(initClassicSettings());
        });

        pacManModeBtn.addActionListener(actionEvent -> {
            fillContent(initPacManSettings());
        });
        m_modePnl.setAlignmentX(Component.CENTER_ALIGNMENT);

        return m_modePnl;
    }

    private JPanel initClassicSettings() {
        m_nbPlayers = null;
        m_gridSize = null;
        m_nbWalls = null;
        m_againstBot = null;

        m_classicSettingsPnl = new JPanel();
        m_classicSettingsPnl.setOpaque(false);
        m_classicSettingsPnl.setLayout( new GridBagLayout());

        JLabel nbPlayerLbl = new JLabel("Nombre de joueurs");
        JLabel gridSizeLbl = new JLabel("Taille de la grille");
        JLabel nbWallsLbl = new JLabel("Nombre de murs");
        JLabel botLbl = new JLabel("Adversaire");
        JButton twoPlayersBtn = new JButton("2 joueurs");
        JButton fourPlayersBtn = new JButton("4 joueurs");
        JButton nineGridSizeBtn = new JButton("9x9");
        JButton elevenGridSizeBtn = new JButton("11x11");
        JButton eightWallsBtn = new JButton("8");
        JButton tenWallsBtn = new JButton("10");
        JButton twelveWallsBtn = new JButton("12");
        JButton humanBtn = new JButton("Humain");
        JButton botBtn = new JButton("Ordinateur");
        m_playBtn = new JButton("Jouer");
        JButton backBtn = new JButton("Retour");

        // We prepare the highlight() method call
        JButton[] playersGroup = {twoPlayersBtn, fourPlayersBtn};
        JButton[] gridGroup = {nineGridSizeBtn, elevenGridSizeBtn};
        JButton[] wallsGroup = {eightWallsBtn, tenWallsBtn, twelveWallsBtn};
        JButton[] opponentGroup = {humanBtn, botBtn};

        // We customize our JButtons
        JButton[] buttonsList = {twoPlayersBtn, fourPlayersBtn, m_playBtn, nineGridSizeBtn, elevenGridSizeBtn,
                eightWallsBtn, tenWallsBtn, twelveWallsBtn, humanBtn, botBtn, backBtn};
        customizeButtons(buttonsList);

        setButtonEnabled(botBtn, false);
        setButtonEnabled(m_playBtn, false);

        // Number of players
        twoPlayersBtn.addActionListener(actionEvent -> {
            m_nbPlayers = 2;
            // In two player mode, the opponent has to be chosen
            m_againstBot = null;
            highlight(twoPlayersBtn, playersGroup);
            highlight(null, opponentGroup);
            setButtonEnabled(botBtn, true);
            updatePlayButton();
        });
        fourPlayersBtn.addActionListener(actionEvent -> {
            m_nbPlayers = 4;
            // In four player mode, there is no computer
            m_againstBot = false;
            highlight(fourPlayersBtn, playersGroup);
            highlight(humanBtn, opponentGroup);
            setButtonEnabled(botBtn, false);
            updatePlayButton();
        });

        // Grid size
        nineGridSizeBtn.addActionListener(actionEvent -> {
            m_gridSize = 9;
            highlight(nineGridSizeBtn, gridGroup);
            updatePlayButton();
        });
        elevenGridSizeBtn.addActionListener(actionEvent -> {
            m_gridSize = 11;
            highlight(elevenGridSizeBtn, gridGroup);
            updatePlayButton();
        });

        // Number of walls
        eightWallsBtn.addActionListener(actionEvent -> {
            m_nbWalls = 8;
            highlight(eightWallsBtn, wallsGroup);
            updatePlayButton();
        });
        tenWallsBtn.addActionListener(actionEvent -> {
            m_nbWalls = 10;
            highlight(tenWallsBtn, wallsGroup);
            updatePlayButton();
        });
        twelveWallsBtn.addActionListener(actionEvent -> {
            m_nbWalls = 12;
            highlight(twelveWallsBtn, wallsGroup);
            updatePlayButton();
        });

        // Opponent
        humanBtn.addActionListener(actionEvent -> {
            m_againstBot = false;
            highlight(humanBtn, opponentGroup);
            updatePlayButton();
        });
        botBtn.addActionListener(actionEvent -> {
            m_againstBot = true;
            highlight(botBtn, opponentGroup);
            updatePlayButton();
        });

        // Smaller preferred width for the 3 walls buttons, they are stretched by constraints.fill
        JButton[] wallsButtons = {eightWallsBtn, tenWallsBtn, twelveWallsBtn};
        for (JButton btn : wallsButtons) {
            btn.setPreferredSize(new Dimension(100, btn.getPreferredSize().height));
        }

        // Back and play buttons (they will be not stretched)
        JPanel bottomPnl = new JPanel(new GridLayout(1, 2, 120, 0));
        bottomPnl.setOpaque(false);
        for (JButton btn : new JButton[] {backBtn, m_playBtn}) {
            btn.setPreferredSize(new Dimension(180, btn.getPreferredSize().height));
            bottomPnl.add(btn);
        }

        // We prepare our buttons
        backBtn.addActionListener(actionEvent -> {
            fillContent(m_modePnl);
        });
        m_playBtn.addActionListener(actionEvent -> {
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
        m_classicSettingsPnl.add(nbPlayerLbl, constraints);

        constraints.gridy = 1;
        constraints.gridwidth = 3;
        constraints.gridx = 0;
        m_classicSettingsPnl.add(twoPlayersBtn, constraints);
        constraints.gridx = 3;
        m_classicSettingsPnl.add(fourPlayersBtn, constraints);

        // Grid size
        constraints.gridy = 2;
        constraints.gridx = 0;
        constraints.gridwidth = 6;
        m_classicSettingsPnl.add(gridSizeLbl, constraints);

        constraints.gridy = 3;
        constraints.gridwidth = 3;
        constraints.gridx = 0;
        m_classicSettingsPnl.add(nineGridSizeBtn, constraints);
        constraints.gridx = 3;
        m_classicSettingsPnl.add(elevenGridSizeBtn, constraints);

        // Number of walls
        constraints.gridy = 4;
        constraints.gridx = 0;
        constraints.gridwidth = 6;
        m_classicSettingsPnl.add(nbWallsLbl, constraints);

        constraints.gridy = 5;
        constraints.gridwidth = 2;
        constraints.gridx = 0;
        m_classicSettingsPnl.add(eightWallsBtn, constraints);
        constraints.gridx = 2;
        m_classicSettingsPnl.add(tenWallsBtn, constraints);
        constraints.gridx = 4;
        m_classicSettingsPnl.add(twelveWallsBtn, constraints);

        // Opponent
        constraints.gridy = 6;
        constraints.gridx = 0;
        constraints.gridwidth = 6;
        m_classicSettingsPnl.add(botLbl, constraints);

        constraints.gridy = 7;
        constraints.gridwidth = 3;
        constraints.gridx = 0;
        m_classicSettingsPnl.add(humanBtn, constraints);
        constraints.gridx = 3;
        m_classicSettingsPnl.add(botBtn, constraints);

        // Back and play buttons
        constraints.gridy = 8;
        constraints.gridx = 0;
        constraints.gridwidth = 6;
        // The content is not stretched
        constraints.fill = GridBagConstraints.NONE;
        constraints.anchor = GridBagConstraints.CENTER;
        constraints.insets = new Insets(40, 10, 5, 10);
        m_classicSettingsPnl.add(bottomPnl, constraints);


        // Invisible row : forces the 6 columns to have the same width
        constraints.gridy = 9;
        constraints.gridwidth = 1;
        constraints.insets = new Insets(0, 0, 0, 0);
        for (int col = 0; col < 6; col++) {
            constraints.gridx = col;
            // We define that each column want 100px of width
            m_classicSettingsPnl.add(Box.createHorizontalStrut(100), constraints);
        }

        return m_classicSettingsPnl;
    }

    private JPanel initPacManSettings() {
        m_pacManSettingsPnl = new JPanel();
        m_pacManSettingsPnl.setOpaque(false);
        m_pacManSettingsPnl.setLayout(new GridBagLayout());

        // Reset the choice if the user comes back to this panel
        m_gridSize = null;

        JLabel gridSizeLbl = new JLabel("Taille de la grille");
        JButton nineGridSizeBtn = new JButton("9x9");
        JButton elevenGridSizeBtn = new JButton("11x11");
        JButton backBtn = new JButton("Retour");
        m_playBtn = new JButton("Jouer");
        // We customize our JButtons
        JButton[] buttonsList = {nineGridSizeBtn, elevenGridSizeBtn, backBtn, m_playBtn};
        customizeButtons(buttonsList);

        JButton[] gridGroup = {nineGridSizeBtn, elevenGridSizeBtn};

        // "Play" is locked until the grid size is chosen
        setButtonEnabled(m_playBtn, false);

        // Grid size
        nineGridSizeBtn.addActionListener(actionEvent -> {
            m_gridSize = 9;
            highlight(nineGridSizeBtn, gridGroup);
            setButtonEnabled(m_playBtn, true);
        });
        elevenGridSizeBtn.addActionListener(actionEvent -> {
            m_gridSize = 11;
            highlight(elevenGridSizeBtn, gridGroup);
            setButtonEnabled(m_playBtn, true);
        });

        // Back and play buttons (they will be not stretched)
        JPanel bottomPnl = new JPanel(new GridLayout(1, 2, 90, 0));
        bottomPnl.setOpaque(false);
        for (JButton btn : new JButton[] {backBtn, m_playBtn}) {
            btn.setPreferredSize(new Dimension(180, btn.getPreferredSize().height));
            bottomPnl.add(btn);
        }

        // We prepare our buttons
        backBtn.addActionListener(actionEvent -> {
            fillContent(m_modePnl);
        });
        m_playBtn.addActionListener(actionEvent -> {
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
        m_pacManSettingsPnl.add(gridSizeLbl, constraints);

        constraints.gridy = 1;
        constraints.gridwidth = 1;
        constraints.gridx = 0;
        m_pacManSettingsPnl.add(nineGridSizeBtn, constraints);
        constraints.gridx = 1;
        m_pacManSettingsPnl.add(elevenGridSizeBtn, constraints);

        // Back and play buttons
        constraints.gridy = 2;
        constraints.gridx = 0;
        constraints.gridwidth = 2;
        // The content is not stretched
        constraints.fill = GridBagConstraints.NONE;
        constraints.anchor = GridBagConstraints.CENTER;
        constraints.insets = new Insets(40, 10, 5, 10);
        m_pacManSettingsPnl.add(bottomPnl, constraints);

        return m_pacManSettingsPnl;
    }

    private void fillContent(JPanel newPanel) {
        m_contentPnl.removeAll();
        m_contentPnl.add(newPanel);
        m_contentPnl.revalidate();
        m_contentPnl.repaint();
    }

    private void customizeButtons(JButton[] myList) {

        for (JButton btn : myList) {
            btn.setFont(new Font("Arial", Font.BOLD, 18));
            btn.setForeground(Color.WHITE);

            btn.setBackground(DEFAULT_COLOR);
            btn.setOpaque(true);
            btn.setBorderPainted(false);
            btn.setFocusPainted(false);
            btn.setPreferredSize(BUTTON_SIZE);

            btn.setBorder(BorderFactory.createEmptyBorder(10, 25, 10, 25));
            btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        }

    }

    // Shows which button of a group is selected
    private void highlight(JButton selected, JButton[] group) {
        for (JButton btn : group) {
            if (btn == selected) {
                btn.setBackground(SELECTED_COLOR);
            } else {
                btn.setBackground(DEFAULT_COLOR);
            }
        }
    }

    // Unlocks "Play" only when every choice has been made
    private void updatePlayButton() {
        boolean ready = m_nbPlayers != null
                && m_gridSize != null
                && m_nbWalls != null
                && m_againstBot != null;
        setButtonEnabled(m_playBtn, ready);
    }

    private void setButtonEnabled(JButton btn, boolean enabled) {
        btn.setEnabled(enabled);
        btn.setBackground(enabled ? DEFAULT_COLOR : Color.GRAY);
    }

    public void reset() {
        m_nbPlayers = null;
        m_gridSize = null;
        m_nbWalls = null;
        m_againstBot = null;
        fillContent(m_modePnl);
    }

}
