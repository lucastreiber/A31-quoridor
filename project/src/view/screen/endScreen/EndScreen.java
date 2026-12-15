package view.screen.endScreen;

import model.game.Game;
import controller.Controller;

import javax.swing.*;
import java.awt.*;

import static view.ViewStyle.*;

public abstract class EndScreen extends JPanel {

    private Controller m_controller;
    protected JLabel m_winnerLabel;
    protected JLabel m_titleLabel;
    protected JPanel m_buttonPanel;

    public EndScreen(Controller controller)
    {
        m_controller = controller;
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        // We declare our screen components
        m_titleLabel = new JLabel("Vainqueur :");
        m_winnerLabel = new JLabel();
        JButton replayButton = new JButton("Rejouer");
        JButton quitButton = new JButton("Quitter");

        m_titleLabel.setFont(new Font("Arial", Font.BOLD, 40));
        m_winnerLabel.setFont(new Font("Arial", Font.BOLD, 64));

        // Same width for all buttons thanks to GridLayout
        m_buttonPanel = new JPanel(new GridLayout(0, 1, 0, 15));
        m_buttonPanel.setOpaque(false);
        m_buttonPanel.add(replayButton);
        m_buttonPanel.add(quitButton);

        // We add actions to our buttons
        replayButton.addActionListener(actionEvent -> {
            m_controller.restart();
        });
        quitButton.addActionListener(actionEvent -> {
            m_controller.quit();
        });

        // We customize our JButtons
        JButton[] buttonsList = {replayButton, quitButton};
        customizeButtons(buttonsList);

        // We prevent BoxLayout from stretching the panel
        m_buttonPanel.setMaximumSize(m_buttonPanel.getPreferredSize());

        // Everything is centered horizontally
        m_titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        m_winnerLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        m_buttonPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

    }

    // This method is called by the controller when the game is over : we read the result once
    public abstract void setGame(Game game);

    // This method places the components of the screen, from top to bottom
    protected abstract void display(JLabel titleLabel, JPanel m_buttonPanel);
}
