package model;

import model.pawn.ClassicPawn;
import model.pawn.Pawn;

import static model.Location.*;

public class ClassicGame extends Game {

    private Integer m_nbPlayers;

    public ClassicGame(Integer nbPlayers, Integer gridSize, Integer nbWalls, Boolean againstBot){
        super(gridSize);
        m_nbPlayers = nbPlayers;
        int last = gridSize - 1;
        int middle = gridSize / 2;

        // Each pawn starts in the middle of its side, and must reach the opposite side
        addPawn(new ClassicPawn(new Position(0, middle), Location.TOP, nbWalls));
        if (nbPlayers == 4) {
            addPawn(new ClassicPawn(new Position(middle, 0), Location.LEFT, nbWalls));
        }
        addPawn(new ClassicPawn(new Position(last, middle), Location.BOTTOM, nbWalls));
        if (nbPlayers == 4) {
            addPawn(new ClassicPawn(new Position(middle, last), Location.RIGHT, nbWalls));
        }
    }

    protected void verifyGameOver() {
        if (hasReachedGoal(getCurrentPawnPosition(), getCurrentPawnStartLocation())) {
            setWinner(getCurrentPawnIndex());
        }
    }

    protected boolean isValidMove(Pawn pawn, Position pos) {
        Position current = pawn.getPosition();
        // The tile must be inside the board
        if(!isInside(pos)) {
            return false;
        }
        // The tile must be next to the pawn (no diagonal)
        if (!current.isNeighbour(pos)) {
            return false;
        }
        // No wall between the two tiles
        if (isBlocked(current, pos)) {
            return false;
        }
        // No other pawn on the tile
        return !isOccupied(pos);
    }

    protected boolean canPlaceWall(Pawn pawn, Wall wall) {
        // The player must still have walls
        if (((ClassicPawn)pawn).getRemainingWalls() == 0) {
            System.out.println("Le pion n'a plus de mur !");
            return false;
        }
        // The wall must be inside the grid, without overlapping or crossing another wall
        if (!isValidWall(wall)) {
            System.out.println("Le placement n'est pas valide !");
            return false;
        }
        // Every pawn must still be able to reach its goal with this new wall
        for (int i = 0; i < getNbPawns(); i++) {
            if (!hasPathToGoal(i, wall)) {
                System.out.println("Impossible d'empêcher un pion d'atteindre son but !");
                return false;
            }
        }
        return true;
    }

    private boolean hasReachedGoal(Position pos, Location start) {
        int last = getBoardSize() - 1;
        switch (start) {
            case TOP: return pos.getRow() == last;
            case BOTTOM: return pos.getRow() == 0;
            case LEFT: return pos.getCol() == last;
            case RIGHT: return pos.getCol() == 0;
            default: return false;
        }
    }

    private boolean hasPathToGoal(int pawnIndex, Wall testWall) {
        Position startPos = getPawnPosition(pawnIndex);
        Location startLoc = getPawnStartLocation(pawnIndex);
        int last = getBoardSize() - 1;
        switch (startLoc) {
            case TOP:
                return hasPathToRow(startPos, last, testWall);
            case BOTTOM:
                return hasPathToRow(startPos, 0, testWall);
            case LEFT:
                return hasPathToCol(startPos, last, testWall);
            case RIGHT:
                return hasPathToCol(startPos, 0, testWall);
            default:
                return false;
        }
    }
}
