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
        // We return a non-editable copy of the original list to preserve the strong encapsulation
        return List.copyOf(m_walls);
    }
}
