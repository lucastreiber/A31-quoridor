package model;

import java.util.ArrayList;
import java.util.List;

import static model.Orientation.HORIZONTAL;
import static model.Orientation.VERTICAL;

public class Board {

    private ArrayList<BoardObserver> m_observers;
    private ArrayList<Wall> m_walls;
    private Integer m_gridSize;
    // Explanations for the wall grid that is a 2D table of boolean : m_wallGrid[row][column] :
    // It is bigger than the board : between 2 tiles, we add a row or a column for the walls.
    // For a board of gridSize x gridSize tiles, the wall grid is (2 * gridSize - 1) x (2 * gridSize - 1).
    // Example : a 9x9 board gives a 17x17 wall grid (9 tiles + 8 wall spaces).
    // The tile (row, col) of the board is at m_wallGrid[2 * row][2 * col].
    // In the wall grid :
    // pair row, pair column: a pawn may be located -> the pawns are not handled here
    // pair row, impair column : a vertical wall may be located
    // impair row, pair column : an horizontal wall may be located
    // impair row, impair column : that is a wall intersection
    // Exemple : if m_wallGrid[2][1] = true, a vertical wall stands in this spot
    // Note : In the grid, a wall occupies 3 spaces: its two halves and the intersection in the middle.
    private boolean[][] m_wallGrid;

    public Board(Integer gridSize) {
        m_observers = new ArrayList<>();
        m_gridSize = gridSize;
        m_walls = new ArrayList<>();
        m_wallGrid = new boolean[2 * gridSize - 1][2 * gridSize - 1];
    }

    public Board(Board other){
        m_observers = other.m_observers;
        m_gridSize = other.m_gridSize;
        m_walls = other.m_walls;
        m_wallGrid = other.m_wallGrid;
    }

    public void addWall(Wall wall) {
        // Note : For this example, we speak about the board of m_gridSize * m_gridSize, not the wall grid
        // A wall is defined by a position (row, col) and an orientation :
        // HORIZONTAL : the wall is placed below the tiles (row, col) and (row, col + 1)
        // VERTICAL : the wall is placed to the right of the tiles (row, col) and (row + 1, col)
        // row and col go from 0 to gridSize - 2, so that the wall stays inside the board
        Position pos = wall.getPosition();
        Orientation orientation = wall.getOrientation();
        int row = pos.getRow();
        int col = pos.getCol();
        if(orientation == HORIZONTAL)
        {
            m_wallGrid[2* row + 1][2 * col] = true;
            // The intersection (the middle of the wall)
            m_wallGrid[2 * row + 1][2 * col + 1] = true;
            m_wallGrid[2* row + 1 ][2* col + 2] = true;
        }
        else if (orientation == VERTICAL)
        {
            m_wallGrid[2 * row][2 * col + 1] = true;
            // The intersection (the middle of the wall)
            m_wallGrid[2 * row + 1][2 * col + 1] = true;
            m_wallGrid[2 * row + 2][2 * col + 1] = true;
        }
        m_walls.add(wall);
        notifyWallPlaced(wall);
    }

    public boolean isInside(Position pos) {
        int row = pos.getRow();
        int col = pos.getCol();
        return row >= 0 && row < m_gridSize && col >= 0 && col < m_gridSize;
    }

    // We want to verify if there is a wall between two neighbouring tiles
    // The space between them in m_wallGrid is in the middle of their indices => we calculate the average between them
    // Exemple : pos1(row1,col1) and pos2(row2,col2) =>
    // in the grid, the middle is at [2*((row1 + row2)/2)][2*((row1 + row2)/2)]
    public boolean isBlocked(Position current, Position target) {
        int row = current.getRow() + target.getRow();
        int col = current.getCol() + target.getCol();
        return m_wallGrid[row][col];
    }

    public boolean isValidWall(Wall wall) {
        //TODO
        return true;
    }

    // Is there a path from start to reach targetRow, even if we place the testWall ?
    public boolean hasPathToRow(Position start, int targetRow, Wall testWall) {
        //TODO
        return true;
    }

    // Is there a path from start to reach targetCol, even if we place the testWall ?
    public boolean hasPathToCol(Position start, int targetCol, Wall testWall) {
        //TODO
        return true;
    }

    public void addObserver(BoardObserver e)
    {
        m_observers.add(e);
    }

    private void notifyWallPlaced(Wall wall) {
        for (BoardObserver o : m_observers) {
            o.updateWallPlaced(wall);
        }
    }

    public Integer getSize() {
        return m_gridSize;
    }

    public List<Wall> getWalls() {
        // We return a copy of the list, which contains copies of the walls,
        // so that the caller can never reach the board's real walls
        List<Wall> copy = new ArrayList<>();
        for (Wall wall : m_walls) {
            copy.add(new Wall(wall));
        }
        return copy;
    }

    public boolean lineOfSight(Position pacman, Position ghost){
        Orientation o;
        if(pacman.isOnTheSameRow(ghost)) {
            o = HORIZONTAL;
        } else if (pacman.isOnTheSameCol(ghost)) {
            o = VERTICAL;
        }else{
            return false;
        }

        for(int i = 0; i < m_gridSize - 1; i += 2){
            if(o == HORIZONTAL && m_wallGrid[pacman.getRow()][i]){
                return false;
            }else if(m_wallGrid[i][pacman.getCol()]){
                return false;
            }
        }
        return true;
    }

    public boolean canGo(Position startPos, Position newPos){
        ArrayList<Position> positions = posPossible(startPos);
        if(positions.contains(newPos)){
            return false;
        }


    }

    public ArrayList<Position> posPossible(Position pos){
        ArrayList<Position> positions = new ArrayList<Position>();

        positions.add(new Position(pos.getRow() - 1, pos.getCol()));    //haut
        positions.add(new Position(pos.getRow() + 1, pos.getCol()));    //bas
        positions.add(new Position(pos.getRow(), pos.getCol() - 1));    //gauche
        positions.add(new Position(pos.getRow(), pos.getCol() + 1));    //droite

        return positions;
    }
}
