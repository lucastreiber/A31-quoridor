package model;

import model.pawn.ClassicPawn;
import model.pawn.GhostPawn;
import model.pawn.PacManPawn;
import model.pawn.Pawn;
import java.util.Random;

public class PacManGame extends Game {

    private static final int NB_WALLS = 6;
    private int m_gridSize;

    public PacManGame(Integer gridSize){
        super(gridSize);
        m_gridSize = gridSize;
        int last = gridSize - 1;
        int middle = gridSize / 2;

        addPawn(new PacManPawn(new Position(middle, middle), null));
        addPawn(new GhostPawn(new Position(last, middle), Location.BOTTOM));   // red ghost
        addPawn(new GhostPawn(new Position(middle, last), Location.RIGHT));    // pink ghost
        addPawn(new GhostPawn(new Position(middle, 0), Location.LEFT));        // cyan ghost
        addPawn(new GhostPawn(new Position(0, middle), Location.TOP));         // orange ghost
    }

    protected void verifyGameOver() {

    }

    protected boolean isValidMove(Pawn pawn, Position pos) {
        return false;
    }

    @Override
    public int getRemainingInitialWalls() {
        return NB_WALLS - getNbWalls();
    }

    @Override
    public void placeInitialWall(Wall wall) {
        if (getRemainingInitialWalls() > 0 && isValidWall(wall)) {
            m_board.addWall(wall);
        }
    }

    @Override
    public void placeFixeWalls() {
        clearWalls();
        // The walls are always centered around Pac-Man. offset = 0 in 9x9, 1 in 11x11
        int offset = (getBoardSize() - 9) / 2;

        Wall wall1 = new Wall(new Position(2 + offset,1 + offset),Orientation.HORIZONTAL);
        Wall wall2 = new Wall(new Position(1 + offset,4 + offset),Orientation.VERTICAL);
        Wall wall3 = new Wall(new Position(3 + offset,6 + offset),Orientation.HORIZONTAL);
        Wall wall4 = new Wall(new Position(5 + offset,1 + offset),Orientation.VERTICAL);
        Wall wall5 = new Wall(new Position(6 + offset,6 + offset),Orientation.VERTICAL);
        Wall wall6 = new Wall(new Position(7 + offset,2 + offset),Orientation.HORIZONTAL);
        m_board.addWall(wall1);
        m_board.addWall(wall2);
        m_board.addWall(wall3);
        m_board.addWall(wall4);
        m_board.addWall(wall5);
        m_board.addWall(wall6);
    }

    @Override
    public void placeRandomWalls() {
        Random random = new Random();

        // We draw walls until we have NB_WALLS valid ones
        while (getNbWalls() < NB_WALLS) {
            // A wall covers 2 tiles : row and col go from 0 to gridSize - 2
            int row = random.nextInt(getBoardSize() - 1);
            int col = random.nextInt(getBoardSize() - 1);

            // One chance out of two for each orientation
            Orientation orientation;
            if (random.nextBoolean()) {
                orientation = Orientation.HORIZONTAL;
            } else {
                orientation = Orientation.VERTICAL;
            }

            Wall wall = new Wall(new Position(row, col), orientation);
            // We keep the wall only if it does not overlap or cross another one
            if (isValidWall(wall)) {
                m_board.addWall(wall);
            }
        }
    }
}
