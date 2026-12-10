package view.screen.endScreen;

import model.game.Game;
import controller.Controller;

import javax.swing.*;
import java.awt.*;

import static view.ViewStyle.*;

public abstract class EndScreen extends JPanel {

    private Controller m_controller;
    protected JLabel m_winnerLbl;
    protected JLabel m_titleLbl;
    protected JPanel m_buttonPnl;

    public EndScreen(Controller controller)
    {
        m_controller = controller;
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        // We declare our screen components
        m_titleLbl = new JLabel("Vainqueur :");
        m_winnerLbl = new JLabel();
        JButton replayBtn = new JButton("Rejouer");
        JButton quitBtn = new JButton("Quitter");

        m_titleLbl.setFont(new Font("Arial", Font.BOLD, 40));
        m_winnerLbl.setFont(new Font("Arial", Font.BOLD, 64));

        // Same width for all buttons thanks to GridLayout
        m_buttonPnl = new JPanel(new GridLayout(0, 1, 0, 15));
        m_buttonPnl.setOpaque(false);
        m_buttonPnl.add(replayBtn);
        m_buttonPnl.add(quitBtn);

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
        m_buttonPnl.setMaximumSize(m_buttonPnl.getPreferredSize());

        // Everything is centered horizontally
        m_titleLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
        m_winnerLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
        m_buttonPnl.setAlignmentX(Component.CENTER_ALIGNMENT);

    }

    // Called by MainWindow when the game is over : we read the result once
    public abstract void setGame(Game game);

    public abstract void display(JLabel titleLbl, JPanel m_buttonPnl);
}
