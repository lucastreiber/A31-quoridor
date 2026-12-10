package view;

import controller.Controller;
import model.Game;

import java.awt.*;

import static view.ViewStyle.CLASSIC_PAWN_COLORS;

public class PacManEndScreen extends EndScreen {

    public PacManEndScreen(Controller controller) {
        super(controller);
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
    }
}
