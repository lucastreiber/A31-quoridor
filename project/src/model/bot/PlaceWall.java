package model.bot;

import model.board.Orientation;
import model.board.Position;
import model.board.Wall;
import model.game.Game;
import model.pawn.Pawn;

import java.util.ArrayList;
import java.util.Collections;

public class PlaceWall implements ActionStrategy {

    public PlaceWall() {}

    @Override
    public boolean play(Game game) {
        int index = game.getCurrentPawnIndex();
        Pawn pawn = game.getPawn(index);
        if (pawn.getRemainingWalls() == 0) {
            return false;
        }
        // Every wall of the board, in a random order
        // A wall covers 2 tiles : row and col go from 0 to size - 2
        ArrayList<Wall> walls = new ArrayList<>();
        int max = game.getBoardSize() - 1;
        for (int row = 0; row < max; row++) {
            for (int col = 0; col < max; col++) {
                walls.add(new Wall(new Position(row, col), Orientation.HORIZONTAL));
                walls.add(new Wall(new Position(row, col), Orientation.VERTICAL));
            }
        }
        Collections.shuffle(walls);

        // We place the first one the rules accept
        for (Wall wall : walls) {
            if (game.canPlaceWall(pawn, wall)) {
                game.placeWall(wall);
                return true;
            }
        }
        return false;
    }
}
