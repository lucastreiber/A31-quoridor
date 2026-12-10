package view.pawnView;

import model.game.Game;
import model.pawn.Pawn;
import view.panel.BoardPanel;

public class PawnViewFactory {

    public PawnView create(Game game, Pawn pawn, BoardPanel board) {
        switch (pawn.getSkin()) {
            case GHOST_SKIN:
                return new GhostPawnView(game, pawn, board);
            case PACMAN_SKIN:
                return new PacManPawnView(game, pawn, board);
            case CLASSIC_SKIN:
                return new ClassicPawnView(game, pawn, board);
            default:
                return new ClassicPawnView(game, pawn, board);
        }
    }
}
