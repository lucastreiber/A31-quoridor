package view;
import controller.Controller;
import model.Game;

import javax.swing.*;
import java.awt.*;

import static view.ViewStyle.*;

public class EndScreen extends JPanel {

    private Controller m_controller;
    private JLabel m_winnerLbl;

    public EndScreen(Controller controller)
    {
        m_controller = controller;
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        // We declare our screen components
        JLabel titleLbl = new JLabel("Vainqueur :");
        m_winnerLbl = new JLabel();
        JButton replayBtn = new JButton("Rejouer");
        JButton quitBtn = new JButton("Quitter");

        titleLbl.setFont(new Font("Arial", Font.BOLD, 40));
        m_winnerLbl.setFont(new Font("Arial", Font.BOLD, 64));

        // Same width for all buttons thanks to GridLayout
        JPanel buttonPanel = new JPanel(new GridLayout(0, 1, 0, 15));
        buttonPanel.setOpaque(false);
        buttonPanel.add(replayBtn);
        buttonPanel.add(quitBtn);

        // We add actions to our buttons
        replayBtn.addActionListener(actionEvent -> {
            m_controller.restart();
        });
        quitBtn.addActionListener(actionEvent -> {
            m_controller.quit();
        });

        // We customize our JButtons
        JButton[] buttonsList = {replayBtn, quitBtn};
        customizeButtons(buttonsList);

        // We prevent BoxLayout from stretching the panel
        buttonPanel.setMaximumSize(buttonPanel.getPreferredSize());

        // Everything is centered horizontally
        titleLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
        m_winnerLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
        buttonPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // The glue center everything vertically
        add(Box.createVerticalGlue());
        add(titleLbl);
        add(Box.createVerticalStrut(10));
        add(m_winnerLbl);
        add(Box.createVerticalStrut(50));
        add(buttonPanel);
        add(Box.createVerticalGlue());
        setVisible(true);
    }

    // Called by MainWindow when the game is over : we read the result once
    public void setGame(Game game) {
        int winner = game.getWinnerIndex();
        m_winnerLbl.setText("Joueur " + (winner + 1));
        m_winnerLbl.setForeground(CLASSIC_PAWN_COLORS[winner]);
    }
}
