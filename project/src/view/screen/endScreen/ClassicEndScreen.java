package view.screen.endScreen;

import model.game.Game;

import controller.Controller;

import javax.swing.*;

import static view.ViewStyle.CLASSIC_PAWN_COLORS;

public class ClassicEndScreen extends EndScreen {

    public ClassicEndScreen(Controller controller) {
        super(controller);
    }

    @Override
    public void setGame(Game game) {
        int winner = game.getWinnerIndex();
        m_winnerLbl.setText("Joueur " + (winner + 1));
        m_winnerLbl.setForeground(CLASSIC_PAWN_COLORS[winner]);
        display(m_titleLbl, m_buttonPnl);
    }

    @Override
    public void display(JLabel titleLbl, JPanel buttonPanel) {
        // The glue center everything vertically
        super.add(Box.createVerticalGlue());
        super.add(titleLbl);
        super.add(Box.createVerticalStrut(10));
        super.add(m_winnerLbl);
        super.add(Box.createVerticalStrut(50));
        super.add(buttonPanel);
        super.add(Box.createVerticalGlue());
        super.setVisible(true);
    }
}
