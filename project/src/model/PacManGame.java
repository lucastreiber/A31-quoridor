package model;

import model.pawn.Pawn;

public class PacManGame extends Game {

    public PacManGame(Integer gridSize){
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
