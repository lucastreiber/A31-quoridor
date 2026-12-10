package view;

import controller.Controller;
import model.Game;

import javax.swing.*;
import java.awt.*;

import static view.ViewStyle.CLASSIC_PAWN_COLORS;

public class PacManEndScreen extends EndScreen {

    private JLabel m_ghostScoreLabel;
    private JLabel m_pacManScoreLabel;

    public PacManEndScreen(Controller controller) {
        super(controller);
        m_ghostScoreLabel = new JLabel();
        m_pacManScoreLabel = new JLabel();
        display(m_titleLbl, m_buttonPnl);
    }

    @Override
    public void setGame(Game game) {
        int winner = game.getWinnerIndex();
        if(winner == 1) {
            m_winnerLbl.setText("Pac-Man");
            m_winnerLbl.setForeground(new Color(195,201,0));
        }
        else {
            m_winnerLbl.setText("Fantômes");
            m_winnerLbl.setForeground(ViewStyle.DEFAULT_COLOR);
        }
        m_ghostScoreLabel.setText("Les fantômes ont mangés Pac-Man " + game.getNbPacManDeath() + " fois");
        m_pacManScoreLabel.setText("Pac-Man a mangé " + game.getEatenGums() + " Super Pac-Gums");
        m_ghostScoreLabel.setFont(new Font("Arial", Font.BOLD, 20));
        m_pacManScoreLabel.setFont(new Font("Arial", Font.BOLD, 20));
        m_ghostScoreLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        m_pacManScoreLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
    }

    @Override
    public void display(JLabel titleLbl, JPanel buttonPanel) {
        // The glue center everything vertically
        super.add(Box.createVerticalGlue());
        super.add(titleLbl);
        super.add(Box.createVerticalStrut(10));
        super.add(m_winnerLbl);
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
