package model;

import model.pawn.Pawn;

public class ClassicGame extends Game {

    public ClassicGame(Integer nbPlayer, Integer gridSize, Integer nbWalls, Boolean againstBot){
        super(gridSize);
    }

    protected void verifyGameOver() {

    }

    protected boolean isValidMove(Pawn pawn, Position pos) {
        return false;
    }

    protected boolean canPlaceWall(Pawn pawn, Wall wall) {
        return false;
    }
}
