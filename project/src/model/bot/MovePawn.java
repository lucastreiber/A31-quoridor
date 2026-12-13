package model.bot;

import model.board.Position;
import model.game.Game;

import java.util.ArrayList;
import java.util.Random;

public class MovePawn implements ActionStrategy {

    private Random m_random;

    public MovePawn() {
        m_random = new Random();
    }

    @Override
    public boolean play(Game game) {
        Position current = game.getPawnPosition(game.getCurrentPawnIndex());
        ArrayList<Position> moves = game.getPossibleMoves(current);
        game.movePawn(moves.get(m_random.nextInt(moves.size())));
        return true;
    }
}
