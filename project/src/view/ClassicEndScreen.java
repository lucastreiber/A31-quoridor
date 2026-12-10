package view;

import controller.Controller;
import model.Game;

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
    }
}
