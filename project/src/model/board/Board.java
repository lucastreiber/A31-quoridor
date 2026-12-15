package model.board;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

import static model.board.Orientation.HORIZONTAL;
import static model.board.Orientation.VERTICAL;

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
    // impair row, pair column : a horizontal wall may be located
    // impair row, impair column : that is a wall intersection
    // Example : if m_wallGrid[2][1] = true, a vertical wall stands in this spot
    // Note : In the grid, a wall occupies 3 spaces: its two halves and the intersection in the middle.
    private boolean[][] m_wallGrid;

    public Board(Integer gridSize) {
        m_observers = new ArrayList<>();
        m_gridSize = gridSize;
        m_walls = new ArrayList<>();
        m_wallGrid = new boolean[2 * gridSize - 1][2 * gridSize - 1];
    }

    // This method adds a wall on the board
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

    // This method answers the question : is the position inside the board ?
    private boolean isInside(Position pos) {
        int row = pos.getRow();
        int col = pos.getCol();
        return row >= 0 && row < m_gridSize && col >= 0 && col < m_gridSize;
    }

    // This method checks whether there is a wall between two neighbouring tiles
    // The space between them in m_wallGrid is in the middle of their indices => we calculate the average between them
    // Example : pos1(row1,col1) and pos2(row2,col2) =>
    // in the grid, the middle is at [row1 + row2][col1 + col2]
    private boolean isBlocked(Position current, Position target) {
        int row = current.getRow() + target.getRow();
        int col = current.getCol() + target.getCol();
        return m_wallGrid[row][col];
    }

    // This method answers the question : can the wall be placed following the rules ?
    public boolean isValidWall(Wall wall) {
        Position pos = wall.getPosition();
        int row = pos.getRow();
        int col = pos.getCol();
        Orientation orientation = wall.getOrientation();

        if (row < 0 || row > m_gridSize - 2 || col < 0 || col > m_gridSize - 2) {
            // Outside the grid
            return false;
        }

        if(orientation == HORIZONTAL)
        {
            if(m_wallGrid[2* row + 1][2 * col] || m_wallGrid[2 * row + 1][2 * col + 1] || m_wallGrid[2* row + 1 ][2* col + 2])
            {
                // There is already a wall there
                return false;
            }
        }
        else if (orientation == VERTICAL)
        {
            if(m_wallGrid[2 * row][2 * col + 1] || m_wallGrid[2 * row + 1][2 * col + 1] || m_wallGrid[2 * row + 2][2 * col + 1])
            {
                // There is already a wall there
                return false;
            }
        }
        return true;
    }

    // This method answers the question : is there a path from start to reach targetRow,
    // even if we place the testWall ?
    public boolean hasPathToRow(Position start, int targetRow, Wall testWall) {
        // We add the testWall to the grid without notifying the observers
        setWallSpaces(testWall, true);
        // BFS algorithm : we take the first position in the queue (= current position), mark it as visited
        // and add its neighbours to the queue, etc.
        ArrayDeque<Position> queue = new ArrayDeque<>();
        boolean[][] visited = new boolean[m_gridSize][m_gridSize];
        boolean found = false;
        int[][] directions = {{0,1},{0,-1},{1,0},{-1,0}};
        queue.add(start);
        visited[start.getRow()][start.getCol()] = true;
        // We loop until we find a path to the targetRow or until there is no tile left to explore
        while(!queue.isEmpty() && !found) {
            Position current = queue.poll();
            if(current.getRow() == targetRow)
            {
                found = true;
            }
            else
            {
                for(int[] d : directions)
                {
                    Position next = new Position(current.getRow() + d[0], current.getCol() + d[1]);
                    // We only add the neighbours on the board, not visited yet, and not behind a wall
                    if (isInside(next) && !visited[next.getRow()][next.getCol()] && !isBlocked(current, next)) {
                        visited[next.getRow()][next.getCol()] = true;
                        queue.add(next);
                    }
                }
            }
        }
        // We remove the testWall : the grid is back to its real state
        setWallSpaces(testWall, false);
        return found;
    }

    // This method answers the question : is there a path from start to reach targetCol,
    // even if we place the testWall ?
    public boolean hasPathToCol(Position start, int targetCol, Wall testWall) {
        // We add the testWall to the grid without notifying the observers
        setWallSpaces(testWall, true);
        // BFS algorithm : we take the first position in the queue (= current position), mark it as visited
        // and add its neighbours to the queue, etc.
        ArrayDeque<Position> queue = new ArrayDeque<>();
        boolean[][] visited = new boolean[m_gridSize][m_gridSize];
        boolean found = false;
        int[][] directions = {{0,1},{0,-1},{1,0},{-1,0}};
        queue.add(start);
        visited[start.getRow()][start.getCol()] = true;
        // We loop until we find a path to the targetCol or until there is no tile left to explore
        while(!queue.isEmpty() && !found) {
            Position current = queue.poll();
            if(current.getCol() == targetCol)
            {
                found = true;
            }
            else
            {
                for(int[] d : directions)
                {
                    Position next = new Position(current.getRow() + d[0], current.getCol() + d[1]);
                    // We only add the neighbours on the board, not visited yet, and not behind a wall
                    if (isInside(next) && !visited[next.getRow()][next.getCol()] && !isBlocked(current, next)) {
                        visited[next.getRow()][next.getCol()] = true;
                        queue.add(next);
                    }
                }
            }
        }
        // We remove the testWall : the grid is back to its real state
        setWallSpaces(testWall, false);
        return found;
    }

    // This method answers the question : is there a path from start to reach targetPos,
    // even if we place the testWall ?
    public boolean hasPathToPos(Position start, Position targetPos, Wall testWall) {
        // We add the testWall to the grid without notifying the observers
        setWallSpaces(testWall, true);
        // BFS algorithm : we take the first position in the queue (= current position), mark it as visited
        // and add its neighbours to the queue, etc.
        ArrayDeque<Position> queue = new ArrayDeque<>();
        boolean[][] visited = new boolean[m_gridSize][m_gridSize];
        boolean found = false;
        int[][] directions = {{0,1},{0,-1},{1,0},{-1,0}};
        queue.add(start);
        visited[start.getRow()][start.getCol()] = true;
        // We loop until we find a path to the targetPos or until there is no tile left to explore
        while(!queue.isEmpty() && !found) {
            Position current = queue.poll();
            if(current.getRow() == targetPos.getRow() && current.getCol() == targetPos.getCol())
            {
                found = true;
            }
            else
            {
                for(int[] d : directions)
                {
                    Position next = new Position(current.getRow() + d[0], current.getCol() + d[1]);
                    // We only add the neighbours on the board, not visited yet, and not behind a wall
                    if (isInside(next) && !visited[next.getRow()][next.getCol()] && !isBlocked(current, next)) {
                        visited[next.getRow()][next.getCol()] = true;
                        queue.add(next);
                    }
                }
            }
        }
        // We remove the testWall : the grid is back to its real state
        setWallSpaces(testWall, false);
        return found;
    }

    // This method sets the 3 spaces of a wall in the wall grid to true or false
    // This method looks like addWall, but without notifying the observers
    private void setWallSpaces(Wall wall, boolean value) {
        int row = wall.getRow();
        int col = wall.getCol();
        if (wall.getOrientation() == Orientation.HORIZONTAL) {
            m_wallGrid[2 * row + 1][2 * col] = value;
            m_wallGrid[2 * row + 1][2 * col + 1] = value;
            m_wallGrid[2 * row + 1][2 * col + 2] = value;
        } else {
            m_wallGrid[2 * row][2 * col + 1] = value;
            m_wallGrid[2 * row + 1][2 * col + 1] = value;
            m_wallGrid[2 * row + 2][2 * col + 1] = value;
        }
    }

    // This method clears all the walls of the board
    public void clearWalls() {
        m_walls.clear();
        for(int i = 0; i < (2 * m_gridSize - 1); i++)
        {
            for(int j = 0; j < (2 * m_gridSize - 1); j++)
            {
                m_wallGrid[i][j] = false;
            }
        }
        notifyWallsCleared();
    }

    // This method returns the possible positions that can be reached from the "current" position
    public ArrayList<Position> posPossible(Position current, ArrayList<Position> posPawn){
        // Addition of possible positions
        ArrayList<Position> positions = new ArrayList<>();

        // up, down, left, right
        int[][] classicDirections = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

        for(int[] d : classicDirections) {
            Position neighbour = new Position(current.getRow() + d[0], current.getCol() + d[1]);

            // The position is outside the board or a wall is in its way : we continue
            if(!isInside(neighbour) || isBlocked(current, neighbour)) {
                continue;
            }

            if(!isOccupied(neighbour, posPawn))
            {
                // Simple move
                positions.add(neighbour);
            } else {
                // A pawn is here, we try to jump over it
                Position behind = new Position(neighbour.getRow() + d[0], neighbour.getCol() + d[1]);
                if(canReach(neighbour, behind, posPawn)) {
                    // we can jump over the pawn and reach the tile behind it
                    positions.add(behind);
                }
                else {
                    // A wall, a pawn or the edge of the board behind the neighbour : we try to move diagonally
                    // The two directions perpendicular to d, to go around the jumped pawn
                    int[][] perpendicularDirections = {{d[1], d[0]}, {-d[1], -d[0]}};
                    for (int[] s : perpendicularDirections) {
                        Position side = new Position(neighbour.getRow() + s[0], neighbour.getCol() + s[1]);
                        if (canReach(neighbour, side, posPawn)) {
                            // Diagonal jump
                            positions.add(side);
                        }
                    }
                }
            }
        }

        return positions;
    }

    // This method answers the question : is position "pos" already occupied ?
    private boolean isOccupied(Position pos, ArrayList<Position> posPawn) {
        for (Position pp : posPawn) {
            if (pp.equals(pos)) {
                return true;
            }
        }
        return false;
    }

    // This method answers the question : can the position "to" be reached from the position "from" ?
    private boolean canReach(Position from, Position to, ArrayList<Position> posPawn) {
        return isInside(to) && !isBlocked(from, to) && !isOccupied(to, posPawn);
    }

    // This method checks whether a ghost is in the line of sight of Pac-Man, for PacManGame
    public boolean lineOfSight(Position pacman, Position ghost){
        if(pacman.isOnTheSameRow(ghost)) {
            int from = Math.min(ghost.getCol(), pacman.getCol());
            int to = Math.max(ghost.getCol(), pacman.getCol());
            for(int i = from; i < to; i ++) {
                // Same row : between the tiles i and i + 1, the wall space is at column 2 * i + 1
                if(m_wallGrid[2 * pacman.getRow()][2 * i + 1]) {
                    return false;
                }
            }
        } else if (pacman.isOnTheSameCol(ghost)) {
            int from = Math.min(ghost.getRow(), pacman.getRow());
            int to = Math.max(ghost.getRow(), pacman.getRow());
            for(int i = from; i < to; i ++) {
                // Same column : between the tiles i and i + 1, the wall space is at row 2 * i + 1
                if(m_wallGrid[2* i + 1][2 * pacman.getCol()]) {
                    return false;
                }
            }
        }else{
            return false;
        }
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

    private void notifyWallsCleared() {
        for (BoardObserver o : m_observers) {
            o.updateWallsCleared();
        }
    }

    public Integer getSize() {
        return m_gridSize;
    }

    public int getNbWalls() {
        return m_walls.size();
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
}
