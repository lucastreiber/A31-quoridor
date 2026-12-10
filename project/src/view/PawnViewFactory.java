package view;

import model.Game;
import model.pawn.Pawn;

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
