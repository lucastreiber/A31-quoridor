package view;

import model.ClassicGame;
import model.Game;
import model.PacManGame;

public class PawnViewFactory {

    public PawnView create(Game game, int index, BoardPanel board) {
        switch (game.getSkin(index)) {
            case GHOST_SKIN:
                return new GhostPawnView(game, index, board);
            case PACMAN_SKIN:
                return new PacManPawnView(game, index, board);
            case CLASSIC_SKIN:
                return new ClassicPawnView(game, index, board);
            default:
                return new ClassicPawnView(game, index, board);
        }
    }
}
