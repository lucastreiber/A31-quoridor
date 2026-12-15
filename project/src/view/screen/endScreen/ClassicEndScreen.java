package view.screen.endScreen;

import model.game.Game;

import controller.Controller;

import javax.swing.*;

import static view.ViewStyle.CLASSIC_PAWN_COLORS;

public class ClassicEndScreen extends EndScreen {

    public ClassicEndScreen(Controller controller) {
        super(controller);
    }

    // This method shows the winner, with the color of the winning pawn
    @Override
    public void setGame(Game game) {
        int winner = game.getWinnerIndex();
        m_winnerLabel.setText("Joueur " + (winner + 1));
        m_winnerLabel.setForeground(CLASSIC_PAWN_COLORS[winner]);
        display(m_titleLabel, m_buttonPanel);
    }

    // This method places the title, the winner and the buttons, from top to bottom
    @Override
    protected void display(JLabel titleLabel, JPanel buttonPanel) {
        // The glue centers everything vertically
        super.add(Box.createVerticalGlue());
        super.add(titleLabel);
        super.add(Box.createVerticalStrut(10));
        super.add(m_winnerLabel);
        super.add(Box.createVerticalStrut(50));
        super.add(buttonPanel);
        super.add(Box.createVerticalGlue());
        super.setVisible(true);
    }
}
