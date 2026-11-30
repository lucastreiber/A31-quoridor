package view;

import controller.Controller;
import model.*;
import model.pawn.PawnObserver;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class BoardPanel extends JPanel implements BoardObserver, PawnObserver, GameObserver {

    // The wall under the mouse, highlighted in yellow (null if none)
    private Wall m_hoverWall;
    // Size of a tile
    private int m_tileSize;
    // Space between two tiles, where the walls are drawn
    private static final int GAP = 10;
    // Margin top
    private static final int MARGIN = 50;
    // One colour per player
    protected static final Color[] PAWN_COLORS = {Color.RED, Color.GREEN, Color.BLUE, Color.YELLOW};


    private Game m_game;
    private Controller m_controller;

    public BoardPanel(Controller controller) {
        m_controller = controller;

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

    // Called when the user clicks on the board.
    // Converts the click (in pixels) into an action :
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

    // Converts a mouse position into the wall that would be placed there,
    // or null if the mouse is not in a space between two tiles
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

    // This method is called by MainWindow when the game starts
    public void setGame(Game game) {
        m_game = game;
        if(game.getBoardSize() == 9) {
            m_tileSize = 49;
        }
        else {
            m_tileSize = 39;
        }
        game.addObserver(this);
        game.addBoardObserver(this);
        game.addPawnObserver(this);

        int n = game.getBoardSize();
        int side = n * m_tileSize + (n - 1) * GAP + 2 * MARGIN;
        setPreferredSize(new Dimension(side, side));
        repaint();
    }

    // This method redefine the original paintComponent() method from JComponent, which is called by repaint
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

        // Preview of the wall under the mouse
        if (m_hoverWall != null) {
            g.setColor(new Color(255, 220, 0, 160));
            drawWall(g, m_hoverWall);
        }

        // We draw the pawns
        for (int i = 0; i < m_game.getNbPawns(); i++) {
            Position p = m_game.getPawnPosition(i);
            int px = x(p.getCol()) + 8;
            int py = y(p.getRow()) + 8;
            int size = m_tileSize - 16;

            g.setColor(PAWN_COLORS[i]);
            g.fillOval(px, py, size, size);

            // The pawn that has to play gets a thick black outline
            if (i == m_game.getCurrentPawnIndex()) {
                Graphics2D g2 = (Graphics2D)g;
                g2.setColor(Color.BLACK);
                g2.setStroke(new BasicStroke(3));
                g2.drawOval(px, py, size, size);
                // Back to the normal thickness
                g2.setStroke(new BasicStroke(1));
            }
        }
    }

    // These methods return pixel coordinates of the top-left corner of a tile
    private int x(int col) { return MARGIN + col * (m_tileSize + GAP); }
    private int y(int row) { return MARGIN + row * (m_tileSize + GAP); }

    // These methods are for notifications receipt : we just repaint the board
    public void updateWallPlaced(Wall wall) { repaint(); }
    public void updatePawnMoved() { repaint(); }
    public void updatePawnStats() { repaint(); }
    public void updateCurrentPawn() { repaint(); }
    public void updateStep(Step step) {}
}
