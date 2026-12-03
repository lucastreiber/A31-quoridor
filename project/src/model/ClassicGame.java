package model;

import model.pawn.ClassicPawn;
import model.pawn.Pawn;

import java.util.ArrayList;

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

    protected boolean isValidMove(Pawn pawn, Position target) {
        return getPossibleMoves(pawn.getPosition()).contains(target);
    }

    public ArrayList<Position> getPossibleMoves(Position current) {

        ArrayList<Position> moves = new ArrayList<>();
        // up, down, left, right
        int[][] classicDirections = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

        for(int[] d : classicDirections) {
            Position neighbour = new Position(current.getRow() + d[0], current.getCol() + d[1]);

            // The position is outside the board or a wall is in it's way : we continue
            if(!isInside(neighbour) || isBlocked(current, neighbour)) {
                continue;
            }

            if(!isOccupied(neighbour))
            {
                // Simple move
                moves.add(neighbour);
            } else {
                // A pawn is here, we try to jump over it
                Position behind = new Position(neighbour.getRow() + d[0], neighbour.getCol() + d[1]);
                if(canReach(neighbour, behind)) {
                    // we can jump over the pawn and reach the tile behind it
                    moves.add(behind);
                }
                else {
                    // A wall, a pawn or the edge of the board behind the neighbour : we try to move diagonally
                    // The two directions perpendicular to d, to go around the jumped pawn
                    int[][] perpendicularDirections = {{d[1], d[0]}, {-d[1], -d[0]}};
                    for (int[] s : perpendicularDirections) {
                        Position side = new Position(neighbour.getRow() + s[0], neighbour.getCol() + s[1]);
                        if (canReach(neighbour, side)) {
                            // Diagonal jump
                            moves.add(side);
                        }
                    }
                }
            }
        }
        return moves;
    }

    public boolean canReach(Position from, Position to) {
        return isInside(to) && !isBlocked(from, to) && !isOccupied(to);
    }

    @Override
    public boolean canPlaceWall(Pawn pawn, Wall wall) {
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

    public boolean hasReachedGoal(Position pos, Location start) {
        int last = getBoardSize() - 1;
        switch (start) {
            case TOP: return pos.getRow() == last;
            case BOTTOM: return pos.getRow() == 0;
            case LEFT: return pos.getCol() == last;
            case RIGHT: return pos.getCol() == 0;
            default: return false;
        }
    }

     public boolean hasPathToGoal(int pawnIndex, Wall testWall) {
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

    @Override
    protected void afterWallPlaced(Pawn pawn) {
        ((ClassicPawn)pawn).useWall();
    }
}
