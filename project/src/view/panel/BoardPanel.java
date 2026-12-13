package view.panel;

import model.board.BoardObserver;
import model.board.Orientation;
import model.board.Position;
import model.board.Wall;
import model.game.Game;
import model.game.GameObserver;
import model.pawn.PawnObserver;

import controller.Controller;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

public class BoardPanel extends JPanel implements BoardObserver, PawnObserver, GameObserver {

    // The wall under the mouse, highlighted in yellow (null if none)
    private Wall m_hoverWall;
    // Should we preview the wall placements ?
    private boolean m_needPreview;
    // Size of a tile
    private int m_tileSize;
    // Space between two tiles, where the walls are drawn
    private static final int GAP = 10;
    // Top margin
    private static final int MARGIN = 50;

    private Game m_game;
    private Controller m_controller;

    public BoardPanel(Controller controller, boolean needPreview) {
        m_controller = controller;
        m_needPreview = needPreview;
        setLayout(null);

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                handleClick(e.getX(), e.getY());
            }

            @Override
            public void mouseExited(MouseEvent e) {
                m_hoverWall = null;
                repaint();
            }
        });

        addMouseMotionListener(new MouseAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                m_hoverWall = wallAt(e.getX(), e.getY());
                repaint();
            }
        });

    }

    // This method is called when the user clicks on the board.
    // It converts the click (in pixels) into an action :
    // - on a tile : asks the controller to move the current pawn to this tile
    // - in a space between two tiles : asks the controller to place the wall computed by wallAt()
    private void handleClick(int x, int y) {
        if (m_game == null || x < MARGIN || y < MARGIN) {
            return;
        }
        int step = m_tileSize + GAP;
        int col = (x - MARGIN) / step;
        int row = (y - MARGIN) / step;
        int last = m_game.getBoardSize() - 1;
        if (row > last || col > last) {
            return;
        }

        boolean onTile = (x - MARGIN) % step < m_tileSize && (y - MARGIN) % step < m_tileSize;
        if (onTile) {
            m_controller.movePawn(new Position(row, col));
        } else {
            Wall wall = wallAt(x, y);
            if (wall != null) {
                m_controller.placeWall(wall);
            }
        }
    }

    // This method converts a mouse position into the wall that would be placed there,
    // or returns null if the mouse is not in a space between two tiles
    private Wall wallAt(int x, int y) {
        if (m_game == null || x < MARGIN || y < MARGIN) {
            return null;
        }
        int step = m_tileSize + GAP;
        int col = (x - MARGIN) / step;
        int row = (y - MARGIN) / step;
        int last = m_game.getBoardSize() - 1;
        if (row > last || col > last) {
            return null;
        }

        // Is the mouse in the space to the right of a tile, or below a tile ?
        boolean inGapX = (x - MARGIN) % step >= m_tileSize;
        boolean inGapY = (y - MARGIN) % step >= m_tileSize;

        if (inGapY && !inGapX && row < last) {
            // Below a tile : horizontal wall under (row, col) and (row, col + 1)
            // On the last column, the wall is shifted left so that it stays on the board
            int wallCol = Math.min(col, last - 1);
            return new Wall(new Position(row, wallCol), Orientation.HORIZONTAL);
        }
        if (inGapX && !inGapY && col < last) {
            // To the right of a tile : vertical wall next to (row, col) and (row + 1, col)
            // On the last row, the wall is shifted up so that it stays on the board
            int wallRow = Math.min(row, last - 1);
            return new Wall(new Position(wallRow, col), Orientation.VERTICAL);
        }
        // On a tile or on an intersection : no wall
        return null;
    }

    // This method draws a wall in the space between the tiles
    private void drawWall(Graphics g, Wall wall) {
        Position p = wall.getPosition();
        if (wall.getOrientation() == Orientation.HORIZONTAL) {
            // below the tiles (row, col) and (row, col + 1)
            g.fillRect(x(p.getCol()), y(p.getRow()) + m_tileSize, 2 * m_tileSize + GAP, GAP);
        } else {
            // to the right of the tiles (row, col) and (row + 1, col)
            g.fillRect(x(p.getCol()) + m_tileSize, y(p.getRow()), GAP, 2 * m_tileSize + GAP);
        }
    }

    // This method is called by the controller when the game starts
    public void setGame(Game game) {
        m_game = game;
        if(game.getBoardSize() == 9) {
            m_tileSize = 49;
        }
        else {
            m_tileSize = 39;
        }

        int n = game.getBoardSize();
        int side = n * m_tileSize + (n - 1) * GAP + 2 * MARGIN;
        setPreferredSize(new Dimension(side, side));
        repaint();
    }

    // This method overrides the original paintComponent() method from JComponent, which is called by repaint
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (m_game == null) {
            return;
        }
        int n = m_game.getBoardSize();

        // We draw the tiles
        g.setColor(new Color(105, 133, 96));
        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n; col++) {
                g.fillRect(x(col), y(row), m_tileSize, m_tileSize);
            }
        }

        // We draw the walls
        g.setColor(new Color(64, 50, 13));
        for (Wall wall : m_game.getWalls()) {
            drawWall(g, wall);
        }

        if(m_needPreview) {
            // Preview of the wall under the mouse
            if (m_hoverWall != null) {
                g.setColor(new Color(255, 220, 0, 160));
                drawWall(g, m_hoverWall);
            }
        }
    }

    public int getTileSize() {
        return m_tileSize;
    }

    // This method returns the x pixel coordinate of the left side of a column
    public int x(int col) { return MARGIN + col * (m_tileSize + GAP); }
    // This method returns the y pixel coordinate of the top side of a row
    public int y(int row) { return MARGIN + row * (m_tileSize + GAP); }

    // This method is triggered when a wall is placed on the board
    public void updateWallPlaced(Wall wall) { repaint(); }
    // This method is triggered when all the walls of the board are cleared
    public void updateWallsCleared() { repaint(); }
    // This method is triggered when the pawn moves to another tile (or goes back to its start position)
    public void updatePawnMoved() { repaint(); }
    // This method is triggered when the stats of the pawn change (wall placed, life lost, ghost eaten)
    public void updatePawnStats() { repaint(); }
    // This method is triggered at the end of a turn, when the next pawn has to play
    public void updateCurrentPawn() { repaint(); }
    // This method is triggered when the game goes into the placement step
    public void updatePlacement() {}
    // This method is triggered when the game goes into the playing step
    public void updatePlaying() {}
    // This method is triggered when the game is over
    public void updateEnd() {}
}
