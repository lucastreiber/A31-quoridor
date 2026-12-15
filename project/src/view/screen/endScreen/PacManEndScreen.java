package view.screen.endScreen;

import model.game.Game;

import controller.Controller;
import view.ViewStyle;

import javax.swing.*;
import java.awt.*;

public class PacManEndScreen extends EndScreen {

    private JLabel m_ghostScoreLabel;
    private JLabel m_pacManScoreLabel;

    public PacManEndScreen(Controller controller) {
        super(controller);
        m_ghostScoreLabel = new JLabel();
        m_pacManScoreLabel = new JLabel();
        display(m_titleLabel, m_buttonPanel);
    }

    // This method shows the winning side and the scores of the game
    @Override
    public void setGame(Game game) {
        int winner = game.getWinnerIndex();
        if(winner == 1) {
            m_winnerLabel.setText("Pac-Man");
            m_winnerLabel.setForeground(new Color(195,201,0));
        }
        else {
            m_winnerLabel.setText("Fantômes");
            m_winnerLabel.setForeground(ViewStyle.DEFAULT_COLOR);
        }
        m_ghostScoreLabel.setText("Les fantômes ont mangés Pac-Man " + game.getNbPacManDeath() + " fois");
        m_pacManScoreLabel.setText("Pac-Man a mangé " + game.getEatenGums() + " Super Pac-Gums");
        m_ghostScoreLabel.setFont(new Font("Arial", Font.BOLD, 20));
        m_pacManScoreLabel.setFont(new Font("Arial", Font.BOLD, 20));
        m_ghostScoreLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        m_pacManScoreLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
    }

    // This method places the title, the winner, the scores and the buttons, from top to bottom
    @Override
    protected void display(JLabel titleLabel, JPanel buttonPanel) {
        // The glue centers everything vertically
        super.add(Box.createVerticalGlue());
        super.add(titleLabel);
        super.add(Box.createVerticalStrut(10));
        super.add(m_winnerLabel);
        super.add(Box.createVerticalStrut(10));
        super.add(m_ghostScoreLabel);
        super.add(Box.createVerticalStrut(5));
        super.add(m_pacManScoreLabel);
        super.add(Box.createVerticalStrut(50));
        super.add(buttonPanel);
        super.add(Box.createVerticalGlue());
        super.setVisible(true);
    }
}
